/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.customersystem.pos.controller;

import com.customersystem.model.Customer;
import com.customersystem.pos.db.DBconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author DINUKA
 */
public class customerController {

    public static boolean addCustomer(Customer customer) throws ClassNotFoundException, SQLException {

        Connection connection = DBconnection.getInstance().getConnection();

        PreparedStatement pdst = connection.prepareStatement("insert into customer values (?, ? ,?, ?)");
        pdst.setString(1, customer.getUsername());
        pdst.setString(2, customer.getEmail());
        pdst.setString(3, customer.getContactNumber());
        pdst.setString(4, "" + customer.getId());
        int result = pdst.executeUpdate();

        return result > 0;
    }

    public static boolean updateCustomer(Customer updatedC) throws ClassNotFoundException, SQLException {

        Connection connection = DBconnection.getInstance().getConnection();

        String sql = "update customer set name=?, email=?, contact=? where cusID=?";

        PreparedStatement pdst = connection.prepareStatement(sql);
        pdst.setString(1, updatedC.getUsername());
        pdst.setString(2, updatedC.getEmail());
        pdst.setString(3, updatedC.getContactNumber());
        pdst.setString(4, "" + updatedC.getId());
        
        int result = pdst.executeUpdate();
        
        return result>0;

    }

    public static ResultSet searchCustomer(int cusId) throws ClassNotFoundException, SQLException {
        Connection connection = DBconnection.getInstance().getConnection();
        String sql = "select * from customer where cusID=?";
        
        PreparedStatement pdst = connection.prepareStatement(sql);
        pdst.setString(1, "" + cusId);
        ResultSet resultSet = pdst.executeQuery();
        return resultSet;
    }
    public static ResultSet searchAllCustomer() throws ClassNotFoundException, SQLException {
        Connection connection = DBconnection.getInstance().getConnection();
        String sql = "select * from customer";
        
        PreparedStatement pdst = connection.prepareStatement(sql);
        ResultSet resultSet = pdst.executeQuery();
        return resultSet;
    }
    
       
//        pdst = connection.prepareStatement(sql);
//            pdst.setString(1, "" + id);
//            resultSet = pdst.executeQuery();

    public static boolean deleteCustomer(int userId) throws ClassNotFoundException, SQLException {
        Connection connection = DBconnection.getInstance().getConnection();
        String sql = "delete from customer where cusID=?";
        PreparedStatement pdst = connection.prepareStatement(sql);
        pdst.setString(1, ""+userId);
        int result = pdst.executeUpdate();
        return result>0;
    }
}
