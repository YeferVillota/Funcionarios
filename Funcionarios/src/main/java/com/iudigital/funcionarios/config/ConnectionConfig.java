package com.iudigital.funcionarios.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConnectionConfig {
    
    private static final String URL = "jdbc:mysql://localhost:3306/funcionarios";
    private static final String USER = "root";
    private static final String PASSWORD = "yefer.81.jorge";
    
    
    public static Connection coneccion = null;
    public static Connection getConexion() {

        try {
            if (coneccion == null || coneccion.isClosed()) {
                coneccion = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexión exitosa a la base de datos");
            }
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return coneccion;
    }

}
