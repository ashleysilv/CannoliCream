package com.cannolicream.cannolicream.controlador;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaEliminarProductosTest {

    @Test
    public void eliminarMilProductos() throws Exception {
        ProductoDAO dao = new ProductoDAO();
        String prefijo = VolumenTestUtil.nuevoPrefijo("ELIMINAR");

        try {
            List<Integer> ids = VolumenTestUtil.crearMilProductos(dao, prefijo);
            assertEquals(1000, ids.size(), "La preparación no creó 1.000 productos");

            long inicio = System.nanoTime();
            for (int i = 0; i < ids.size(); i++) {
                assertTrue(dao.eliminar(ids.get(i)),
                        "No se pudo eliminar el producto con ID " + ids.get(i));
            }
            long tiempo = (System.nanoTime() - inicio) / 1_000_000;

            int restantes = VolumenTestUtil.contarPorPrefijo(prefijo);
            assertEquals(0, restantes, "Quedaron productos de prueba sin eliminar");

            System.out.println("PRUEBA ELIMINAR: productos eliminados = " + ids.size());
            System.out.println("PRUEBA ELIMINAR: registros restantes = " + restantes);
            System.out.println("PRUEBA ELIMINAR: tiempo = " + tiempo + " ms");
        } finally {
            VolumenTestUtil.limpiar(prefijo);
        }
    }
}
