package com.wipro.jdbc;

/**
 * DBConnection.java
 * Utility class to establish and return a JDBC connection to Oracle DB.
 *
 * Update the URL, USERNAME, and PASSWORD constants to match your environment.
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // ---------------------------------------------------------------
    // !! Update these constants to match your Oracle DB setup !!
    // ---------------------------------------------------------------
    private static final String DRIVER   = "oracle.jdbc.driver.OracleDriver";
    private static final String URL      = "jdbc:oracle:thin:@localhost:1521:xe";  // or orcl
    private static final String USERNAME = "system";   // your Oracle username
    private static final String PASSWORD = "manager";  // your Oracle password
    // ---------------------------------------------------------------

    /**
     * Returns a JDBC Connection object.
     *
     * @return Connection object
     * @throws ClassNotFoundException if the JDBC driver class is not found
     * @throws SQLException           if a database access error occurs
     */
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName(DRIVER);
        Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        return con;
    }
}
