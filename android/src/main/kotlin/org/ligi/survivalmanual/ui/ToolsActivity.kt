package org.ligi.survivalmanual.ui

import android.app.AlertDialog
import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.widget.Button
import android.widget.CheckBox
import android.widget.Chronometer
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.ligi.survivalmanual.R
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

class ToolsActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())
    private var metronomeRunning = false
    private var metronomeTick = false
    private var tone: ToneGenerator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.tools)

        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val p = 24
            setPadding(p, p, p, p)
        }
        scroll.addView(root)
        setContentView(scroll)

        root.addView(sectionTitle(getString(R.string.tool_tourniquet)))
        addTourniquetTimer(root)

        root.addView(sectionTitle(getString(R.string.tool_metronome)))
        addMetronome(root)

        root.addView(sectionTitle(getString(R.string.tool_cards)))
        addQuickCards(root)

        root.addView(sectionTitle(getString(R.string.tool_utm)))
        addUtmCalculator(root)

        root.addView(sectionTitle(getString(R.string.tool_checklists)))
        addChecklists(root)

        root.addView(sectionTitle(getString(R.string.mesh_chat)))
        root.addView(btn(getString(R.string.mesh_chat)) {
            startActivity(android.content.Intent(this, MeshChatActivity::class.java))
        })
    }

    private fun sectionTitle(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 20f
        setPadding(0, 32, 0, 12)
    }

    private fun btn(text: String, onClick: () -> Unit): Button = Button(this).apply {
        this.text = text
        setOnClickListener { onClick() }
    }

    // --- Таймер турнікета ---
    private fun addTourniquetTimer(root: LinearLayout) {
        val prefs = getSharedPreferences("tools", Context.MODE_PRIVATE)
        val chrono = Chronometer(this)
        val startedAt = prefs.getLong("tourniquet_started_at", 0L)
        if (startedAt > 0) {
            chrono.base = SystemClock.elapsedRealtime() - (SystemClock.elapsedRealtime() - startedAt)
            chrono.start()
        }
        root.addView(chrono)
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        row.addView(btn(getString(R.string.tool_start)) {
            prefs.edit().putLong("tourniquet_started_at", SystemClock.elapsedRealtime()).apply()
            chrono.base = SystemClock.elapsedRealtime()
            chrono.start()
            Toast.makeText(this, getString(R.string.tourniquet_time_recorded), Toast.LENGTH_LONG).show()
        })
        row.addView(btn(getString(R.string.tool_stop)) {
            chrono.stop()
            prefs.edit().remove("tourniquet_started_at").apply()
        })
        row.addView(btn(getString(R.string.tool_reset)) {
            chrono.stop()
            chrono.base = SystemClock.elapsedRealtime()
            prefs.edit().remove("tourniquet_started_at").apply()
        })
        root.addView(row)
        root.addView(TextView(this).apply {
            text = getString(R.string.tourniquet_hint)
            textSize = 13f
        })
    }

    // --- Метроном СЛР 110 уд/хв ---
    private fun addMetronome(root: LinearLayout) {
        val label = TextView(this).apply { text = getString(R.string.metronome_110) }
        lateinit var toggle: Button
        toggle = btn(getString(R.string.tool_start)) {
            metronomeRunning = !metronomeRunning
            toggle.text = getString(if (metronomeRunning) R.string.tool_stop else R.string.tool_start)
            if (metronomeRunning) startMetronome() else stopMetronome()
        }
        root.addView(label)
        root.addView(toggle)
    }

    private fun startMetronome() {
        if (tone == null) {
            tone = ToneGenerator(AudioManager.STREAM_MUSIC, 100)
        }
        metronomeTick = false
        val interval = 60_000L / 110 // ~545 мс
        handler.post(object : Runnable {
            override fun run() {
                if (!metronomeRunning) return
                metronomeTick = !metronomeTick
                tone?.startTone(ToneGenerator.TONE_SUP_PIP, if (metronomeTick) 120 else 60)
                handler.postDelayed(this, interval)
            }
        })
    }

    private fun stopMetronome() {
        handler.removeCallbacksAndMessages(null)
    }

    override fun onDestroy() {
        stopMetronome()
        tone?.release()
        tone = null
        super.onDestroy()
    }

    // --- Картки швидкого доступу ---
    private fun addQuickCards(root: LinearLayout) {
        val cards = mapOf(
            getString(R.string.card_morse) to "SOS = ... --- ... (крапка, тире). Точка — короткий сигнал, тире — втричі довший. Пауза між літерами довша. Повторюйте циклічно: світлом, звуком, стуком.",
            getString(R.string.card_nato) to "A Alfa · B Bravo · C Charlie · D Delta · E Echo · F Foxtrot · G Golf · H Hotel · I India · J Juliett · K Kilo · L Lima · M Mike · N November · O Oscar · P Papa · Q Quebec · R Romeo · S Sierra · T Tango · U Uniform · V Victor · W Whiskey · X X-ray · Y Yankee · Z Zulu. Цифри — окремими словами.",
            getString(R.string.card_beaufort) to "0 штиль · 1–2 легкий вітерець · 3–4 помірний · 5 свіжий · 6 сильний · 7 дуже сильний · 8 шторм · 9 сильний шторм · 10 буря · 11 сильна буря · 12 ураган.",
            getString(R.string.card_distress) to "Міжнародний сигнал лиха: SOS (морзе), Mayday (радіо), три вогні/звуки, помах руками над головою, помаранчевий дим. Дзвінки: 112 / 101 / 102 / 103 / 104."
        )
        cards.forEach { (title, body) ->
            root.addView(btn(title) {
                AlertDialog.Builder(this)
                    .setTitle(title)
                    .setMessage(body)
                    .setPositiveButton(android.R.string.ok, null)
                    .show()
            })
        }
    }

    // --- Калькулятор UTM ---
    private fun addUtmCalculator(root: LinearLayout) {
        val lat = EditText(this).apply { hint = "Широта, напр. 50.4501"; inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL or android.text.InputType.TYPE_NUMBER_FLAG_SIGNED }
        val lon = EditText(this).apply { hint = "Довгота, напр. 30.5234"; inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL or android.text.InputType.TYPE_NUMBER_FLAG_SIGNED }
        root.addView(lat)
        root.addView(lon)
        val out = TextView(this).apply { textSize = 15f; setPadding(0, 12, 0, 0) }
        root.addView(btn(getString(R.string.tool_calculate)) {
            try {
                val la = lat.text.toString().toDouble()
                val lo = lon.text.toString().toDouble()
                out.text = utm(la, lo)
            } catch (e: Exception) {
                out.text = getString(R.string.utm_error)
            }
        })
        root.addView(out)
    }

    private fun utm(lat: Double, lon: Double): String {
        if (lat < -80 || lat > 84) return getString(R.string.utm_error)
        val zone = floor((lon + 180) / 6).toInt() + 1
        val lonOrigin = (zone - 1) * 6 - 180 + 3
        val a = 6378137.0
        val f = 1.0 / 298.257223563
        val k0 = 0.9996
        val e2 = f * (2 - f)
        val ep2 = e2 / (1 - e2)
        val latR = Math.toRadians(lat)
        val lonR = Math.toRadians(lon)
        val lonOrR = Math.toRadians(lonOrigin.toDouble())
        val N = a / sqrt(1 - e2 * sin(latR) * sin(latR))
        val T = tan(latR) * tan(latR)
        val C = ep2 * cos(latR) * cos(latR)
        val A = cos(latR) * (lonR - lonOrR)
        val M = a * ((1 - e2 / 4 - 3 * e2 * e2 / 64 - 5 * e2 * e2 * e2 / 256) * latR
            - (3 * e2 / 8 + 3 * e2 * e2 / 32 + 45 * e2 * e2 * e2 / 1024) * sin(2 * latR)
            + (15 * e2 * e2 / 256 + 45 * e2 * e2 * e2 / 1024) * sin(4 * latR)
            - (35 * e2 * e2 * e2 / 3072) * sin(6 * latR))
        val A2 = A * A
        val A3 = A2 * A
        val A4 = A2 * A2
        val A5 = A4 * A
        val A6 = A4 * A2
        val easting = k0 * N * (A + (1 - T + C) * A3 / 6
            + (5 - 18 * T + T * T + 72 * C - 58 * ep2) * A5 / 120) + 500000.0
        var northing = k0 * (M + N * tan(latR) * (A2 / 2
            + (5 - T + 9 * C + 4 * C * C) * A4 / 24
            + (61 - 58 * T + T * T + 600 * C - 330 * ep2) * A6 / 720))
        if (lat < 0) northing += 10000000.0
        val letter = if (lat >= 0) 'N' else 'S'
        return "UTM $zone$letter  ${easting.toInt()} E  ${northing.toInt()} N"
    }

    // --- Чеклісти готовності ---
    private fun addChecklists(root: LinearLayout) {
        val prefs = getSharedPreferences("checklists", Context.MODE_PRIVATE)
        val lists = mapOf(
            getString(R.string.checklist_home) to listOf("Вогнегасник", "Аптечка", "Запас води 3 л/особу/добу", "Повербанк заряджений", "Радіо на батарейках", "Документи в одному місці", "Готівка"),
            getString(R.string.checklist_kit) to listOf("Документи + копії", "Гроші дрібні + картка", "Вода 2 л", "Їжа на добу", "Ліки 7 днів", "Теплий одяг", "Ліхтар + батарейки", "Ніж/мультитул", "Записка з контактами (дитині — в кишеню)"),
            getString(R.string.checklist_auto) to listOf("Каністра з пальним", "Пускові проводи", "Вогнегасник", "Аптечка", "Насос", "Документи на авто"),
            getString(R.string.checklist_position) to listOf("Укриття з накриттям згори", "Кілька виходів", "Запас води", "Рація PMR446 + запасні батареї", "Аптечка з турнікетами", "План евакуації", "Точка збору домовлена")
        )
        lists.forEach { (title, items) ->
            root.addView(sectionTitle(title))
            items.forEach { item ->
                val key = "cl_${title}_$item"
                root.addView(CheckBox(this).apply {
                    text = item
                    isChecked = prefs.getBoolean(key, false)
                    setOnCheckedChangeListener { _, b -> prefs.edit().putBoolean(key, b).apply() }
                })
            }
        }
    }
}
