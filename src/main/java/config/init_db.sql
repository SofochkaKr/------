-- Скрипт инициализации БД discounts_jee для проекта Java EE «Учёт скидочных акций»
-- Кодировка: UTF-8 (без BOM). Запуск:
--   psql -U postgres -h localhost -d discounts_jee -f init_db.sql

DROP TABLE IF EXISTS discount_product CASCADE;
DROP TABLE IF EXISTS discount_status CASCADE;
DROP TABLE IF EXISTS discount_type CASCADE;
DROP TABLE IF EXISTS product CASCADE;

CREATE TABLE product (
    product_id BIGSERIAL PRIMARY KEY,
    name_product VARCHAR(255) NOT NULL,
    trademark VARCHAR(150),
    "count" INTEGER DEFAULT 0,
    cost NUMERIC(12,2)
);

CREATE TABLE discount_type (
    discount_type_id BIGSERIAL PRIMARY KEY,
    discount_type_name VARCHAR(150) NOT NULL,
    discount_percent NUMERIC(5,2),
    description TEXT
);

CREATE TABLE discount_status (
    discount_status_id BIGSERIAL PRIMARY KEY,
    discount_status_name VARCHAR(50) NOT NULL
);

CREATE TABLE discount_product (
    discount_product_id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES product(product_id) ON DELETE RESTRICT,
    discount_type_id BIGINT NOT NULL REFERENCES discount_type(discount_type_id) ON DELETE RESTRICT,
    discount_status_id BIGINT NOT NULL REFERENCES discount_status(discount_status_id) ON DELETE RESTRICT,
    start_date DATE,
    finish_date DATE
);

INSERT INTO product (name_product, trademark, "count", cost) VALUES
    ('Кофе молотый Espresso 250г', 'Lavazza',    120, 850.00),
    ('Чай зелёный листовой 100г',  'Greenfield',  85, 420.00),
    ('Шоколад горький 70%',        'Россия',     200, 180.00),
    ('Йогурт натуральный 400г',    'Активиа',     60, 110.00),
    ('Сыр Гауда 250г',             'Hochland',    40, 320.00),
    ('Сок апельсиновый 1л',        'Я',           95, 220.00);

INSERT INTO discount_type (discount_type_name, discount_percent, description) VALUES
    ('Сезонная распродажа',  15.00, 'Скидка на сезонные товары'),
    ('Чёрная пятница',       30.00, 'Большая распродажа в ноябре'),
    ('1+1',                  50.00, 'Скидка 50% при покупке двух единиц товара'),
    ('Скидка на просрочку',  25.00, 'Скидка на товары с истекающим сроком годности');

INSERT INTO discount_status (discount_status_name) VALUES
    ('Действует'), ('Отменена'), ('Завершена'), ('Запланирована');

INSERT INTO discount_product (product_id, discount_type_id, discount_status_id, start_date, finish_date) VALUES
    (1, 1, 1, '2026-05-01', '2026-05-31'),
    (3, 2, 4, '2026-11-25', '2026-11-30'),
    (4, 4, 1, '2026-05-15', '2026-05-25'),
    (5, 3, 1, '2026-05-01', '2026-06-30'),
    (2, 1, 3, '2026-04-01', '2026-04-30');
