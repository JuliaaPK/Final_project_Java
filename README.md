# Учебный проект "Автоматизация тестирования UI сервиса Доска объявлений"

## Описание проекта
Реализованы автотесты UI учебного сервиса Доска объявлений с использованием Selenide, Cucumber, Gherkin.

Команда для отображения отчета Allure - mvn allure:serve

Запуск тестов можно выполнить через класс Runner или команды mvn test.

## Описание классов с тестами
* AuthorizationSteps - авторизация пользователя
* CreateAdSteps - создание объявления
* DeleteAdSteps - удаление объявления
* EditAdSteps - редактирование объявления
* RegistrationSteps - регистрация пользователя 
* CommonTest - общий настроечный класс для тестов

## Вспомогательные классы
* BrowserFactory - в классе описан фабричный метод для создания драйверов под разные браузеры
* CommonTest - общий настроечный класс для выполнения перед и после всех тестов
* AdInfoPage, EditAdPage, LoginPage, MainPage, PostAnAdPage, RegistrationPage - классы тестируемых страниц сервиса
* CommonPage - общий настроечный класс для страниц AdInfoPage, EditAdPage, LoginPage, MainPage, PostAnAdPage, RegistrationPage
* Urls - адреса API и сервиса
* Пакет actions - вспомогательные методы
* RequestApi - API запросов
* Пакет user - создание объекта пользователя
* Пакет ad - создание объявления
* features - сценарии Gherkin