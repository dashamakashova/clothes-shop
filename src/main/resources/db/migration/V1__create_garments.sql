CREATE TABLE garments (
    id            BIGSERIAL    PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    category      VARCHAR(20)  NOT NULL,
    clothing_size VARCHAR(20)  NOT NULL,
    price         INTEGER      NOT NULL CHECK (price > 0),
    quantity      INTEGER      NOT NULL CHECK (quantity >= 0)
);
