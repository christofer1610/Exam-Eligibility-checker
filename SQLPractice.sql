-- Generic SQL practice. Syntax for identity columns differs by database.
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    department_id INT,
    salary DECIMAL(10, 2) NOT NULL,
    manager_id INT,
    email VARCHAR(100),
    FOREIGN KEY (department_id) REFERENCES departments(department_id),
    FOREIGN KEY (manager_id) REFERENCES employees(employee_id)
);

INSERT INTO departments VALUES
    (10, 'Engineering'), (20, 'Testing'), (30, 'HR');

INSERT INTO employees (employee_id, employee_name, department_id, salary, manager_id, email) VALUES
    (1, 'Anita', 10, 90000, NULL, 'anita@example.com'),
    (2, 'Bala', 10, 70000, 1, 'bala@example.com'),
    (3, 'Chitra', 20, 70000, NULL, 'chitra@example.com'),
    (4, 'Deepak', 20, 55000, 3, 'deepak@example.com'),
    (5, 'Esha', NULL, 45000, NULL, 'esha@example.com'),
    (6, 'Farah', 10, 70000, 1, 'bala@example.com');

-- 1. Inner join: employees that have a department.
SELECT e.employee_name, d.department_name, e.salary
FROM employees e
JOIN departments d ON d.department_id = e.department_id;

-- 2. Employees without a department.
SELECT e.employee_name
FROM employees e
LEFT JOIN departments d ON d.department_id = e.department_id
WHERE d.department_id IS NULL;

-- 3. Count and average salary by department, including employees with no department.
SELECT COALESCE(d.department_name, 'Unassigned') AS department,
       COUNT(*) AS employee_count,
       AVG(e.salary) AS average_salary
FROM employees e
LEFT JOIN departments d ON d.department_id = e.department_id
GROUP BY d.department_name;

-- 4. Highest-paid employee(s) in each department, including ties.
WITH ranked AS (
    SELECT e.*, DENSE_RANK() OVER (
        PARTITION BY department_id ORDER BY salary DESC
    ) AS salary_rank
    FROM employees e
)
SELECT employee_name, department_id, salary
FROM ranked
WHERE salary_rank = 1;

-- 5. Second-highest distinct salary in the company.
WITH ranked AS (
    SELECT employee_name, salary,
           DENSE_RANK() OVER (ORDER BY salary DESC) AS salary_rank
    FROM employees
)
SELECT employee_name, salary
FROM ranked
WHERE salary_rank = 2;

-- 6. Find duplicate emails. A production query should define whether NULL counts.
SELECT email, COUNT(*) AS copies
FROM employees
WHERE email IS NOT NULL
GROUP BY email
HAVING COUNT(*) > 1;

-- 7. Employee and manager using a self join.
SELECT e.employee_name AS employee,
       m.employee_name AS manager
FROM employees e
LEFT JOIN employees m ON m.employee_id = e.manager_id;

-- 8. Employees paid above their department average.
SELECT e.employee_name, e.salary, e.department_id
FROM employees e
WHERE e.salary > (
    SELECT AVG(other.salary)
    FROM employees other
    WHERE other.department_id = e.department_id
);

-- 9. Departments with at least two employees.
SELECT d.department_name, COUNT(e.employee_id) AS employee_count
FROM departments d
LEFT JOIN employees e ON e.department_id = d.department_id
GROUP BY d.department_name
HAVING COUNT(e.employee_id) >= 2;

-- 10. Safely identify rows to remove when retaining the lowest employee ID per email.
WITH duplicates AS (
    SELECT employee_id,
           ROW_NUMBER() OVER (PARTITION BY email ORDER BY employee_id) AS row_number
    FROM employees
    WHERE email IS NOT NULL
)
SELECT employee_id
FROM duplicates
WHERE row_number > 1;

-- After reviewing that SELECT, database-specific DELETE syntax can remove those IDs.
