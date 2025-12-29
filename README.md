# avitoSelenium Тестовое задание для Авито QA

## Задание 1

Был разобран скриншот [Bugs.png](https://github.com/avito-tech/tech-internship/blob/main/Tech%20Internships/QA/QA-trainee-assignment-autumn-2025/Bugs.png),
выявленные баги описаны в файле [Задание 1.md](Задание%201.md), объяснен выбор указанного приоритета багов.

## Задание 2

Тест кейсы представлены в файле [TESTCASES.md](TESTCASES.md). 
На выявленные баги оформлены багрепорты в файле [BUGS.md](BUGS.md).

Автоматизация выполнена на языке **Java**, с использованием **Selenium WebDriver**,
фреймворка **TestNG** и **Allure** для создания отчетности. Система сборки **maven**.
Для параметризации использован паттерн **data provider**. Для разработки использован паттерн **POM**.

## Запуск проекта

1. Сначала нужно убедиться, что установлены **Java (JDK)** и **Maven**, а также исполняемые файлы добавлены в **PATH**.
2. Клонируем репозиторий командой `git clone https://github.com/SergeyBazhaykin/avitoSelenium.git`
3. Открыть командную строку в корневой папке проекта `avitoSelenium/`.
4. Выполнить чистую сборку и запуск проекта `mvn clean install test`.

## Генерация отчета Allure

1. Генерация отчета `mvn allure:report`.
2. Открытие отчета в браузере по умолчанию `mvn allure:serve`.