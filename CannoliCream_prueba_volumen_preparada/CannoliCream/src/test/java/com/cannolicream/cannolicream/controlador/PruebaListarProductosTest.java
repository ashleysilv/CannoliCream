package com.cannolicream.cannolicream.controlador;

import com.cannolicream.cannolicream.modelo.Producto;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaListarProductosTest {

    @Test
    public void listarMilProductos() throws Exception {
        ProductoDAO dao = new ProductoDAO();
        String prefijo = VolumenTestUtil.nuevoPrefijo("LISTAR");

        try {
            VolumenTestUtil.crearMilProductos(dao, prefijo);

            long inicio = System.nanoTime();
            List<Producto> productos = dao.consultar();
            long tiempo = (System.nanoTime() - inicio) / 1_000_000;

            long cantidadEncontrada = productos.stream()
                    .filter(p -> p.getNombre() != null && p.getNombre().startsWith(prefijo))
                    .count();

            assertEquals(1000, cantidadEncontrada,
                    "La cantidad listada no coincide con los 1.000 productos esperados");

            System.out.println("PRUEBA LISTAR: productos encontrados = " + cantidadEncontrada);
            System.out.println("PRUEBA LISTAR: tiempo = " + tiempo + " ms");
        } finally {
            VolumenTestUtil.limpiar(prefijo);
        }
    }
}
