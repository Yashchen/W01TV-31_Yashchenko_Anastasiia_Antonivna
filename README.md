# Power Quality Monitor — практична робота №1, варіант 20

Навчальний Android-застосунок для теми **«Система контролю якості електроенергії»**.

## Що реалізовано

- стартовий екран `Hello World` на Jetpack Compose;
- окремий Gradle-модуль `:core:quality` для моделі вимірювань та оцінювання стану;
- Compose Dashboard з картками напруги, частоти, THD, коефіцієнта потужності, струму й активної потужності;
- кнопка оновлення демонстраційних вимірювань та графік історії THD;
- форми входу й реєстрації з локальною перевіркою введених значень;
- unit-тести для логіки оцінювання якості електроенергії.

## Важливо

Значення показників створюються локальним генератором випадкових чисел. Застосунок не підключений до електролічильника, датчиків або зовнішнього API. Пороги оцінювання є навчальними прикладами, а не нормативними межами для підтвердження якості електроенергії.

Форми входу та реєстрації також демонстраційні: вони перевіряють формат полів локально, без сервера та збереження облікових записів.

## Структура

```text
PowerQualityMonitor/
├── app/
│   ├── src/main/AndroidManifest.xml
│   ├── src/main/java/ua/kpi/powerquality/
│   │   ├── MainActivity.kt
│   │   └── ui/
│   │       ├── PowerQualityApp.kt
│   │       ├── WelcomeScreen.kt
│   │       ├── AuthScreen.kt
│   │       ├── DashboardScreen.kt
│   │       └── theme/Theme.kt
│   └── src/main/res/drawable/ic_power_grid.xml
├── core/quality/
│   ├── src/main/kotlin/.../PowerQuality.kt
│   └── src/test/kotlin/.../PowerQualityTest.kt
├── gradle/libs.versions.toml
├── settings.gradle.kts
└── build.gradle.kts
```

## Технології та версії

- Kotlin 2.2.21
- Android Gradle Plugin 8.13.2
- Gradle 8.13
- Jetpack Compose BOM 2026.11.01
- Material 3
- compileSdk / targetSdk 36, minSdk 26
- JDK 17

## Як відкрити та запустити

1. Встановіть Android Studio та Android SDK Platform 36.
2. Відкрийте Android Studio → **Open** → оберіть папку `PowerQualityMonitor`.
3. Дочекайтеся синхронізації Gradle. Для збірки потрібен JDK 17 або сумісніший JDK, який підтримує ваша версія Android Studio.
4. Під час першої синхронізації Gradle-скрипт `gradlew.bat` (Windows) або `gradlew` (macOS/Linux) завантажить Gradle 8.13 з офіційного сервера, якщо його ще немає в локальній теці користувача. Для цього потрібне підключення до інтернету. Це bootstrap-скрипти для запуску Gradle; стандартний `gradle-wrapper.jar` до архіву не включений.
5. Створіть Android Emulator (API 26 або новіший) або під'єднайте Android-пристрій із USB debugging.
6. Запустіть конфігурацію `app` кнопкою **Run**.
7. Перевірте стартовий екран, реєстрацію, вхід та кнопку оновлення показників.

## Unit-тести

Після налаштування Gradle можна запустити:

```bash
./gradlew :core:quality:test  # macOS/Linux

# Windows PowerShell / CMD:
.\gradlew.bat :core:quality:test
```

## Публікація на GitHub

Створіть порожній репозиторій на GitHub, наприклад `PowerQualityMonitor-Variant20`, без README та .gitignore, а потім виконайте в корені проєкту:

```bash
git init
git add .
git commit -m "Initial commit: Power Quality Monitor"
git branch -M main
git remote add origin https://github.com/<USERNAME>/PowerQualityMonitor-Variant20.git
git push -u origin main
```

Замініть `<USERNAME>` на свій GitHub username. Після публікації вставте фактичне посилання на репозиторій у титульний аркуш звіту.

## Скриншоти

Папка `screens/` містить ілюстративні макети екранів для попереднього перегляду. Вони не є знімками Android Emulator. Перед здачею замініть їх на реальні скриншоти після запуску застосунку в Android Studio.
