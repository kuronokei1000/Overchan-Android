# Overchan Android — актуальный форк

Android-клиент имиджборд. Единственная рабочая ветка: **fork/n-base**.
Репозиторий: https://github.com/kuronokei1000/Overchan-Android

Основа: [a2nc3/Overchan-Android-N](https://github.com/a2nc3/Overchan-Android-N),
ветка testing, 1.9.0-beta22f, коммит 9561053d от 5 октября 2024 года.
Автор исходного Overchan: miku-nyan. Лицензия GPLv3, см. LICENSE.txt.

## Текущее состояние

- Версия приложения: 1.9.0-fork2, versionCode 76.
- applicationId: ru.kuronokei.overchan.fork — отдельная установка рядом с оригиналом.
- AndroidX, Media3 ExoPlayer; управление воспроизведением и перемоткой.
- Исправлены оставшиеся ссылки на старые support-компоненты в XML.
- Вместо ACRA используется локальный обработчик сбоев (last_crash.txt в кэше приложения).
- Debug APK собирается; работа всех функций на телефоне не подтверждена.

Актуальная сборка: [Releases](https://github.com/kuronokei1000/Overchan-Android/releases/latest).
Сборки имеют debug-подпись и предназначены для проверки.

## Сборка

Требуются Java 17, Gradle 8.7, Android SDK 34 и NDK 26.1.10909125.
compileSdk 34; targetSdk 29; minSdk 21. Рецепт среды — build-environment/Dockerfile.

```sh
gradle --no-daemon assembleUnofficialDebug
```

Результат: build/outputs/apk/unofficial/debug/overchan-fork-n-unofficial-debug.apk.
Кэши .gradle, .cxx и каталог build не входят в Git.

На N53S рабочий каталог: /srv/openclaw-work/projects/overchan-upstream-n.
Используется rootless Docker, образ overchan-build:latest.
