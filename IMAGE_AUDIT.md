# Аудит зображень «Арес. Посібник виживання» — перелік на заміну + промпти для генерації

Версія: v0.3-ares · Дата: 2026-12 · Розташування оригіналів: `android/src/main/assets/md/`

## Чому замінюємо

Усі ілюстрації `fig*.png` — grayscale-скани з англомовного статуту FM 3-05.70: **на них англійські написи** (перевірено, напр. `fig19-06.png` — таблиця «Require assistance / Require medical assistance…» тощо), дрібний розмір (350–600 px), виглядають чужорідно у темній темі застосунку. `banner.png` та `icon_512.png` в `assets/` — уже у фірмовому стилі «Арес», **лишити**.

## Єдиний стиль для генерації (Ares style guide)

- Фон: темний, майже чорний `#0A0A0B`; ілюстрація — flat vector / line art з легким світінням.
- Акценти: бурштинове золото `#EA9A32` і світле золото `#FBD373`; червоний `#B50E10` — лише для небезпеки/акцентів; сталевий сірий `#89827D` для металу/техніки.
- Написи (якщо є): українською, конденсований гротеск на кшталт Oswald для заголовків, Inter для підписів; великі читабельні літери.
- Формат: PNG, ширина 1024 px (пропорції як у оригінала), прозорість не потрібна — під темний фон.
- Не додавати: реальні позивні, частоти, координати, геолокацію, розпізнавальні орієнтири.

## Таблиця заміни (наявні файли)

