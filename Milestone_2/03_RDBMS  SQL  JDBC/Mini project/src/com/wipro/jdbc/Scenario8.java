package com.wipro.jdbc;

/**
 * Scenario8.java
 *
 * Method: String addUser_2(UserBean bean)
 *   a) UserBean is defined in UserBean.java with private variables and getters/setters.
 *   b) Obtain the Connection Object by calling getConnection().
 *   c) Insert a new record ONLY IF LockStatus == 0.
 *        - On success → "Success"
 *        - On fail    → "Fail"
 *   d) main() creates a UserBean, sets values, calls addUser_2() and prints the result.
 *   e) Verify in SQL*Plus: SELECT * FROM UserDetails WHERE UserID = '<id>';
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Scenario8 {

    /**
     * Inserts a new record into UserDetails only when the bean's LockStatus is 0.
     *
     * @param bean the UserBean containing the record data
     * @return "Success" on successful insert, "Fail" otherwise
     */
    public String addUser_2(UserBean bean) {
        String result;

        // c) Insert only if LockStatus == 0
        if (bean.getLockStatus() != 0) {
            System.out.println("Insert skipped – LockStatus is not 0.");
            return "Fail";
        }

        String sql = "INSERT INTO UserDetails (UserID, Password, Name, IncorrectAttempts, LockStatus, UserType) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            // b) Obtain Connection
            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, bean.getId());
            pst.setString(2, bean.getPassword());
            pst.setString(3, bean.getName());
            pst.setInt   (4, bean.getIncorrectAttempts());
            pst.setInt   (5, bean.getLockStatus());
            pst.setString(6, bean.getUserType());

            int rowsInserted = pst.executeUpdate();

            // Commit the insert
            con.commit();

            result = (rowsInserted > 0) ? "Success" : "Fail";

            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
            result = "Fail";
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            result = "Fail";
        }

        return result;
    }

    // d) main method
    public static void main(String[] args) {
        Scenario8 obj = new Scenario8();

        System.out.println("=== Scenario 8: addUser_2 ===");

        // --- Test 1: LockStatus = 0 (should succeed) ---
        UserBean bean1 = new UserBean();
        bean1.setId("PK3001");
        bean1.setPassword("PK3001");
        bean1.setName("Priya");
        bean1.setIncorrectAttempts(0);
        bean1.setLockStatus(0);       // Lock status is 0 → insert allowed
        bean1.setUserType("Employee");

        System.out.println("Insert (LockStatus=0) : " + obj.addUser_2(bean1));

        // --- Test 2: LockStatus = 1 (should fail) ---
        UserBean bean2 = new UserBean();
        bean2.setId("LK3002");
        bean2.setPassword("LK3002");
        bean2.setName("Locked User");
        bean2.setIncorrectAttempts(3);
        bean2.setLockStatus(1);       // Lock status is 1 → insert NOT allowed
        bean2.setUserType("Employee");

        System.out.println("Insert (LockStatus=1) : " + obj.addUser_2(bean2));

        // e) Verify in SQL*Plus:
        //    SELECT * FROM UserDetails WHERE UserID IN ('PK3001','LK3002');
        System.out.println("\n[Verify] Run in SQL*Plus: SELECT * FROM UserDetails WHERE UserID IN ('PK3001','LK3002');");
    }
}
