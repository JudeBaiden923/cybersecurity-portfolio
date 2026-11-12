-- SQL Security Filtering Portfolio
-- Practice schema: log_in_attempts, employees
-- 1. Failed login attempts after 18:00
SELECT *
FROM log_in_attempts
WHERE login_time > '18:00:00' AND success = 0;

-- 2. Login attempts on the incident date or the day before
SELECT *
FROM log_in_attempts
WHERE login_date = '2022-05-09' OR login_date = '2022-05-08';

-- 3. Login attempts outside Mexico (covers MEX and MEXICO)
SELECT *
FROM log_in_attempts
WHERE country NOT LIKE 'MEX%';

-- 4. Marketing employees in East offices
SELECT *
FROM employees
WHERE department = 'Marketing' AND office LIKE 'East%';

-- 5. Employees in Finance or Sales
SELECT *
FROM employees
WHERE department = 'Finance' OR department = 'Sales';

-- 6. Employees outside Information Technology
SELECT *
FROM employees
WHERE NOT department = 'Information Technology';
