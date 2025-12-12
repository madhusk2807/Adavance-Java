package com.ADJAVA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class task1  {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        String URL = "jdbc:oracle:thin:@localhost:1522:xe";
        String USER = "system";
        String PASS = "system";
        System.out.println("Madhusudan Kamble Batch 212");
    try {
        //Load Oracle JDBC Driver
        Class.forName("oracle.jdbc.driver.OracleDriver");
        //Establish Connection
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        //Check Connection
        System.out.println("Connection Successful");
        //Close Connection
        con.close();

    } catch (ClassNotFoundException e) {
        System.out.println(e.getMessage());
        }
    catch (SQLException e) {
        System.out.println(e.getMessage());
    }

    }



}
