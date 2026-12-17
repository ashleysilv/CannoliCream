package com.cannolicream.cannolicream;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/cannolicream";

    private static final String USUARIO = "root";

    private static final String CONTRASENA = "Nayaboni221108.";

    public static Connection conectar() {

        try {
            // Cargar el controlador de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer conexión
            Connection conexion = DriverManager.getConnection(
                    URL, USUARIO, CONTRASENA
            );

            System.out.println("¡Conexión exitosa con Cannoli Cream!");

            return conexion;

        } catch (Exception e) {

            System.out.println("ERROR AL CONECTAR CON MYSQL:");
            e.printStackTrace();

            return null;
        }
    }
}