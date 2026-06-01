# PlaylistMaker

Android-приложение для поиска музыки через iTunes API, сохранения треков в избранное и управления плейлистами.

## Функциональность

- Поиск треков через iTunes API с историей запросов
- Добавление и удаление треков из избранного
- Создание плейлистов с названием, описанием и обложкой
- Добавление и удаление треков из плейлистов
- Тёмная и светлая тема с сохранением выбора

## Технологический стек

- **Kotlin** 2.0.21
- **Jetpack Compose** (BOM 2024.09.00)
- **Android SDK**: minSdk 29 · targetSdk 36 · compileSdk 36
- **Android Gradle Plugin** 8.13.2
- **Navigation Compose** 2.9.6
- **Room** 2.7.2 — хранение треков, плейлистов и связей
- **DataStore Preferences** 1.1.7 — история поиска и тема
- **Retrofit** 3.0.0 + Gson — запросы к iTunes API
- **Coil** 2.7.0 — загрузка изображений
- **Coroutines / Flow** — асинхронность и реактивное состояние

## Требования

- **Android Studio** Meerkat 2025.1.1 или новее
- **JDK** 11
- Устройство или эмулятор с Android 10+ (API 29)

## Сборка и запуск

1. Клонируйте репозиторий:
   ```
   git clone <ссылка на репозиторий>
   ```
2. Откройте проект в Android Studio: **File → Open** → выберите папку проекта.
3. Дождитесь завершения синхронизации Gradle (статус внизу экрана).
4. Подключите устройство или запустите эмулятор (API 29+).
5. Нажмите **Run → Run 'app'** (или `Shift+F10`).

## Структура проекта

```
app/src/main/java/com/example/playlistmaker/
├── creator/             # Ручной DI (Creator) и Application (App)
├── data/
│   ├── database/        # Room: Entity, DAO, AppDatabase, Mappers
│   ├── dto/             # Retrofit-модели и сетевой маппинг
│   ├── network/         # Имплементация Retrofit и ItunesApi
│   ├── storage/         # DataStore: история поиска и тема
│   └── repository/      # Реализации репозиториев (Impl)
├── domain/
│   ├── entity/          # Чистые модели данных (Track, Playlist)
│   ├── interactor/      # Интеракторы (бизнес-логика)
│   └── interface/       # Интерфейсы репозиториев (Domain API)
└── ui/
    ├── activity/        # MainActivity (контейнер приложения)
    ├── component/       # Общие UI-компоненты (аналог utils)
    ├── navigation/      # PlaylistHost и навигационные маршруты
    ├── screen/          # Экранные функции Jetpack Compose
    ├── theme/           # Дизайн-система и ThemeViewModel
    └── view_model/       # ViewModels для управления состоянием
```
