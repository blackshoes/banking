CREATE TABLE accounts (
                          id BIGSERIAL PRIMARY KEY,
                          user_id BIGINT NOT NULL, -- mapping với Auth Service (qua API, không FK trực tiếp)
                          account_number VARCHAR(20) UNIQUE NOT NULL,
                          account_type VARCHAR(50) NOT NULL, -- SAVINGS, CHECKING, WALLET
                          balance DECIMAL(18,2) DEFAULT 0,
                          currency VARCHAR(3) DEFAULT 'VND',
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE account_status_history (
                                        id BIGSERIAL PRIMARY KEY,
                                        account_id BIGINT NOT NULL,
                                        status VARCHAR(20) NOT NULL, -- ACTIVE, FROZEN, CLOSED
                                        changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
