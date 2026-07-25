-- Scenario 1: Discount to loan interest rates for customers above 60
DECLARE
    v_age NUMBER;
BEGIN
    FOR rec IN (SELECT l.LoanID, c.DOB, l.InterestRate 
                FROM Loans l JOIN Customers c ON l.CustomerID = c.CustomerID) LOOP
        v_age := TRUNC(MONTHS_BETWEEN(SYSDATE, rec.DOB) / 12);
        IF v_age > 60 THEN
            UPDATE Loans
            SET InterestRate = InterestRate - 1
            WHERE LoanID = rec.LoanID;
        END IF;
    END LOOP;
    COMMIT;
END;
/

-- Scenario 2: Promote to VIP
-- Assuming an IsVIP column exists. For now we will just print.
BEGIN
    FOR rec IN (SELECT CustomerID, Balance FROM Customers) LOOP
        IF rec.Balance > 10000 THEN
            DBMS_OUTPUT.PUT_LINE('Customer ' || rec.CustomerID || ' is now VIP.');
        END IF;
    END LOOP;
END;
/

-- Scenario 3: Reminders for loans due in next 30 days
BEGIN
    FOR rec IN (SELECT CustomerID, EndDate FROM Loans WHERE EndDate BETWEEN SYSDATE AND SYSDATE + 30) LOOP
        DBMS_OUTPUT.PUT_LINE('Reminder: Customer ' || rec.CustomerID || ', your loan is due on ' || rec.EndDate);
    END LOOP;
END;
/
