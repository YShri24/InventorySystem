/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.inventory.Database;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

/**
 *
 * @author asjad
 */

//Class to retrieve connection for database and login verfication.
public class ConnectionFactory {

    static final String driver = "com.mysql.cj.jdbc.Driver";
    static final String url = "jdbc:mysql://localhost:3306/inventory";
    static String username;
    static String password;

    Properties prop;

    Connection conn = null;
    Statement statement = null;
    ResultSet resultSet = null;

    public ConnectionFactory(){
        try {
            //Username and Password saved as configurable properties to allow changes without recompilation.
            prop = new Properties();
            java.io.InputStream is = null;
            java.io.File file1 = new java.io.File("lib/DBCredentials.xml");
            java.io.File file2 = new java.io.File("InventoryManagementSystem/lib/DBCredentials.xml");
            if (file1.exists()) {
                is = new FileInputStream(file1);
            } else if (file2.exists()) {
                is = new FileInputStream(file2);
            } else {
                is = ConnectionFactory.class.getResourceAsStream("/com/inventory/Database/DBCredentials.xml");
                if (is == null) {
                    is = ConnectionFactory.class.getResourceAsStream("/lib/DBCredentials.xml");
                }
            }
            if (is != null) {
                prop.loadFromXML(is);
                is.close();
            } else {
                throw new java.io.FileNotFoundException("Could not locate DBCredentials.xml in filesystem or classpath.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        username = prop.getProperty("username");
        password = prop.getProperty("password");

        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, username, password);
            statement = conn.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConn() {
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    //Login verification method
    public boolean checkLogin(String username, String password, String userType){
        String query = "SELECT * FROM users WHERE username='"
                + username
                + "' AND password='"
                + password
                + "' AND usertype='"
                + userType
                + "' LIMIT 1";

        try {
            resultSet = statement.executeQuery(query);
            if(resultSet.next()) return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }
}
