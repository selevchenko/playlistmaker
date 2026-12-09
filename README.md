# Playlist Maker

Учебный проект курса «Ассоциированные программы: Андроид-разработка» Яндекс Практикума.
Приложение для поиска треков, собранное на Jetpack Compose.

## Стек

- Kotlin 2.2.10
- Jetpack Compose (BOM 2026.02.01), Material 3
- Navigation Compose 2.10.2
- Koin 4.1.0
- Kotlin Coroutines 1.10.2
- Gson 2.11.0

## Требования

- Android Studio с JBR 25 (проект собран и проверен на JDK 25)
- Gradle 9.6 (через wrapper)
- Android Gradle Plugin 9.4.1
- minSdk 29, compileSdk 37, targetSdk 37

## Сборка и запуск

1. Открыть в Android Studio корневую папку проекта (там, где лежит `settings.gradle.kts`).
2. Дождаться синхронизации Gradle.
3. Выбрать конфигурацию запуска `app` и устройство или эмулятор с Android 10 (API 29) и выше.
4. Нажать Run.

Сборка из терминала:

```bash
./gradlew :app:assembleDebug
```

APK появится в `app/build/outputs/apk/debug/`.

## Структура проекта

```
app/src/main/java/com/example/playlist_maker_android_levchenkosergey/
├── MyApplication.kt        — запуск Koin
├── data/                   — DTO, сетевой клиент (заглушка), репозиторий, DI-модуль
├── domain/                 — модель Track и интерфейс репозитория
├── di/                     — DI-модуль ViewModel
└── ui/
    ├── activity/           — MainActivity
    ├── components/         — общие компоненты экранов
    ├── main/               — главный экран
    ├── navigation/         — PlaylistHost, Screen
    ├── search/             — SearchScreen, DetailsScreen
    ├── setting/            — SettingsScreen
    ├── theme/              — цвета и типографика
    └── view_model/         — SearchViewModel, SearchState
```

## Реализованный функционал

- Главный экран и навигация между экранами.
- Экран настроек: «Поделиться приложением», «Написать разработчикам», «Пользовательское соглашение».
- Экран поиска: поле ввода, иконка поиска, очистка запроса.
- Поиск треков через `SearchViewModel` и состояния `Initial`, `Searching`, `Success`, `Fail`.
- Индикатор загрузки, сообщение «Ничего не найдено» и сообщение об ошибке.
- Переход на экран деталей трека.
