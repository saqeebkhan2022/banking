CREATE TABLE accounts (
                          account_number VARCHAR(20) PRIMARY KEY,
                          customer_id VARCHAR(50) NOT NULL,
                          account_holder_name VARCHAR(100) NOT NULL,
    -- DECIMAL(15,2) matches Java BigDecimal and prevents rounding errors
                          current_balance DECIMAL(15, 2) DEFAULT 0.00,
                          currency VARCHAR(3) DEFAULT 'INR'
);

CREATE TABLE transactions (
    -- BIGSERIAL matches Java Long (64-bit) to prevent ID overflow
                              id BIGSERIAL PRIMARY KEY,
                              account_number VARCHAR(20) NOT NULL,
                              transaction_date DATE NOT NULL,
                              description VARCHAR(255),
                              amount DECIMAL(15, 2) NOT NULL,
                              type VARCHAR(10) NOT NULL, -- 'DEBIT' or 'CREDIT'
                              CONSTRAINT fk_account FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);

-- Indexing for performance when fetching date-range statements
CREATE INDEX idx_tx_acc_date ON transactions(account_number, transaction_date);