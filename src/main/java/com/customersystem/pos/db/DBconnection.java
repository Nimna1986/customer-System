/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.customersystem.pos.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author DINUKA
 */
public class DBconnection {
    
    private static DBconnection dbConnection;
    private Connection connection;

    private DBconnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/customerdb", "root", "SL20061020@dns");
        
    }
    
    public Connection getConnection(){
        return connection;
    }
    
    public static DBconnection getInstance() throws ClassNotFoundException, SQLException{
        if(dbConnection == null){
            dbConnection = new DBconnection();
        }
        return dbConnection;
    }
    
    
    
}
