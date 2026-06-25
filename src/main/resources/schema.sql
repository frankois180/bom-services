CREATE TABLE IF NOT EXISTS products (
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS bom_items (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT         NOT NULL,
    material   VARCHAR(255)   NOT NULL,
    quantity   DECIMAL(19, 4) NOT NULL,
    CONSTRAINT fk_bom_product FOREIGN KEY (product_id) REFERENCES products (id)
);
