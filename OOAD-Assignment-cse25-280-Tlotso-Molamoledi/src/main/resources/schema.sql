CREATE TABLE IF NOT EXISTS Customers (
    customer_id VARCHAR(10) PRIMARY KEY,
    customer_type VARCHAR(12) NOT NULL,
    first_name VARCHAR(50),
    surname VARCHAR(50),
    gender VARCHAR(10),
    company_name VARCHAR(100),
    address VARCHAR(150) NOT NULL,
    contact_number VARCHAR(20),
    password_hash VARCHAR(64),
    source_of_income VARCHAR(100),
    next_of_kin VARCHAR(100),
    next_of_kin_relationship VARCHAR(50),
    proof_of_employment VARCHAR(150),
    date_of_birth DATE,
    registration_number VARCHAR(50),
    contact_person VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS accounts (
    account_number VARCHAR(12) PRIMARY KEY,
    customer_id VARCHAR(10) NOT NULL,
    account_type VARCHAR(12) NOT NULL,
    balance DECIMAL(15,2) NOT NULL DEFAULT 0,
    employer_name VARCHAR(100),
    employer_address VARCHAR(150),
    FOREIGN KEY (customer_id)REFERENCES customers(customer_id) 
);

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id VARCHAR(12)PRIMARY KEY,
    account_number VARCHAR(12)NOT NULL,
    txn_type VARCHAR(30) NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    txn_date TIMESTAMP NOT NULL,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);   