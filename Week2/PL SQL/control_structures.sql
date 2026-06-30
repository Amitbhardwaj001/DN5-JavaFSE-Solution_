DECLARE
    num NUMBER := -7;
BEGIN
    IF num > 0 THEN
        DBMS_OUTPUT.PUT_LINE('The number is Positive.');
    ELSIF num < 0 THEN
        DBMS_OUTPUT.PUT_LINE('The number is Negative.');
    ELSE
        DBMS_OUTPUT.PUT_LINE('The number is Zero.');
    END IF;
END;
/