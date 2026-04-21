CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    account_number VARCHAR(50) NOT NULL UNIQUE,
    balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL,
    type VARCHAR(20) NOT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    category VARCHAR(100),
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE
);

-- Seed Data (Password is 'password123' hashed using BCrypt)
-- We use INSERT IGNORE to prevent duplicate entries on restarts
INSERT IGNORE INTO users (id, name, email, password_hash)
VALUES (1, 'John Doe', 'user@demo.com', '$2a$10$UoO3pZ.dM8mD.P9V18D3bO.A2wJ67kZ0p0yqg0Y8bItxP9OQ2Yk0C');

INSERT IGNORE INTO accounts (id, user_id, account_number, balance)
VALUES (1, 1, '1234567890', 15000.00);

INSERT IGNORE INTO transactions (id, account_id, type, amount, category, description, created_at)
VALUES (1, 1, 'DEBIT', 120.50, 'Shopping', 'Amazon Purchase', '2023-04-01 10:30:00');

INSERT IGNORE INTO transactions (id, account_id, type, amount, category, description, created_at)
VALUES (2, 1, 'CREDIT', 4500.00, 'Income', 'Tech Corp Inc.', '2023-03-31 09:00:00');

INSERT IGNORE INTO transactions (id, account_id, type, amount, category, description, created_at)
VALUES (3, 1, 'DEBIT', 35.00, 'Food', 'Starbucks', '2023-03-30 19:45:00');
