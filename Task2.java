package com.ADJAVA;

import java.sql.*;

public class Task2 {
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
            //Executing Query
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from student");
            System.out.println("ID"+"NAME"+"MOBILE"+"ADD1"+"ADD2");
            while (rs.next()) {

                System.out.println("|"+ rs.getInt("id") + "|" + rs.getString("name")+ "|" + rs.getString("Add1")
                        + "|" + rs.getString("add2"));
            }
            //Close Connection
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}