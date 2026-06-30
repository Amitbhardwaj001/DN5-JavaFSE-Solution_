CREATE OR REPLACE PROCEDURE UpdateSalary (
    p_emp_id IN NUMBER,
    p_percentage IN NUMBER
) AS
BEGIN
    UPDATE employees
    SET salary = salary + (salary * p_percentage / 100)
    WHERE employee_id = p_emp_id;
    
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Salary updated successfully.');
END;
/