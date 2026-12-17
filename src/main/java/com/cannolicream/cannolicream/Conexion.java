
package com.cannolicream.cannolicream;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL;
    private static final String USUARIO;
    private static final String CONTRASENA;

    static {
        String host = System.getenv("MYSQLHOST");
        String port = System.getenv("MYSQLPORT");
        String database = System.getenv("MYSQLDATABASE");

        if (host != null && port != null && database != null) {
            URL = "jdbc:mysql://" + host + ":" + port + "/" + database
                    + "?useSSL=true&serverTimezone=UTC";
            USUARIO = System.getenv("MYSQLUSER");
            CONTRASENA = System.getenv("MYSQLPASSWORD");
        } else {
            URL = "jdbc:mysql://127.0.0.1:13306/cannolicream?useSSL=true&serverTimezone=UTC";
            USUARIO = "root";
            CONTRASENA = "TU_CONTRASEÑA_LOCAL";
        }
    }

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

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