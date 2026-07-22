# Basic JDBC Operations – Mini Project

## Project Structure

```
Mini project/
├── sql/
│   └── create_table.sql          ← Run this first in SQL*Plus / SQL Developer
└── src/
    └── com/wipro/jdbc/
        ├── DBConnection.java     ← JDBC connection utility (update credentials!)
        ├── UserBean.java         ← POJO for UserDetails table (used in S7–S11)
        ├── Scenario1.java        ← getUserType(String userID)
        ├── Scenario2.java        ← getIncorrectAttempts(String userID)
        ├── Scenario3.java        ← changeUserType(String userID)
        ├── Scenario4.java        ← getLockStatus()
        ├── Scenario5.java        ← changeName(String id, String name)
        ├── Scenario6.java        ← changePassword(String password)
        ├── Scenario7.java        ← addUser_1(UserBean bean)
        ├── Scenario8.java        ← addUser_2(UserBean bean)
        ├── Scenario9.java        ← getUsers(String userType)
        ├── Scenario10.java       ← storeAllRecords()
        └── Scenario11.java       ← getNames()
```

---

## Step 1 – Set Up the Database (SQL*Plus / SQL Developer)

Run `sql/create_table.sql` in Oracle SQL*Plus or SQL Developer:

```sql
-- Connect to Oracle
sqlplus system/manager@localhost:1521/xe

-- Then run the script
@create_table.sql
```

This will:
- Create the `UserDetails` table
- Insert 3 records (Hari, Prasath, Ganesh)

---

## Step 2 – Configure JDBC Connection

Open `src/com/wipro/jdbc/DBConnection.java` and update:

```java
private static final String URL      = "jdbc:oracle:thin:@localhost:1521:xe";
private static final String USERNAME = "system";
private static final String PASSWORD = "manager";
```

> **Note:** Replace with your actual Oracle host, SID/service name, username, and password.

---

## Step 3 – Add Oracle JDBC Driver to Classpath

Download `ojdbc8.jar` (or `ojdbc6.jar`) and add it to your project classpath.

- **Eclipse**: Right-click project → Build Path → Add External JARs → select `ojdbc8.jar`
- **IntelliJ IDEA**: File → Project Structure → Modules → Dependencies → + JAR

---

## Step 4 – Compile & Run

```bash
# Compile (from project root)
javac -cp .;ojdbc8.jar src/com/wipro/jdbc/*.java -d out/

# Run a specific scenario
java -cp out;ojdbc8.jar com.wipro.jdbc.Scenario1
java -cp out;ojdbc8.jar com.wipro.jdbc.Scenario2
# ... and so on for Scenario3 through Scenario11
```

---

## Scenario Summary

| # | Method Signature | Operation | Return |
|---|---|---|---|
| 1 | `String getUserType(String userID)` | SELECT UserType by userID | UserType string |
| 2 | `String getIncorrectAttempts(String userID)` | SELECT IncorrectAttempts, return label | "No Incorrect Attempt" / "One Time" / "Incorrect Attempt Exceeded" |
| 3 | `String changeUserType(String userID)` | UPDATE UserType to Admin | "Update Success" / "Update Failed" |
| 4 | `int getLockStatus()` | COUNT rows where LockStatus=0 | count (int) |
| 5 | `String changeName(String id, String name)` | UPDATE Name by userID | "Success" / "Failed" |
| 6 | `String changePassword(String password)` | UPDATE Password for all Admins | "Changed" / "0" |
| 7 | `String addUser_1(UserBean bean)` | INSERT new record | "Success" / "Fail" |
| 8 | `String addUser_2(UserBean bean)` | INSERT only if LockStatus=0 | "Success" / "Fail" |
| 9 | `ArrayList<UserBean> getUsers(String userType)` | SELECT by UserType into list | ArrayList\<UserBean\> |
| 10 | `ArrayList<UserBean> storeAllRecords()` | SELECT all records into list | ArrayList\<UserBean\> |
| 11 | `String[] getNames()` | SELECT all names into array | String[] |

---

## SQL Verification Queries

After running update/insert scenarios, verify in SQL*Plus:

```sql
-- Check all records
SELECT * FROM UserDetails;

-- Scenario 3 – verify UserType changed
SELECT UserID, UserType FROM UserDetails WHERE UserID = 'TA1002';

-- Scenario 5 – verify Name changed
SELECT UserID, Name FROM UserDetails WHERE UserID = 'RS1003';

-- Scenario 6 – verify Password changed for Admins
SELECT UserID, Password FROM UserDetails WHERE UserType = 'Admin';

-- Scenario 7 – verify new user inserted
SELECT * FROM UserDetails WHERE UserID = 'MK2001';

-- Scenario 8 – verify conditional insert
SELECT * FROM UserDetails WHERE UserID IN ('PK3001', 'LK3002');
```
