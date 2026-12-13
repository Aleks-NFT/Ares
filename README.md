# Посібник виживання UA (демо)

![](assets/banner.png)

Офлайн-посібник з виживання для Android, **адаптований до реалій війни в Україні** й українською мовою. Працює без інтернету — під час блекауту, у полі чи за відсутності зв'язку.

> ⚠️ **Це демо-версія (v0.3-ares).** Інформація має **довідковий характер** і **не замінює** статути, настанови та накази ЗСУ, рекомендації ДСНС і МОЗ та практичне навчання з інструктором.

Це форк відкритого застосунку [ligi/SurvivalManual](https://github.com/ligi/SurvivalManual) (GPL-3.0), що базується на публічному польовому статуті Армії США [FM 3-05.70 (FM 21-76)](https://fas.org/irp/doddir/army/fm3-05-70.pdf).

## Розділи демо

1. Вступ (екстрені номери 112/101/102/103/104)
2. Домедична допомога (MARCH, без дозувань ліків)
3. Повітряна тривога й обстріли
4. Мінна небезпека (не чіпай — познач — повідом)
5. Блекаут
6. Тривожна валіза
7. Психологія і стрес
8. Вода
9. Холод і зима
10. Укриття в полі
11. Вогонь
12. Орієнтування без GPS
13. Сигнали
14. Джерела та ліцензія

Оригінальні розділи про пустелю, тропіки, море, їжу, рослини, тварин, маскування тощо в демо не включено — вони можуть з'явитися в наступних версіях.

## Дизайн

Національні кольори: синій `#0057B7`, жовтий `#FFD700`. Інтерфейс — українською.

## Що нового у v0.3-ares

- **Інструменти (100% офлайн):** таймер турнікета, метроном СЛР (~110 уд/хв), картки (азбука Морзе, радіоалфавіт НАТО, шкала Бофорта, сигнали лиха), калькулятор UTM, чеклісти готовності (дім / валіза / авто / позиція)
- **Mesh-чат PoC:** офлайн Bluetooth-чат між спарованими пристроями + швидкі статуси (OK / ПОРАНЕНИЙ / SOS / БК закінчується)
- Нові розділи: «Перші 60 секунд», РХБ-захист, цифрова безпека у війні, евакуація, дисципліна зв'язку, спека; доповнення Medicine/Blackout/AirRaid/Psychology
- План розвитку: `PLAN-v0.2.md`, ресерч офлайн-екосистеми: `RESEARCH-OFFLINE-WAR.md`

## Встановлення APK (Android 5.0+)

1. Завантажте `.apk` зі сторінки [Releases](https://github.com/ares1bat/SurvivalManual-UA/releases).
2. Перевірте контрольну суму SHA-256 (вона вказана в описі релізу).
3. Відкрийте файл на телефоні; за потреби дозвольте «Встановлення з невідомих джерел» для вашого файлового менеджера чи браузера.
4. Це **debug-збірка** (підписана тестовим ключем), призначена для демонстрації.

## Збірка з вихідного коду

```
./gradlew assembleDebug
```

Потрібні JDK 17 та Android SDK (platform 34). Контент — у `android/src/main/assets/md`.

## Ліцензія

GNU GPL v3 (див. `COPYING`). Оригінальний код і контент — © ligi та спільнота SurvivalManual; текст ґрунтується на FM 3-05.70.

### Original license notice

THIS SOFTWARE IS PROVIDED "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING,
BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT,
INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION)
HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
(INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE,
EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.

