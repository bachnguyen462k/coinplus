CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE coins (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    symbol VARCHAR(255) NOT NULL UNIQUE,
    slug VARCHAR(255) NOT NULL UNIQUE,
    coingecko_id VARCHAR(255) UNIQUE,
    logo_url VARCHAR(255),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_coin_slug ON coins(slug);
CREATE INDEX idx_coin_symbol ON coins(symbol);

CREATE TABLE coin_prices (
    id BIGSERIAL PRIMARY KEY,
    coin_id BIGINT NOT NULL,
    price_usd DECIMAL(30, 8),
    price_vnd DECIMAL(30, 2),
    volume_24h DECIMAL(30, 2),
    market_cap DECIMAL(30, 2),
    change_24h DOUBLE PRECISION,
    updated_at TIMESTAMP,
    CONSTRAINT fk_price_coin FOREIGN KEY (coin_id) REFERENCES coins(id)
);

CREATE TABLE price_history (
    id BIGSERIAL PRIMARY KEY,
    coin_id BIGINT NOT NULL,
    price DECIMAL(30, 8),
    timestamp TIMESTAMP NOT NULL,
    CONSTRAINT fk_history_coin FOREIGN KEY (coin_id) REFERENCES coins(id)
);

CREATE INDEX idx_history_coin_time ON price_history(coin_id, timestamp);

CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE tags (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE articles (
    id BIGSERIAL PRIMARY KEY,
    slug VARCHAR(255) NOT NULL UNIQUE,
    status VARCHAR(50) NOT NULL,
    published_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    thumbnail_url VARCHAR(255),
    category_id BIGINT,
    CONSTRAINT fk_article_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE INDEX idx_article_slug ON articles(slug);
CREATE INDEX idx_article_published ON articles(published_at);

CREATE TABLE article_translations (
    id BIGSERIAL PRIMARY KEY,
    article_id BIGINT NOT NULL,
    language VARCHAR(5) NOT NULL,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    meta_title VARCHAR(255),
    meta_description VARCHAR(255),
    CONSTRAINT fk_translation_article FOREIGN KEY (article_id) REFERENCES articles(id),
    CONSTRAINT uq_article_lang UNIQUE (article_id, language)
);

CREATE TABLE article_tags (
    article_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,
    PRIMARY KEY (article_id, tag_id),
    CONSTRAINT fk_at_article FOREIGN KEY (article_id) REFERENCES articles(id),
    CONSTRAINT fk_at_tag FOREIGN KEY (tag_id) REFERENCES tags(id)
);

-- Insert initial Admin User (password: admin123 - BCrypt encoded)
INSERT INTO users (username, email, password, role)
VALUES ('admin', 'admin@coinplus.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOcd7io.j.Xqe', 'ADMIN');

-- Insert initial Categories
INSERT INTO categories (code) VALUES ('blockchain'), ('market'), ('analysis'), ('technology');
