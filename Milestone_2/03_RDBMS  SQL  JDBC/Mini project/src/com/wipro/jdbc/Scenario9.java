package com.wipro.jdbc;

/**
 * Scenario9.java
 *
 * Method: ArrayList<UserBean> getUsers(String userType)
 *   a) UserBean is defined in UserBean.java with private variables and getters/setters.
 *   b) Obtain the Connection Object by calling getConnection().
 *   c) Retrieve all records whose UserType matches the parameter and store in an ArrayList.
 *   d) main() calls getUsers() and prints the values.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Scenario9 {

    /**
     * Retrieves all UserDetails records with the specified UserType.
     *
     * @param userType the user type to filter on (e.g., "Admin", "Employee")
     * @return ArrayList of UserBean objects matching the given UserType
     */
    public ArrayList<UserBean> getUsers(String userType) {
        ArrayList<UserBean> list = new ArrayList<>();
        String sql = "SELECT * FROM UserDetails WHERE UserType = ?";

        try {
            // b) Obtain Connection
            Connection con = DBConnection.getConnection();

            // c) Retrieve records for the given userType
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, userType);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                UserBean bean = new UserBean();
                bean.setId               (rs.getString("UserID"));
                bean.setPassword         (rs.getString("Password"));
                bean.setName             (rs.getString("Name"));
                bean.setIncorrectAttempts(rs.getInt   ("IncorrectAttempts"));
                bean.setLockStatus       (rs.getInt   ("LockStatus"));
                bean.setUserType         (rs.getString("UserType"));
                list.add(bean);
            }

            rs.close();
            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }

        return list;
    }

    // d) main method
    public static void main(String[] args) {
        Scenario9 obj = new Scenario9();

        System.out.println("=== Scenario 9: getUsers ===");

        System.out.println("\n--- Admin Users ---");
        ArrayList<UserBean> admins = obj.getUsers("Admin");
        for (UserBean bean : admins) {
            System.out.println(bean);
        }

        System.out.println("\n--- Employee Users ---");
        ArrayList<UserBean> employees = obj.getUsers("Employee");
        for (UserBean bean : employees) {
            System.out.println(bean);
        }
    }
}
