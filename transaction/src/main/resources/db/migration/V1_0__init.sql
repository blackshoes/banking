CREATE TABLE transactions (
                              id BIGSERIAL PRIMARY KEY,
                              transaction_code VARCHAR(50) UNIQUE NOT NULL,
                              from_account VARCHAR(20) NOT NULL,
                              to_account VARCHAR(20) NOT NULL,
                              amount DECIMAL(18,2) NOT NULL,
                              currency VARCHAR(3) DEFAULT 'VND',
                              status VARCHAR(20) DEFAULT 'PENDING', -- PENDING, SUCCESS, FAILED
                              created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE transaction_audit (
                                   id BIGSERIAL PRIMARY KEY,
                                   transaction_id BIGINT NOT NULL,
                                   status VARCHAR(20) NOT NULL,
                                   message TEXT,
                                   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);