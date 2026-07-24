
package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class UserTest {

    private static Connection con;

    private static final String URL = "jdbc:mysql://localhost:3306/foods";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(URL, USER, PASSWORD);

                System.out.println("Database Connected Successfully");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}