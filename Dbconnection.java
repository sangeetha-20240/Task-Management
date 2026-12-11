package com.utily.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dbconnection {

    public Connection getconnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/resin",
                "root",
                "root"
            );

            System.out.println("Database connected successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}