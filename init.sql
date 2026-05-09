-- Создание таблицы пользователей
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    age INTEGER,
    gender VARCHAR(50)
);

-- Создание таблицы ресторанов
CREATE TABLE IF NOT EXISTS restaurants (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    cuisine_type VARCHAR(50),
    average_check DECIMAL(19, 2),
    user_rating DECIMAL(19, 2) DEFAULT 0.00
);

-- Создание таблицы отзывов с составным первичным ключом
CREATE TABLE IF NOT EXISTS reviews (
    guest_id BIGINT NOT NULL,
    restaurant_id BIGINT NOT NULL,
    rating INTEGER NOT NULL CHECK (rating >= 1 AND rating <= 10),
    review_text TEXT,
    PRIMARY KEY (guest_id, restaurant_id),
    CONSTRAINT fk_review_user FOREIGN KEY (guest_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_review_restaurant FOREIGN KEY (restaurant_id) REFERENCES restaurants(id) ON DELETE CASCADE
);
