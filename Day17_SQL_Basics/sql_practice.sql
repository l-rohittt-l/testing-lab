-- ============================================================
-- Day 17: SQL Practice – Database Validation for SDETs
-- ============================================================

-- ── CREATE TABLE ─────────────────────────────────────────────
CREATE TABLE employees (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    department  VARCHAR(50),
    salary      DECIMAL(10, 2),
    hire_date   DATE,
    is_active   BOOLEAN DEFAULT TRUE
);

CREATE TABLE departments (
    dept_id     INT PRIMARY KEY AUTO_INCREMENT,
    dept_name   VARCHAR(50) NOT NULL,
    location    VARCHAR(100)
);

-- ── INSERT DATA ───────────────────────────────────────────────
INSERT INTO employees (name, department, salary, hire_date) VALUES
('Alice Johnson',  'Engineering', 85000.00, '2021-03-15'),
('Bob Smith',      'QA',          70000.00, '2020-07-01'),
('Carol Williams', 'Engineering', 92000.00, '2019-11-20'),
('David Brown',    'HR',          60000.00, '2022-01-10'),
('Eva Martinez',   'QA',          72000.00, '2021-06-05'),
('Frank Lee',      'Engineering', 88000.00, '2020-09-12'),
('Grace Kim',      'HR',          58000.00, '2023-02-28');

INSERT INTO departments (dept_name, location) VALUES
('Engineering', 'Bangalore'),
('QA',          'Hyderabad'),
('HR',          'Mumbai');

-- ── SELECT with WHERE ─────────────────────────────────────────
-- All employees in Engineering
SELECT * FROM employees WHERE department = 'Engineering';

-- Employees with salary > 80000
SELECT name, salary FROM employees WHERE salary > 80000;

-- Active employees hired after 2020
SELECT name, hire_date FROM employees
WHERE is_active = TRUE AND hire_date > '2020-12-31';

-- ── ORDER BY ──────────────────────────────────────────────────
-- Sort employees by salary descending
SELECT name, salary FROM employees ORDER BY salary DESC;

-- Sort by department, then name alphabetically
SELECT name, department FROM employees ORDER BY department ASC, name ASC;

-- ── AGGREGATE FUNCTIONS ───────────────────────────────────────
SELECT COUNT(*)          AS total_employees   FROM employees;
SELECT AVG(salary)       AS avg_salary        FROM employees;
SELECT MAX(salary)       AS highest_salary    FROM employees;
SELECT MIN(salary)       AS lowest_salary     FROM employees;
SELECT SUM(salary)       AS total_payroll     FROM employees;

-- ── GROUP BY + HAVING ─────────────────────────────────────────
-- Count employees per department
SELECT department, COUNT(*) AS headcount
FROM employees
GROUP BY department;

-- Departments where average salary > 75000
SELECT department, AVG(salary) AS avg_sal
FROM employees
GROUP BY department
HAVING AVG(salary) > 75000;

-- ── JOINs ─────────────────────────────────────────────────────
-- INNER JOIN: employees with their department location
SELECT e.name, e.salary, d.location
FROM employees e
INNER JOIN departments d ON e.department = d.dept_name;

-- LEFT JOIN: all employees, show location if department exists
SELECT e.name, e.department, d.location
FROM employees e
LEFT JOIN departments d ON e.department = d.dept_name;

-- ── UPDATE ────────────────────────────────────────────────────
-- Give a 10% raise to all QA employees
UPDATE employees
SET salary = salary * 1.10
WHERE department = 'QA';

-- Deactivate employees hired before 2020
UPDATE employees
SET is_active = FALSE
WHERE hire_date < '2020-01-01';

-- ── DELETE ────────────────────────────────────────────────────
-- Delete inactive employees (use with care in production!)
DELETE FROM employees WHERE is_active = FALSE;

-- ── WORKING WITH NULLs ────────────────────────────────────────
-- Find employees where department is not set
SELECT * FROM employees WHERE department IS NULL;

-- Replace NULL department with 'Unassigned'
SELECT name, COALESCE(department, 'Unassigned') AS dept FROM employees;

-- ── SUBQUERY ──────────────────────────────────────────────────
-- Employees earning more than the average salary
SELECT name, salary FROM employees
WHERE salary > (SELECT AVG(salary) FROM employees);

-- Employees in departments located in Bangalore
SELECT name FROM employees
WHERE department IN (SELECT dept_name FROM departments WHERE location = 'Bangalore');

-- ── SDET USE CASES ────────────────────────────────────────────
-- Verify a user was inserted after registration
SELECT COUNT(*) FROM employees WHERE name = 'Alice Johnson';

-- Validate salary update (assert value = expected)
SELECT salary FROM employees WHERE name = 'Bob Smith';

-- Check database state after a DELETE API call
SELECT * FROM employees WHERE id = 5;

-- Verify no duplicate email/name entries
SELECT name, COUNT(*) FROM employees GROUP BY name HAVING COUNT(*) > 1;
