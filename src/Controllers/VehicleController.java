/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Models.VehicleModel;
import Singletons.DBConnection;
import java.sql.*;

/**
 *
 * @author USER
 */
public class VehicleController {
    public static boolean addVehicle(VehicleModel vehicle) throws SQLException, ClassNotFoundException{
        String SQL = "INSERT INTO vehilcles VALUES(?,?)";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement stm = connection.prepareStatement(SQL);
        stm.setObject(1, vehicle.getName());
        stm.setObject(2, vehicle.getOwner());
        return stm.executeUpdate() > 0;
    }
}
