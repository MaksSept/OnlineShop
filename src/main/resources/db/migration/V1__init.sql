CREATE TABLE category (
                          id BIGSERIAL PRIMARY KEY,
                          parent_id BIGINT REFERENCES category(id),
                          name TEXT NOT NULL,
                          slug TEXT NOT NULL UNIQUE
);

CREATE TABLE product (
                         id BIGSERIAL PRIMARY KEY,
                         category_id BIGINT REFERENCES category(id),
                         sku TEXT NOT NULL UNIQUE,
                         name TEXT NOT NULL,
                         description TEXT,
                         price NUMERIC(12,2) NOT NULL,
                         active BOOLEAN NOT NULL DEFAULT TRUE,
                         created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX idx_product_category ON product(category_id);
CREATE INDEX idx_product_active ON product(active);

