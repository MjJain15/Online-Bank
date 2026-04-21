CREATE DATABASE online_banking;
USE online_banking;

-- Table for User Accounts
CREATE TABLE accounts (
    account_no INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    balance DECIMAL(10, 2) DEFAULT 0.00
);

-- Table for Transaction History
CREATE TABLE transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    account_no INT,
    type VARCHAR(20), -- 'Deposit', 'Withdrawal', 'Transfer'
    amount DECIMAL(10, 2),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_no) REFERENCES accounts(account_no)
);

-- Trigger to log balance changes automatically
DELIMITER //
CREATE TRIGGER after_balance_update
AFTER UPDATE ON accounts
FOR EACH ROW
BEGIN
    IF OLD.balance != NEW.balance THEN
        INSERT INTO transactions (account_no, type, amount)
        VALUES (NEW.account_no, 'Update', NEW.balance - OLD.balance);
    END IF;
END //
DELIMITER ;
