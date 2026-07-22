package com.wipro.jdbc;

/**
 * Scenario7.java
 *
 * Method: String addUser_1(UserBean bean)
 *   a) UserBean is defined in UserBean.java with private variables and getters/setters.
 *   b) Obtain the Connection Object by calling getConnection().
 *   c) Insert a new record using values from the UserBean parameter.
 *        - On success → "Success"
 *        - On fail    → "Fail"
 *   d) main() creates a UserBean, sets values, calls addUser_1() and prints the result.
 *   e) Verify in SQL*Plus: SELECT * FROM UserDetails WHERE UserID = '<id>';
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Scenario7 {

    /**
     * Inserts a new record into UserDetails using the provided UserBean.
     *
     * @param bean the UserBean containing the record data
     * @return "Success" on successful insert, "Fail" otherwise
     */
    public String addUser_1(UserBean bean) {
        String result;
        String sql = "INSERT INTO UserDetails (UserID, Password, Name, IncorrectAttempts, LockStatus, UserType) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            // b) Obtain Connection
            Connection con = DBConnection.getConnection();

            // c) Insert new record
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
        Scenario7 obj = new Scenario7();

        System.out.println("=== Scenario 7: addUser_1 ===");

        // Create and populate UserBean
        UserBean bean = new UserBean();
        bean.setId("MK2001");
        bean.setPassword("MK2001");
        bean.setName("Mohan");
        bean.setIncorrectAttempts(0);
        bean.setLockStatus(0);
        bean.setUserType("Employee");

        System.out.println("Insert result : " + obj.addUser_1(bean));

        // e) Verify in SQL*Plus:
        //    SELECT * FROM UserDetails WHERE UserID = 'MK2001';
        System.out.println("\n[Verify] Run in SQL*Plus: SELECT * FROM UserDetails WHERE UserID = 'MK2001';");
    }
}
