package com.cannolicream.cannolicream.controlador;

import com.cannolicream.cannolicream.Conexion;
import com.cannolicream.cannolicream.modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Utilidad compartida por las pruebas de volumen.
 * Cada clase trabaja con un prefijo único para no tocar productos reales.
 */
final class VolumenTestUtil {

    static final int CANTIDAD = 1000;

    private VolumenTestUtil() {
    }

    static String nuevoPrefijo(String operacion) {
        return "PRUEBA_VOL_" + operacion + "_"
                + UUID.randomUUID().toString().replace("-", "").substring(0, 12) + "_";
    }

    static Producto crearProducto(String prefijo, int numero) {
        return new Producto(
                0,
                prefijo + numero,
                5000 + (numero % 1000),
                "Registro generado para prueba de volumen"
        );
    }

    static List<Integer> crearMilProductos(ProductoDAO dao, String prefijo) throws Exception {
        for (int i = 1; i <= CANTIDAD; i++) {
            boolean guardado = dao.registrar(crearProducto(prefijo, i));
            if (!guardado) {
                throw new AssertionError("Falló el registro número " + i);
            }
        }
        return consultarIds(prefijo);
    }

    static List<Integer> consultarIds(String prefijo) throws Exception {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id FROM producto WHERE LEFT(nombre, CHAR_LENGTH(?)) = ? ORDER BY id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new IllegalStateException("No fue posible conectar con MySQL.");
            }
            ps.setString(1, prefijo);
            ps.setString(2, prefijo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getInt("id"));
                }
            }
        }
        return ids;
    }

    static Producto buscarPorId(int id) throws Exception {
        String sql = "SELECT id, nombre, precio, descripcion FROM producto WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new IllegalStateException("No fue posible conectar con MySQL.");
            }
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Producto(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getString("descripcion")
                    );
                }
            }
        }
        return null;
    }

    static int contarPorPrefijo(String prefijo) throws Exception {
        String sql = "SELECT COUNT(*) FROM producto WHERE LEFT(nombre, CHAR_LENGTH(?)) = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new IllegalStateException("No fue posible conectar con MySQL.");
            }
            ps.setString(1, prefijo);
            ps.setString(2, prefijo);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    static void limpiar(String prefijo) throws Exception {
        String sql = "DELETE FROM producto WHERE LEFT(nombre, CHAR_LENGTH(?)) = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new IllegalStateException("No fue posible conectar con MySQL.");
            }
            ps.setString(1, prefijo);
            ps.setString(2, prefijo);
            int eliminados = ps.executeUpdate();
            System.out.println("Registros de prueba limpiados: " + eliminados);
        }
    }
}
