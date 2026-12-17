package com.cannolicream.cannolicream.controlador;

import com.cannolicream.cannolicream.modelo.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UsuarioServlet extends HttpServlet {

    private final UsuarioDAO dao = new UsuarioDAO();

    // Procesar registro e inicio de sesión
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        String accion = request.getParameter("accion");

        // Registrar usuario
        if ("registrar".equals(accion)) {

            String nombre = request.getParameter("nombre");
            String correo = request.getParameter("correo");
            String contrasena = request.getParameter("contrasena");

            if (nombre == null || correo == null || contrasena == null
                    || nombre.trim().isEmpty()
                    || correo.trim().isEmpty()
                    || contrasena.isEmpty()) {

                response.setStatus(400);
                response.getWriter().write(
                        "{\"mensaje\":\"Todos los campos son obligatorios\"}");
                return;
            }

            Usuario usuario = new Usuario(0, nombre, correo, contrasena);

            if (dao.registrar(usuario)) {
                response.setStatus(201);
                response.getWriter().write(
                        "{\"mensaje\":\"Usuario registrado correctamente\"}");
            } else {
                response.setStatus(400);
                response.getWriter().write(
                        "{\"mensaje\":\"No se pudo registrar el usuario\"}");
            }

        // Iniciar sesión
        } else if ("login".equals(accion)) {

            String correo = request.getParameter("correo");
            String contrasena = request.getParameter("contrasena");

            if (correo == null || contrasena == null
                    || correo.trim().isEmpty() || contrasena.isEmpty()) {

                response.setStatus(400);
                response.getWriter().write(
                        "{\"mensaje\":\"Ingrese correo y contraseña\"}");
                return;
            }

            if (dao.iniciarSesion(correo, contrasena)) {
                response.setStatus(200);
                response.getWriter().write(
                        "{\"mensaje\":\"Autenticación satisfactoria\"}");
            } else {
                response.setStatus(401);
                response.getWriter().write(
                        "{\"mensaje\":\"Error en la autenticación\"}");
            }

        } else {

            response.setStatus(400);
            response.getWriter().write(
                    "{\"mensaje\":\"Acción no válida\"}");
        }
    }
}