package com.wipro.jdbc;

/**
 * Scenario4.java
 *
 * Method: int getLockStatus()
 *   a) Obtain the Connection Object by calling getConnection().
 *   b) Count total rows where LockStatus = 0.
 *   c) main() calls getLockStatus() and prints the value.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Scenario4 {

    /**
     * Counts the number of records in UserDetails where LockStatus = 0.
     *
     * @return count of rows with LockStatus = 0; -1 on error
     */
    public int getLockStatus() {
        int count = -1;
        String sql = "SELECT COUNT(*) AS cnt FROM UserDetails WHERE LockStatus = 0";

        try {
            // a) Obtain Connection
            Connection con = DBConnection.getConnection();

            // b) Execute aggregate query
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                count = rs.getInt("cnt");
            }

            rs.close();
            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }

        return count;
    }

    // c) main method
    public static void main(String[] args) {
        Scenario4 obj = new Scenario4();

        System.out.println("=== Scenario 4: getLockStatus ===");
        System.out.println("Total records with LockStatus = 0 : " + obj.getLockStatus());
    }
}
