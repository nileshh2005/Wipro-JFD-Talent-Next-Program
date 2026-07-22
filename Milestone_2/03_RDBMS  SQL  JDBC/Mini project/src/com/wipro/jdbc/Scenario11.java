package com.wipro.jdbc;

/**
 * Scenario11.java
 *
 * Method: String[] getNames()
 *   a) UserBean is defined in UserBean.java with private variables and getters/setters.
 *   b) Obtain the Connection Object by calling getConnection().
 *   c) Retrieve all Name values from UserDetails and store them in a String array.
 *   d) main() calls getNames() and prints the values.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Scenario11 {

    /**
     * Retrieves all names from the UserDetails table and returns them as a String array.
     *
     * @return String array of all Name values; empty array on error
     */
    public String[] getNames() {
        ArrayList<String> nameList = new ArrayList<>();
        String sql = "SELECT Name FROM UserDetails";

        try {
            // b) Obtain Connection
            Connection con = DBConnection.getConnection();

            // c) Retrieve all names
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                nameList.add(rs.getString("Name"));
            }

            rs.close();
            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }

        // Convert ArrayList to String[]
        return nameList.toArray(new String[0]);
    }

    // d) main method
    public static void main(String[] args) {
        Scenario11 obj = new Scenario11();

        System.out.println("=== Scenario 11: getNames ===");

        String[] names = obj.getNames();

        System.out.println("Total names fetched : " + names.length);
        for (String name : names) {
            System.out.println(name);
        }
    }
}
