-- ============================================================
-- SQL Script: Create UserDetails Table and Insert Records
-- ============================================================

-- Create the UserDetails table
CREATE TABLE UserDetails (
    UserID          VARCHAR2(200),
    Password        VARCHAR2(200),
    Name            VARCHAR2(200),
    IncorrectAttempts NUMBER(2),
    LockStatus      NUMBER(2),
    UserType        VARCHAR2(200)
);

-- Insert records
INSERT INTO UserDetails VALUES ('AB1001', 'AB1001', 'Hari',   0, 0, 'Admin');
INSERT INTO UserDetails VALUES ('TA1002', 'TA1002', 'Prasath', 0, 0, 'Employee');
INSERT INTO UserDetails VALUES ('RS1003', 'RS1003', 'Ganesh', 0, 0, 'Employee');

COMMIT;

-- Verify inserted records
SELECT * FROM UserDetails;
