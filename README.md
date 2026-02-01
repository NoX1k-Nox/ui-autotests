# UI Autotests (Selenium + Appium)

Автотесты для:
- веб-приложения с книгами (Selenium + TestNG)
- Android-приложения Wikipedia (Appium + TestNG)

Проект построен на Page Object Model, поддерживает запуск веб- и мобильных тестов отдельно.

## Требования

### Общее
- JDK 11+
- Maven 3.8+
- Git

### Для веб-тестов
- Установленный браузер (по умолчанию Chrome, также поддерживаются Firefox / Edge)

### Для мобильных тестов
- Android SDK
- Android эмулятор или физическое устройство
- Установленное приложение Wikipedia
  packageName: org.wikipedia
- Запущенный Appium Server
- Node.js (для установки Appium)

## Веб-тесты (Selenium)

### Описание

Тесты проверяют основной пользовательский сценарий работы с сайтом книг:
- Открытие главной страницы и проверка, что список книг отображается
- Переход в категорию **Travel**
- Открытие страницы книги и проверка:
  - наличия названия
  - отображения цены

### Запуск веб-тестов
```mvn test -Dtest=BooksWebTests```

## Мобильные тесты (Appium, Wikipedia Android)

### Описание

Тесты проверяют базовый сценарий работы приложения Wikipedia:
- запуск приложения
- закрытие онбординга / попапов (если появляются)
- поиск статьи
- открытие статьи
- скролл содержимого

Все тесты выполняются последовательно в рамках одной сессии приложения.

## Подготовка окружения

1. Android SDK 
Убедитесь, что Android SDK установлен и переменные окружения заданы:
```bash
export ANDROID_HOME="$HOME/Library/Android/sdk"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
export PATH="$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator"
```

Проверьте:
```adb devices```

2. Appium
Установите Appium и драйвер UiAutomator2:
```bash
npm install -g appium
appium driver install uiautomator2
```
Запустите Appium Server:
```appium --address 127.0.0.1 --port 4723```

По умолчанию используется:
http://127.0.0.1:4723/

3. Эмулятор или устройство
Запустите Android эмулятор подключите физическое устройство с включенным USB-debugging

Убедитесь, что приложение Wikipedia установлено:
```adb shell pm list packages | grep wikipedia```

## Запуск мобильных тестов

```mvn test -Dtest=WikipediaMobileTests```

Параметры (опционально)
```
-DappiumServerUrl=http://127.0.0.1:4723/wd/hub
-DdeviceName=emulator-5554
-DplatformVersion=16
```

Если параметры не заданы, используются значения по умолчанию из DriverFactory.

## Примечания

- Веб-тесты используют Selenium + TestNG
- Мобильные тесты используют Appium + UiAutomator2
- Закрытие онбординга и попапов выполняется только при необходимости
- Все ключевые параметры можно переопределять через -D... без изменения кода
- Проект подходит для локального запуска и CI


