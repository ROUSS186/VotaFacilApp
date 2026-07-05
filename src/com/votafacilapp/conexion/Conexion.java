package com.votafacilapp.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Datos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/votafacilapp";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "VotaFaciApp2026*";

    // Método para conectar
    public static Connection conectar() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("Conexión exitosa.");
            System.out.println("Base de datos: " + conexion.getCatalog());

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return conexion;

    }  
    
}       