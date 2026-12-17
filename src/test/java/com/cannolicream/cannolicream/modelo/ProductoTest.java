
package com.cannolicream.cannolicream.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    public void probarConstructorYGetters() {

        Producto producto = new Producto(
            1,
            "Gelatina de fresa",
            5000,
            "Gelatina natural"
        );

        assertEquals(1, producto.getId());
        assertEquals("Gelatina de fresa", producto.getNombre());
        assertEquals(5000.0, producto.getPrecio());
        assertEquals("Gelatina natural", producto.getDescripcion());
    }

    @Test
    public void probarSetters() {

        Producto producto = new Producto();

        producto.setId(2);
        producto.setNombre("Gelatina de mora");
        producto.setPrecio(6000);
        producto.setDescripcion("Sabor mora");

        assertEquals(2, producto.getId());
        assertEquals("Gelatina de mora", producto.getNombre());
        assertEquals(6000.0, producto.getPrecio());
        assertEquals("Sabor mora", producto.getDescripcion());
    }
}
