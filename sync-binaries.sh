#!/usr/bin/env bash
# Синхронізація бінарних ресурсів (зображення, шрифти, gradle-wrapper.jar)
# з upstream-репозиторію ares1bat/SurvivalManual-UA (branch ares-demo).
# УВАГА: md-файли не перезаписуються — у цій гілці вони покращені.
set -euo pipefail
git remote add upstream https://github.com/ares1bat/SurvivalManual-UA.git 2>/dev/null || true
git fetch upstream ares-demo
git checkout upstream/ares-demo -- \
  'android/src/main/assets/md/*.png' \
  android/src/main/res/drawable-nodpi/ \
  android/src/main/res/font/ \
  android/src/main/res/mipmap-hdpi/ \
  android/src/main/res/mipmap-mdpi/ \
  android/src/main/res/mipmap-xhdpi/ \
  android/src/main/res/mipmap-xxhdpi/ \
  android/src/main/res/mipmap-xxxhdpi/ \
  assets/ \
  gradle/wrapper/gradle-wrapper.jar
git commit -m "Sync binary assets from upstream ares-demo" || true
echo "Готово. Далі: git push origin ares-full-v0.3"
