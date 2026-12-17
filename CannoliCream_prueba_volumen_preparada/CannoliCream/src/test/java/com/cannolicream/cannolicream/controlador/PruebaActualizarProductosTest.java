package com.cannolicream.cannolicream.controlador;

import com.cannolicream.cannolicream.modelo.Producto;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaActualizarProductosTest {

    @Test
    public void actualizarMilProductos() throws Exception {
        ProductoDAO dao = new ProductoDAO();
        String prefijo = VolumenTestUtil.nuevoPrefijo("ACTUALIZAR");

        try {
            List<Integer> ids = VolumenTestUtil.crearMilProductos(dao, prefijo);
            assertEquals(1000, ids.size(), "La preparación no creó 1.000 productos");

            long inicio = System.nanoTime();
            for (int i = 0; i < ids.size(); i++) {
                Producto producto = VolumenTestUtil.buscarPorId(ids.get(i));
                assertNotNull(producto, "No se encontró el producto con ID " + ids.get(i));

                producto.setNombre(prefijo + "ACTUALIZADO_" + (i + 1));
                producto.setPrecio(15000 + i);
                producto.setDescripcion("Producto actualizado durante la prueba de volumen");

                assertTrue(dao.actualizar(producto),
                        "No se pudo actualizar el producto con ID " + ids.get(i));
            }
            long tiempo = (System.nanoTime() - inicio) / 1_000_000;

            int actualizados = 0;
            for (int i = 0; i < ids.size(); i++) {
                Producto verificado = VolumenTestUtil.buscarPorId(ids.get(i));
                assertNotNull(verificado, "No se encontró el producto actualizado");
                assertEquals(prefijo + "ACTUALIZADO_" + (i + 1), verificado.getNombre());
                assertEquals(15000 + i, verificado.getPrecio(), 0.001);
                actualizados++;
            }

            assertEquals(1000, actualizados);
            System.out.println("PRUEBA ACTUALIZAR: productos actualizados y verificados = " + actualizados);
            System.out.println("PRUEBA ACTUALIZAR: tiempo de actualización = " + tiempo + " ms");
        } finally {
            VolumenTestUtil.limpiar(prefijo);
        }
    }
}
