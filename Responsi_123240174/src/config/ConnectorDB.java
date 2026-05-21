/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.*;

/**
 *
 * @author Lab Informatika
 */
public class ConnectorDB {
    private String jdbc_driver = "com.mysql.cj.jdbc.Driver";
    private String dBName = "employee_db";
    private String url = "jdbc:mysql://localhost:3306/" + dBName;
    private String username = "root";
    private String password = "";
    
    private Connection connect;
    private static boolean isPrinted = false;
   
    public ConnectorDB() {
        try {
            if (!isPrinted) {
                System.out.println(url);
            }
            Class.forName(jdbc_driver);
            connect = DriverManager.getConnection(url, username, password);
            
            if (!isPrinted) {
                System.out.println("Connection successfull");
                isPrinted = true;
            }
        } catch(ClassNotFoundException | SQLException e) {
            System.out.println("Error Connetion: " + e.getMessage());
        }
    }
    
    public Connection getConnection() {
        return connect;
    }
}
