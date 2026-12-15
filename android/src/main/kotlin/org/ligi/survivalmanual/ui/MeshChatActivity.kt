package org.ligi.survivalmanual.ui

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import org.ligi.survivalmanual.R
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.util.UUID

/**
 * PoC офлайн mesh-чату: прямий Bluetooth-зв'язок між спарованими пристроями
 * без інтернету/мережі. Повідомлення ретранслюються вручну ланцюжком (store-and-forward):
 * кожен, хто отримав повідомлення, може переслати його наступному.
 * Далі — інтеграція bitchat (BLE mesh) як бібліотеки. Див. RESEARCH-OFFLINE-WAR.md.
 */
class MeshChatActivity : AppCompatActivity() {

    companion object {
        private val SPP_UUID: UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")
        private const val REQ_PERMS = 42
    }

    private val log = StringBuilder()
    private var socket: BluetoothSocket? = null
    private var readerThread: Thread? = null

    private lateinit var logView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.mesh_chat)

        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val p = 24; setPadding(p, p, p, p)
        }
        logView = TextView(this).apply { textSize = 14f }
        scroll.addView(root)
        setContentView(scroll)

        root.addView(logView)

        val input = EditText(this).apply { hint = getString(R.string.mesh_hint) }
        root.addView(input)

        val sendRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        sendRow.addView(Button(this).apply {
            text = getString(R.string.mesh_send)
            setOnClickListener {
                val msg = input.text.toString().trim()
                if (msg.isNotEmpty()) { send(msg); input.text.clear() }
            }
        })
        sendRow.addView(Button(this).apply {
            text = getString(R.string.mesh_connect)
            setOnClickListener { connect() }
        })
        root.addView(sendRow)

        root.addView(TextView(this).apply {
            text = getString(R.string.mesh_statuses); textSize = 16f; setPadding(0, 24, 0, 8)
        })
        val statusRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("OK", "ПОРАНЕНИЙ", "SOS", "БК закінчується").forEach { st ->
            statusRow.addView(Button(this).apply {
                text = st
                setOnClickListener { send("STATUS:$st") }
            })
        }
        root.addView(statusRow)

        if (!hasPerms()) {
            ActivityCompat.requestPermissions(this, requiredPerms(), REQ_PERMS)
        }
    }

    private fun requiredPerms(): Array<String> = if (Build.VERSION.SDK_INT >= 31) {
        arrayOf(
            Manifest.permission.BLUETOOTH_CONNECT,
            Manifest.permission.BLUETOOTH_SCAN,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
    } else {
        arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.BLUETOOTH)
    }

    private fun hasPerms() = requiredPerms().all {
        ActivityCompat.checkSelfPermission(this, it) == PackageManager.PERMISSION_GRANTED
    }

    private fun appendLog(s: String) {
        log.append(s).append("\n")
        logView.text = log.toString()
    }

    // Дозволи Bluetooth перевіряються в hasPerms() нижче; lint цього не бачить.
    @SuppressLint("MissingPermission")
    private fun connect() {
        val adapter = BluetoothAdapter.getDefaultAdapter()
        if (adapter == null) { appendLog(getString(R.string.mesh_no_bt)); return }
        if (!hasPerms()) { ActivityCompat.requestPermissions(this, requiredPerms(), REQ_PERMS); return }
        val device: BluetoothDevice = adapter.bondedDevices.firstOrNull() ?: run {
            appendLog(getString(R.string.mesh_no_paired)); return
        }
        appendLog(getString(R.string.mesh_connecting, device.name))
        Thread {
            try {
                val s = device.createRfcommSocketToServiceRecord(SPP_UUID)
                adapter.cancelDiscovery()
                s.connect()
                socket = s
                runOnUiThread { appendLog(getString(R.string.mesh_connected)) }
                listen(s)
            } catch (e: Exception) {
                runOnUiThread { appendLog(getString(R.string.mesh_fail, e.message ?: "")) }
            }
        }.start()
    }

    private fun listen(s: BluetoothSocket) {
        readerThread = Thread {
            try {
                val reader = BufferedReader(InputStreamReader(s.inputStream))
                while (true) {
                    val line = reader.readLine() ?: break
                    runOnUiThread { appendLog("← $line") }
                }
            } catch (_: Exception) {
            }
        }.apply { start() }
    }

    private fun send(msg: String) {
        val s = socket
        if (s == null || !s.isConnected) {
            Toast.makeText(this, getString(R.string.mesh_not_connected), Toast.LENGTH_SHORT).show()
            return
        }
        Thread {
            try {
                OutputStreamWriter(s.outputStream).apply { write(msg + "\n"); flush() }
                runOnUiThread { appendLog("→ $msg") }
            } catch (e: Exception) {
                runOnUiThread { appendLog(getString(R.string.mesh_send_fail, e.message ?: "")) }
            }
        }.start()
    }

    override fun onDestroy() {
        try { socket?.close() } catch (_: Exception) {}
        super.onDestroy()
    }
}