| # | Файл | Розділ | Що зображено (зараз, англ.) | Промпт для генерації (EN, скопіювати в Midjourney/SD/Flux/Leonardo) |
|---|---|---|---|---|
| 1 | `fig04-02.png` | Medicine (MARCH) | Накладання тиснучої пов'язки на рану | "Flat vector diagram, dark background #0A0A0B, pressure bandage being wrapped around a forearm wound, step arrows in gold #EA9A32, Ukrainian labels 'Тиснуча пов'язка', clean line art, 1024px wide, no gore" |
| 2 | `fig05-01.png` | Shelter | Навіс із пончо на мотузці між деревами | "Flat vector illustration, dark bg #0A0A0B, military poncho tarp shelter strung on a rope between two trees in a forest, gold #EA9A32 guy-lines, Ukrainian label 'Навіс із пончо', line art, 1024px" |
| 3 | `fig05-03.png` | Shelter | Пончо-намет на А-подібній рамі | "Flat vector, dark bg, A-frame poncho tent in pine forest at dusk, gold frame #EA9A32, label 'Пончо-намет', minimal line art, 1024px" |
| 4 | `fig05-09.png` | Shelter | Польовий навіс із природних матеріалів + екран-відбивач для вогнища | "Flat vector, dark bg, lean-to shelter made of branches and leaves with a log heat reflector behind a small fire, gold accents #EA9A32, Ukrainian labels 'Навіс', 'Екран', 1024px" |
| 5 | `fig05-11.png` | Shelter | Курінь із опалого листя (debris hut) | "Flat vector cross-section, dark bg, debris hut: branch frame covered with 60 cm of leaves, dry bedding inside, gold outline #EA9A32, label 'Курінь із листя', 1024px" |
| 6 | `fig05-12.png` | Shelter | Снігова яма біля дерева | "Flat vector, snowy scene dark bg, snow cave dug under a spruce tree, entrance tunnel, gold accents, Ukrainian label 'Снігова яма', line art, 1024px" |
| 7 | `fig06-07.png` | Water | Пакет для збирання вологи з листя (transpiration bag) | "Flat vector diagram, dark bg, plastic bag tied over leafy branch collecting condensation, droplets, gold arrows #EA9A32, label 'Збір роси з листя', 1024px" |
| 8 | `fig06-08.png` | Water | Підземний дистилятор (solar still) | "Flat vector cross-section, dark bg, solar still: hole in ground, plastic sheet, cup in center, sun rays, water droplets, gold #EA9A32, labels 'Дистилятор', 'Чашка', 1024px" |
| 9 | `fig06-10.png` | Water | Саморобні фільтри для води (шаруватий) | "Flat vector cutaway, dark bg, layered DIY water filter: gravel, sand, charcoal, cloth in a bottle, dirty water in, clean drops out, gold labels in Ukrainian, 1024px" |
| 10 | `fig07-01.png` | Fire | Види вогневих екранів (windbreaks) | "Flat vector, dark bg, three types of fire windbreaks around a campfire: stone wall, log wall, poncho screen, gold fire #EA9A32, Ukrainian labels, 1024px" |
| 11 | `fig07-02.png` | Fire | Дакотська яма (hobo stove) | "Flat vector cross-section, dark bg, Dakota fire pit: two holes connected by tunnel, fire in one, air intake in the other, minimal smoke, gold flame, label 'Дакотська яма', 1024px" |
| 12 | `fig07-03.png` | Fire | Основа для вогнища на снігу (колоди) | "Flat vector, snowy ground, campfire on a platform of green logs above snow, gold fire, label 'Основа на снігу', dark bg, 1024px" |
| 13 | `fig07-05.png` | Fire | Способи складання вогнища (teepee, log cabin, star) | "Flat vector, dark bg, three campfire structures side by side: teepee, log cabin, star fire, gold flames #EA9A32, Ukrainian labels 'Шалаш', 'Зруб', 'Зірковий', 1024px" |
| 14 | `fig07-06.png` | Fire | Розпалювання вогню лінзою/збільшувальним склом | "Flat vector, dark bg, hand holding magnifying glass focusing sunbeam onto tinder, gold sun rays and flame spark, label 'Розпал лінзою', 1024px" |
| 15 | `fig07-08.png` | Fire | Лучок і свердло (bow drill) | "Flat vector diagram, dark bg, bow drill fire-making: bow, spindle, fireboard, smoke point, gold accents, Ukrainian labels 'Лучок', 'Свердло', 1024px" |
| 16 | `fig15-01.png` | Cold | Таблиця вітро-холодового індексу (wind chill) | "Dark infographic table #0A0A0B, wind chill chart: temperature vs wind speed grid with color zones from gold #EA9A32 to red #B50E10, all labels in Ukrainian ('Вітер, м/с', 'Відчувається як'), clean UI style, 1024px" |
| 17 | `fig15-03.png` | Cold | Саморобні сонцезахисні окуляри | "Flat vector, dark bg, DIY snow goggles made from cardboard/wood with slit, on snow, gold strap, label 'Саморобні окуляри від снігової сліпоти', 1024px" |
| 18 | `fig15-05.png` | Cold | Навіс із природних матеріалів (зима) | "Flat vector, winter forest dark bg, lean-to of branches and spruce boughs against wind, snow, gold accents, label 'Зимовий навіс', 1024px" |
| 19 | `fig15-06.png` | Cold | Повалене дерево як укриття від вітру | "Flat vector, dark winter scene, fallen tree trunk used as windbreak wall, person in sleeping bag behind it, snow, gold outline, label 'Повалене дерево — стінка від вітру', 1024px" |
| 20 | `fig15-07.png` | Cold | Вогнище для готування + пічка в зимовому укритті | "Flat vector, dark bg, small stove and cooking fire inside a winter shelter, pot on stove, gold fire, labels 'Пічка', 'Вогнище', 1024px" |
| 21 | `fig18-01.png` | DirectionFinding | Метод тіні від жердини (stick shadow) | "Flat vector diagram, dark bg, vertical stick on ground with two shadow marks 15 min apart, line west-east, compass arrows, gold #EA9A32, Ukrainian labels 'Захід', 'Схід', 'Метод тіні', 1024px" |
| 22 | `fig18-02.png` | DirectionFinding | Метод годинника ( analog watch sun compass) | "Flat vector, dark bg, analog watch face with hour hand pointed at sun, bisector to 12 pointing south, sun icon, labels 'Південь', 'Годинник', gold accents, 1024px" |
| 23 | `fig18-03.png` | DirectionFinding | Великий Віз і Кассіопея, Полярна зоря | "Flat vector night sky, dark bg #0A0A0B, Big Dipper constellation and Cassiopeia, dashed line 5x to Polaris, gold stars #FBD373, labels 'Великий Віз', 'Кассіопея', 'Полярна зоря', 'Північ', 1024px" |
| 24 | `fig19-04.png` | Signaling | Наведення сигнального дзеркала | "Flat vector, dark bg, hand holding signal mirror reflecting sunbeam to a distant aircraft, gold beam #FBD373, labels 'Дзеркало', 'Промінь на ціль', 1024px" |
| 25 | `fig19-06.png` | Signaling | Таблиця кодів «земля — повітря» (ground-air codes) | "Dark infographic table #0A0A0B, ground-to-air signal codes, ALL text in Ukrainian: V — 'Потрібна допомога', X — 'Потрібна медична допомога', N — 'Ні', Y — 'Так', стрілка — 'Рухатися в цьому напрямку', gold symbols, 1024px" |
| 26 | `fig19-07.png` | Signaling | Сигнали тілом (body signals) | "Flat vector, dark bg, silhouettes showing body signals: arms up = danger/stop, wave = advance, pointing = direction, gold figures #EA9A32, Ukrainian labels, 1024px" |

