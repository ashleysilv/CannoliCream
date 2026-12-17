package com.cannolicream.cannolicream.controlador;

import com.cannolicream.cannolicream.modelo.Producto;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaGuardarProductosTest {

    @Test
    public void guardarMilProductos() throws Exception {
        ProductoDAO dao = new ProductoDAO();
        String prefijo = VolumenTestUtil.nuevoPrefijo("GUARDAR");
        long inicio = System.nanoTime();

        try {
            for (int i = 1; i <= VolumenTestUtil.CANTIDAD; i++) {
                Producto producto = VolumenTestUtil.crearProducto(prefijo, i);
                assertTrue(dao.registrar(producto), "Falló el registro número " + i);
            }

            List<Integer> ids = VolumenTestUtil.consultarIds(prefijo);
            assertEquals(1000, ids.size(), "No se guardaron los 1.000 productos");

            long tiempo = (System.nanoTime() - inicio) / 1_000_000;
            System.out.println("PRUEBA GUARDAR: productos guardados = " + ids.size());
            System.out.println("PRUEBA GUARDAR: tiempo = " + tiempo + " ms");
        } finally {
            VolumenTestUtil.limpiar(prefijo);
        }
    }
}
