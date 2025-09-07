/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Models.UserModel;
import Singletons.DBConnection;
import java.sql.*;

/**
 *
 * @author USER
 */
public class UserController {
    public static boolean addUser(UserModel user) throws ClassNotFoundException, SQLException{
        String SQL = "INSERT INTO users (email,password) VALUES(?,?)";
        Connection conneciton = DBConnection.getInstance().getConnection();
        PreparedStatement stm = conneciton.prepareStatement(SQL);
        stm.setObject(1, user.getEmail());
        stm.setObject(2, user.getPassword());
        
        return stm.executeUpdate() > 0;
    }
    
    public static boolean loginUser(String email,String password) throws ClassNotFoundException, SQLException{
        String SQL = "SELECT * FROM users WHERE email = ? AND password = ?";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement stm = connection.prepareStatement(SQL);
        stm.setObject(1, email);
        stm.setObject(2,password);
        ResultSet result = stm.executeQuery();
        return result.next();
    }
}
