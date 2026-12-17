
package com.cannolicream.cannolicream.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    @Test
    public void probarConstructorYGetters() {

        Usuario usuario = new Usuario(
            1,
            "Ashley",
            "ashley@gmail.com",
            "prueba123"
        );

        assertEquals(1, usuario.getId());
        assertEquals("Ashley", usuario.getNombre());
        assertEquals("ashley@gmail.com", usuario.getCorreo());
        assertEquals("prueba123", usuario.getContrasena());
    }

    @Test
    public void probarSetters() {

        Usuario usuario = new Usuario();

        usuario.setId(2);
        usuario.setNombre("Maria");
        usuario.setCorreo("maria@gmail.com");
        usuario.setContrasena("clave456");

        assertEquals(2, usuario.getId());
        assertEquals("Maria", usuario.getNombre());
        assertEquals("maria@gmail.com", usuario.getCorreo());
        assertEquals("clave456", usuario.getContrasena());
    }
}
