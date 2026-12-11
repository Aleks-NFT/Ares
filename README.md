# «Арес. Посібник виживання» (демо)

![](assets/banner.png)

Офлайн-посібник з виживання для Android, **адаптований до реалій війни в Україні** й українською мовою — у межах проєкту «Арес» 1 механізованого батальйону 160 ОМБр. Працює без інтернету — під час блекауту, у полі чи за відсутності зв'язку.

> ⚠️ **Це демо-версія (v0.3-ares).** Інформація має **довідковий характер** і **не замінює** статути, настанови та накази ЗСУ, рекомендації ДСНС і МОЗ та практичне навчання з інструктором. Розділи про медицину, дрони й міни ще потребують вичитки медиком та інструктором.

Це форк відкритого застосунку [ligi/SurvivalManual](https://github.com/ligi/SurvivalManual) (GPL-3.0), що базується на публічному польовому статуті Армії США [FM 3-05.70 (FM 21-76)](https://fas.org/irp/doddir/army/fm3-05-70.pdf).

Сайт проєкту «Арес»: [ares1bat.github.io/ares-160-ombr](https://ares1bat.github.io/ares-160-ombr/) · Telegram: [@Ares160ombr](https://t.me/Ares160ombr) · гаряча лінія МОУ (повернення з СЗЧ): **1512**.

## Розділи (v0.3-ares, 17 розділів)

1. Вступ
2. Проєкт «Арес» · 1512 (сайт, Telegram, анонімна заявка, правовий статус СЗЧ)
3. Домедична допомога (MARCH, без дозувань ліків)
4. **Безпека від дронів** (FPV, скиди, розвідники, маскування, чек-листи)
5. Мінна небезпека (не чіпай — познач — повідом)
6. Укриття та позиції
7. Обстріли й повітряна тривога
8. **Погода та небезпеки** (прогноз, тривоги, як погода змінює тактику дронів)
9. Холод і зима
10. Вода
11. Вогонь
12. Орієнтування без GPS
13. Сигнали
14. Психологія і стрес
15. Блекаут (цивільним)
16. Тривожна валіза (цивільним)
17. Джерела та ліцензія

Зображення, які треба перемалювати (англійські написи з оригіналу FM 3-05.70) — перелік із промптами для генерації: [IMAGE_AUDIT.md](IMAGE_AUDIT.md).

Оригінальні розділи про пустелю, тропіки, море, їжу, рослини, тварин, маскування тощо в демо не включено — вони можуть з'явитися в наступних версіях.

## Дизайн

Фірмовий стиль «Арес»: темний фон `#0A0A0B`, бурштинове золото `#EA9A32` / `#FBD373`, червоний акцент `#B50E10`, заголовки — Oswald, текст — Inter, шеврон «Арес» на іконці застосунку. За замовчуванням увімкнена нічна тема. Інтерфейс — українською.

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

