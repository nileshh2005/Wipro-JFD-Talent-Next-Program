package com.wipro.jdbc;

/**
 * Scenario10.java
 *
 * Method: ArrayList<UserBean> storeAllRecords()
 *   a) UserBean is defined in UserBean.java with private variables and getters/setters.
 *   b) Obtain the Connection Object by calling getConnection().
 *   c) Retrieve ALL records from UserDetails and store them in an ArrayList.
 *   d) main() calls storeAllRecords() and prints the values.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Scenario10 {

    /**
     * Retrieves all records from the UserDetails table.
     *
     * @return ArrayList of UserBean objects containing all table records
     */
    public ArrayList<UserBean> storeAllRecords() {
        ArrayList<UserBean> list = new ArrayList<>();
        String sql = "SELECT * FROM UserDetails";

        try {
            // b) Obtain Connection
            Connection con = DBConnection.getConnection();

            // c) Retrieve all records
            PreparedStatement pst = con.prepareStatement(sql);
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
        Scenario10 obj = new Scenario10();

        System.out.println("=== Scenario 10: storeAllRecords ===");

        ArrayList<UserBean> allUsers = obj.storeAllRecords();

        System.out.println("Total records fetched : " + allUsers.size());
        for (UserBean bean : allUsers) {
            System.out.println(bean);
        }
    }
}
