package BankManagementSystem12;

import java.sql.*;

public class Conn {
    public Connection connection;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bank",
                    "root",
                    "Shubham@123");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}