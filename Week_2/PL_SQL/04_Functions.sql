-- Scenario 1: CalculateAge
CREATE OR REPLACE FUNCTION CalculateAge(p_dob DATE) RETURN NUMBER IS
BEGIN
    RETURN TRUNC(MONTHS_BETWEEN(SYSDATE, p_dob) / 12);
END;
/

-- Scenario 2: CalculateMonthlyInstallment
CREATE OR REPLACE FUNCTION CalculateMonthlyInstallment(
    p_loanAmount NUMBER,
    p_interestRate NUMBER,
    p_durationYears NUMBER
) RETURN NUMBER IS
    v_monthlyRate NUMBER;
    v_totalMonths NUMBER;
    v_installment NUMBER;
BEGIN
    v_monthlyRate := (p_interestRate / 100) / 12;
    v_totalMonths := p_durationYears * 12;
    IF v_monthlyRate = 0 THEN
        v_installment := p_loanAmount / v_totalMonths;
    ELSE
        v_installment := (p_loanAmount * v_monthlyRate) / (1 - POWER(1 + v_monthlyRate, -v_totalMonths));
    END IF;
    RETURN ROUND(v_installment, 2);
END;
/

-- Scenario 3: HasSufficientBalance
CREATE OR REPLACE FUNCTION HasSufficientBalance(
    p_accountID NUMBER,
    p_amount NUMBER
) RETURN BOOLEAN IS
    v_balance NUMBER;
BEGIN
    SELECT Balance INTO v_balance FROM Accounts WHERE AccountID = p_accountID;
    RETURN v_balance >= p_amount;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        RETURN FALSE;
END;
/
