package com.cannolicream.cannolicream.controlador;

import com.cannolicream.cannolicream.modelo.Producto;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaBuscarProductosTest {

    @Test
    public void buscarMilProductosPorId() throws Exception {
        ProductoDAO dao = new ProductoDAO();
        String prefijo = VolumenTestUtil.nuevoPrefijo("BUSCAR");

        try {
            List<Integer> ids = VolumenTestUtil.crearMilProductos(dao, prefijo);
            assertEquals(1000, ids.size(), "La preparación no creó 1.000 productos");

            long inicio = System.nanoTime();
            for (int i = 0; i < ids.size(); i++) {
                Producto encontrado = VolumenTestUtil.buscarPorId(ids.get(i));
                assertTrue(encontrado != null,
                        "No existe el producto correspondiente al ID " + ids.get(i));
                assertTrue(encontrado.getNombre().startsWith(prefijo),
                        "El producto encontrado no pertenece a esta prueba");
            }

            long tiempo = (System.nanoTime() - inicio) / 1_000_000;
            System.out.println("PRUEBA BUSCAR: productos encontrados = " + ids.size());
            System.out.println("PRUEBA BUSCAR: tiempo = " + tiempo + " ms");
        } finally {
            VolumenTestUtil.limpiar(prefijo);
        }
    }
}