## Нові зображення для розділу «Безпека від дронів» (немає жодного — додати)

| # | Нова назва файлу | Що зображено | Промпт (EN) |
|---|---|---|---|
| D1 | `fig_drones_01.png` | Схема демаскуючих ознак солдата з повітря: рух, тінь, блиск, тепловий слід | "Top-down flat vector diagram, dark bg #0A0A0B, soldier silhouette with highlighted heat glow, shadow, glint icons, red warning accents #B50E10, Ukrainian labels 'Рух', 'Тінь', 'Блиск', 'Тепло', 1024px, no real locations" |
| D2 | `fig_drones_02.png` | Правильне укриття від FPV: окоп із накриттям із дощок+ґрунту+сітки, два виходи | "Flat vector cross-section, dark bg, FPV-proof dugout: wooden logs + soil + camo net roof, two exits, red drone icon above with blocked path, gold structure, labels 'Накриття', 'Запасний вихід', 1024px" |
| D3 | `fig_drones_03.png` | Дії при звуку дрона: крик «Дрон!», напрямок, біг до укриття стрілками | "Flat vector sequence, dark bg, 3 panels: 1) soldier shouts pointing at sky, 2) sprint zigzag to trench, 3) inside shelter; gold arrows, red drone silhouette, labels '«Дрон!» + напрямок', 'Різкий рух до укриття', 1024px" |
| D4 | `fig_drones_04.png` | Антидронова сітка над позицією/дорогою | "Flat vector, dark bg, anti-drone net/cage over a trench and road, drone bouncing off, gold net #EA9A32, red drone, label 'Антидронова сітка', 1024px" |
| D5 | `fig_drones_05.png` | Міна-«пелюстка» ПФМ-1 поруч із слідом у траві + знак «небезпека» | "Flat vector, dark bg, small butterfly-shaped PFM-1 mine half-hidden in grass next to boot print, red warning triangle, label 'ПФМ-1 «пелюстка» — не чіпай!', 1024px" |
| D6 | `fig_drones_06.png` | Чек-лист «на вихід»: телефон вимкнений, маскування, «очі неба», укриття поруч | "Dark infographic checklist card #0A0A0B, gold checkboxes #EA9A32, icons: phone off, camo, eye to sky, shelter; Ukrainian text 'Чек-лист перед виходом', clean UI, 1024px" |

## Технічні примітки

- Замінювати файли з тими самими іменами (`fig04-02.png` тощо), щоб не чіпати markdown-посилання; нові D1–D6 додати з посиланнями в `Drones.md`.
- Рекомендований розмір: ширина 1024 px, PNG, оптимізація (TinyPNG) — застосунок має лишатися легким офлайн.
- Перед релізом: перевірка OPSEC (no real unit data, no geotags/EXIF — згенеровані файли чисті за замовчуванням).
