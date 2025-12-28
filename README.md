# Автоматизированные тесты для веб и мобильного приложений

Проект содержит:
- веб-тесты на Selenium + TestNG;
- мобильные тесты для Android-приложения Wikipedia Alpha на Appium.

## Отчеты о прохождении тестов

Отчет по веб-тестам:

![Отчет по веб-тестам](img_1.png)

Отчет по мобильным тестам:

![Отчет по мобильным тестам](img.png)

## Требуемое окружение

- JDK 11+
- Maven 3.8+

Для веб-тестов:
- Браузер Google Chrome

Для мобильных тестов:
- Android Studio + Android SDK + мой телефон :)
- Включенная USB-отладка на устройстве
- Node.js
- Appium 2.x:
    - установка: npm install -g appium
    - драйвер для Android: appium driver install uiautomator2

## Структура проекта

```css
.
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── org
    │           └── wikitesting
    │               ├── DriverFactory.java
    │               └── pages
    │                   ├── mobile
    │                   │   ├── AppiumPage.java
    │                   │   └── wiki
    │                   │       └── OnBoardingPage.java
    │                   └── web
    │                       └── WebPage.java
    └── tests
        └── java
            ├── mobile
            │   └── MobileTests.java
            └── web
                └── WebTests.java
```

## Запуск тестов

Веб тестирование:
```
mvn -Dtest=web.WebTests test
```

Мобильное тестирование:
```
mvn -Dtest=mobile.MobileTests test
```