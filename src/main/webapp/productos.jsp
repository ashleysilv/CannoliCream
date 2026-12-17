
<%@page import="java.util.List"%>
<%@page import="com.cannolicream.cannolicream.modelo.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    Producto productoEditar = (Producto) request.getAttribute("productoEditar");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Catálogo - Cannoli Cream</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background-color: #fff0f5;
            margin: 0;
            padding: 30px 20px;
            text-align: center;
        }

        h1, h2 {
            color: #d63384;
        }

        .formulario {
            background: white;
            border: 1px solid #f3b6d2;
            border-radius: 12px;
            padding: 20px;
            width: 300px;
            max-width: 100%;
            margin: 25px auto;
        }

        input, textarea {
            width: 90%;
            padding: 10px;
            margin: 8px;
            border: 1px solid #f3b6d2;
            border-radius: 6px;
        }

        textarea {
            resize: vertical;
            min-height: 80px;
        }

        button {
            background: #d63384;
            color: white;
            border: none;
            padding: 10px 25px;
            border-radius: 6px;
            cursor: pointer;
        }

        button:hover {
            background: #ad2866;
        }

        /* CONTENEDOR DE PRODUCTOS */
        .contenedor {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            align-items: stretch;
            gap: 25px;
            width: 100%;
            max-width: 1000px;
            margin: 30px auto;
            padding: 10px;
        }

        /* TARJETAS INDIVIDUALES */
        .producto {
            background: white;
            border: 1px solid #f3b6d2;
            border-radius: 12px;
            padding: 20px;
            flex: 0 1 300px;
            max-width: 300px;
            min-width: 0;
            overflow-wrap: anywhere;
        }

        .producto h2 {
            color: #d63384;
        }

        .precio {
            font-weight: bold;
            color: #8a2b5c;
        }

        .acciones {
            display: flex;
            justify-content: center;
            gap: 15px;
            flex-wrap: wrap;
        }

        .acciones a {
            display: inline-block;
            margin: 10px 0;
            color: #d63384;
            font-weight: bold;
            text-decoration: none;
        }

        .acciones a:hover {
            text-decoration: underline;
        }

        .inicio {
            display: inline-block;
            margin-top: 25px;
            color: #d63384;
        }

        /* DISEÑO PARA CELULARES */
        @media (max-width: 650px) {
            .contenedor {
                flex-direction: column;
                align-items: center;
            }

            .producto {
                width: 100%;
                max-width: 350px;
                flex-basis: auto;
            }
        }
    </style>
</head>

<body>

    <h1>Catálogo de Cannoli Cream</h1>
    <p>Conoce nuestros deliciosos productos.</p>

    <% if (productoEditar != null) { %>

    <div class="formulario">
        <h2>Editar producto</h2>

        <form action="ProductoServlet" method="post">

            <input type="hidden" name="accion" value="actualizar">

            <input type="hidden" name="id"
                   value="<%= productoEditar.getId() %>">

            <input type="text" name="nombre"
                   value="<%= productoEditar.getNombre() %>" required>

            <input type="number" name="precio"
                   value="<%= productoEditar.getPrecio() %>"
                   min="1" step="0.01" required>

            <textarea name="descripcion" required><%= productoEditar.getDescripcion() %></textarea>

            <button type="submit">Guardar cambios</button>

        </form>
    </div>

    <% } %>

    <div class="formulario">
        <h2>Registrar producto</h2>

        <form action="ProductoServlet" method="post">

            <input type="text" name="nombre"
                   placeholder="Nombre del producto" required>

            <input type="number" name="precio"
                   placeholder="Precio" min="1" step="0.01" required>

            <textarea name="descripcion"
                      placeholder="Descripción del producto"
                      required></textarea>

            <button type="submit">Registrar producto</button>

        </form>
    </div>

    <h2>Nuestros productos</h2>

    <div class="contenedor">

        <% if (productos != null && !productos.isEmpty()) {
            for (Producto producto : productos) { %>

            <div class="producto">

                <h2><%= producto.getNombre() %></h2>

                <p><%= producto.getDescripcion() %></p>

                <p class="precio">$<%= producto.getPrecio() %></p>

                <div class="acciones">

                    <a href="ProductoServlet?accion=editar&id=<%= producto.getId() %>">
                        Editar
                    </a>

                    <a href="ProductoServlet?accion=eliminar&id=<%= producto.getId() %>"
                       onclick="return confirm('¿Estás seguro de eliminar este producto?');">
                        Eliminar
                    </a>

                </div>

            </div>

        <%  }
           } else { %>

            <p>No hay productos registrados todavía.</p>

        <% } %>

    </div>

    <a class="inicio" href="index.jsp">Volver al inicio</a>

</body>
</html>
