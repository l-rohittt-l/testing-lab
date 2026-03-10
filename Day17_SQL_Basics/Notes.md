# SQL Basics for SDETs

## What is SQL?
SQL (Structured Query Language) is used to query and manipulate relational databases.
As an SDET you use SQL to validate data after UI/API operations.

## RDBMS Concepts
- **Table**: rows and columns (like a spreadsheet)
- **Primary Key**: uniquely identifies a row
- **Foreign Key**: links to another table's primary key
- **Index**: speeds up queries

## Data Types
| Type | Example |
|---|---|
| INT | 1, 42, 100 |
| VARCHAR(n) | 'Alice', 'QA' |
| DECIMAL(10,2) | 85000.00 |
| DATE | '2024-01-15' |
| BOOLEAN | TRUE / FALSE |

## SQL Command Categories
- **DQL** – SELECT (query data)
- **DML** – INSERT, UPDATE, DELETE (modify data)
- **DDL** – CREATE, ALTER, DROP (define structure)
- **DCL** – GRANT, REVOKE (permissions)
- **TCL** – COMMIT, ROLLBACK (transactions)

## Common SDET SQL Validations
```sql
-- 1. Verify record was created
SELECT COUNT(*) FROM users WHERE email = 'test@wipro.com';

-- 2. Validate field value after update
SELECT status FROM orders WHERE order_id = 101;

-- 3. Check no duplicate records
SELECT email, COUNT(*) FROM users GROUP BY email HAVING COUNT(*) > 1;

-- 4. Verify delete removed the row
SELECT * FROM products WHERE product_id = 55;
```

See **sql_practice.sql** for complete examples.
