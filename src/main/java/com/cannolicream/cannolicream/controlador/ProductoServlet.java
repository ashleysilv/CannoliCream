
package com.cannolicream.cannolicream.controlador;

import com.cannolicream.cannolicream.modelo.Producto;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProductoDAO dao = new ProductoDAO();

        String accion = request.getParameter("accion");

        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("ProductoServlet");
            return;
        }

        if ("editar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));

            List<Producto> productos = dao.consultar();
            Producto seleccionado = null;

            for (Producto p : productos) {
                if (p.getId() == id) {
                    seleccionado = p;
                    break;
                }
            }

            request.setAttribute("productoEditar", seleccionado);
        }

        List<Producto> productos = dao.consultar();

        request.setAttribute("productos", productos);

        request.getRequestDispatcher("productos.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");

        double precio = Double.parseDouble(request.getParameter("precio"));

        ProductoDAO dao = new ProductoDAO();

        if ("actualizar".equals(accion)) {

            int id = Integer.parseInt(request.getParameter("id"));

            Producto producto = new Producto(id, nombre, precio, descripcion);
            dao.actualizar(producto);

        } else {

            Producto producto = new Producto(0, nombre, precio, descripcion);
            dao.registrar(producto);
        }

        response.sendRedirect("ProductoServlet");
    }
}
