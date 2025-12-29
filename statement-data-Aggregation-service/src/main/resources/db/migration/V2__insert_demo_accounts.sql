-- Account 1: John Doe (Standard User)
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC1001', 'CUST001', 'John Doe', 2500.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC1001', '2025-12-01', 'Salary Deposit', 3000.00, 'CREDIT'),
                                                                                           ('ACC1001', '2025-12-05', 'Rent Payment', 500.00, 'DEBIT');

-- Account 2: Jane Smith (High Transaction)
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC2002', 'CUST002', 'Jane Smith', 850.75);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC2002', '2025-12-10', 'Grocery Store', 120.50, 'DEBIT'),
                                                                                           ('ACC2002', '2025-12-12', 'Freelance Payment', 400.00, 'CREDIT');

-- Account 3: Robert Brown (Savings)
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC3003', 'CUST003', 'Robert Brown', 15000.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
    ('ACC3003', '2025-12-01', 'Interest Earned', 50.00, 'CREDIT');



-- Account 4
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC4004', 'CUST004', 'Alice Green', 3200.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC4004', '2025-12-03', 'Salary Deposit', 3500.00, 'CREDIT'),
                                                                                           ('ACC4004', '2025-12-08', 'Electricity Bill', 200.00, 'DEBIT');

-- Account 5
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC5005', 'CUST005', 'David Wilson', 1200.50);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC5005', '2025-12-02', 'Grocery Store', 150.00, 'DEBIT'),
                                                                                           ('ACC5005', '2025-12-15', 'Freelance Payment', 500.00, 'CREDIT');

-- Account 6
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC6006', 'CUST006', 'Emma Johnson', 5800.75);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC6006', '2025-12-04', 'Salary Deposit', 6000.00, 'CREDIT'),
                                                                                           ('ACC6006', '2025-12-10', 'Rent Payment', 1000.00, 'DEBIT');

-- Account 7
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC7007', 'CUST007', 'Michael Lee', 450.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC7007', '2025-12-05', 'Coffee Shop', 15.00, 'DEBIT'),
                                                                                           ('ACC7007', '2025-12-12', 'Gift Received', 100.00, 'CREDIT');

-- Account 8
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC8008', 'CUST008', 'Sophia Martinez', 7800.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC8008', '2025-12-01', 'Salary Deposit', 8000.00, 'CREDIT'),
                                                                                           ('ACC8008', '2025-12-09', 'Car Maintenance', 200.00, 'DEBIT');

-- Account 9
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC9009', 'CUST009', 'William Davis', 2300.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC9009', '2025-12-03', 'Freelance Payment', 1500.00, 'CREDIT'),
                                                                                           ('ACC9009', '2025-12-10', 'Restaurant', 200.00, 'DEBIT');

-- Account 10
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC1010', 'CUST010', 'Olivia Taylor', 900.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC1010', '2025-12-06', 'Grocery Store', 100.00, 'DEBIT'),
                                                                                           ('ACC1010', '2025-12-14', 'Gift Received', 300.00, 'CREDIT');

-- Account 11
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC1111', 'CUST011', 'James Anderson', 6700.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC1111', '2025-12-02', 'Salary Deposit', 7000.00, 'CREDIT'),
                                                                                           ('ACC1111', '2025-12-08', 'Utility Bill', 300.00, 'DEBIT');

-- Account 12
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC1212', 'CUST012', 'Isabella Thomas', 4100.50);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC1212', '2025-12-01', 'Freelance Payment', 2000.00, 'CREDIT'),
                                                                                           ('ACC1212', '2025-12-07', 'Shopping', 500.00, 'DEBIT');

-- Account 13
INSERT INTO accounts (account_number, customer_id, account_holder_name, current_balance)
VALUES ('ACC1313', 'CUST013', 'Liam Harris', 1250.00);
INSERT INTO transactions (account_number, transaction_date, description, amount, type) VALUES
                                                                                           ('ACC1313', '2025-12-03', 'Restaurant', 150.00, 'DEBIT'),
                                                                                           ('ACC1313', '2025-12-10', 'Gift Received', 200.00, 'CREDIT');
