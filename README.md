# Учёт скидочных акций

> Курсовой проект по дисциплине «Разработка и сопровождение программных систем».
>
> Автор: Кричфалуши С.В., гр. ПИZ-331 · Вариант 25

## О приложении

Многослойное веб-приложение на платформе Jakarta EE, реализующее учёт скидочных
акций в магазине. Поддерживает полный цикл CRUD-операций над четырьмя
взаимосвязанными моделями данных. Архитектура построена по шаблону
**MVC + Repository** с разделением слоёв контроллеров (сервлеты), репозиториев
(JDBC) и представлений (JSP).

## Технологический стек

| Категория            | Технология                                    |
|----------------------|-----------------------------------------------|
| Язык                 | Java 21 LTS                                   |
| Платформа            | Jakarta EE 9 (Servlet 5.0 / JSP 3.0)          |
| Сервер приложений    | Apache Tomcat 10.0.27                         |
| СУБД                 | PostgreSQL 16 (JDBC 42.7.4)                   |
| Шаблонизатор         | JSP + JSTL 3.0                                |
| Клиент               | Bootstrap 5, Bootstrap Icons, jQuery 3.6      |
| Тестирование         | JUnit 5                                       |
| IDE                  | Eclipse JEE 2024-12 (Dynamic Web Project)     |
| VCS                  | Git, GitHub                                   |

## Модели данных

- **Товары** — `/product` — Каталог товаров ассортимента магазина
- **Типы скидок** — `/discounttype` — Виды скидочных акций и их параметры
- **Статусы скидок** — `/discountstatus` — Возможные статусы скидочных акций
- **Скидочные акции** — `/discountproduct` — Скидки на товары с привязкой к периодам действия

## Архитектурные пакеты

- `discounts.entity` — доменные классы (сущности)
- `discounts.repository` — слой доступа к данным (репозитории)
- `discounts.controller` — слой сервлет-контроллеров
- `discounts.security` — фильтр аутентификации
- `discounts.exception` — типы исключений приложения
- `discounts.config` — загрузка параметров конфигурации

## Развёртывание

```shell
# 1) Создание базы данных
psql -U postgres -h localhost -c "CREATE DATABASE discounts_jee;"

# 2) Применение DDL-скрипта
psql -U postgres -h localhost -d discounts_jee -f src/main/java/config/init_db.sql

# 3) Сборка и развёртывание (Windows)
scripts\deploy.bat
scripts\start.bat
```

Готовое приложение по адресу: http://localhost:8080/discounts/

Полное развёртывание с нуля (включая клонирование): `scripts\clone-and-run.bat`.

## Структура

```
discounts/
├── src/main/
│   ├── java/
│   │   ├── config/                  параметры подключения и DDL
│   │   └── discounts/
│   │       ├── entity/              POJO-классы сущностей
│   │       ├── repository/          интерфейс Repository<T> + реализации
│   │       ├── controller/          сервлеты CRUD
│   │       ├── exception/           DataAccessException
│   │       ├── security/            AuthenticationFilter
│   │       └── config/              AppProperties
│   └── webapp/
│       ├── index.jsp                главная страница
│       ├── views/                   JSP-страницы разделов + header/footer
│       ├── css/ js/ images/         статика
│       └── WEB-INF/
│           ├── web.xml
│           └── lib/                 JAR-зависимости
├── src/test/java/discounts/repository/   JUnit-тесты
└── scripts/                              bat-сценарии управления
```

## Лицензия

Учебный проект, без лицензии на распространение.
