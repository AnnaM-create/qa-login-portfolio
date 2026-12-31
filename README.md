# QA Login Portfolio

![UI tests](https://github.com/AnnaM-create/qa-login-portfolio/actions/workflows/ui-tests.yml/badge.svg)

Учебный проект для портфолио Junior QA.

## Объект тестирования
https://the-internet.herokuapp.com/login

## Ручное тестирование
Три ручных сценария выполнены успешно.

## Материалы проекта
- [Тест-кейсы](test_cases.md)
- [Результаты ручных проверок](manual_test_results.md)
- [Пример баг-репорта](bug_reports.md)

## Автоматизация
UI-автотесты: [LoginTest.java](src/test/java/ru/qa/LoginTest.java)

Для запуска нужны JDK 11+, Maven и Chrome.
Команда запуска: `mvn test`.

## Статус
Три UI-автотеста успешно запущены на GitHub Actions.
