package com.votafacilapp.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de establecer la conexión con la base de datos MySQL.
 *
 * Proyecto: VotaFacilApp
 *
 * @author Rosmery Santana
 */
public class Conexion {

    // Datos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/votafacilapp";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "VotaFaciApp2026*";

    /**
     * Establece la conexión con la base de datos.
     *
     * @return Objeto Connection si la conexión es exitosa.
     */
    public static Connection conectar() {

        Connection conexion = null;

        try {

            // Cargar el Driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Abrir conexión
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("Conexión exitosa.");
            System.out.println("Base de datos: " + conexion.getCatalog());

        } catch (ClassNotFoundException e) {

            System.out.println("No se encontró el Driver de MySQL.");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Error al conectar con MySQL.");
            e.printStackTrace();

        }

        return conexion;
    }

}