
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cannoli Cream | Inicio</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background-color: #fff8f5;
            color: #49352f;
        }

        header {
            background-color: #f5c6cb;
            padding: 22px;
            text-align: center;
        }

        header h1 {
            font-size: 32px;
            color: #713e4b;
        }

        nav {
            background-color: #713e4b;
            padding: 15px;
            text-align: center;
        }

        nav a {
            color: white;
            text-decoration: none;
            margin: 15px;
            font-weight: bold;
        }

        .principal {
            text-align: center;
            padding: 90px 20px;
        }

        .principal h2 {
            font-size: 38px;
            color: #a64d65;
            margin-bottom: 20px;
        }

        .principal p {
            font-size: 18px;
            margin-bottom: 30px;
        }

        .boton {
            display: inline-block;
            background-color: #a64d65;
            color: white;
            padding: 14px 28px;
            border-radius: 25px;
            text-decoration: none;
            font-weight: bold;
        }

        footer {
            background-color: #713e4b;
            color: white;
            text-align: center;
            padding: 20px;
        }
    </style>
</head>

<body>

    <header>
        <h1>Cannoli Cream</h1>
        <p>El dulce sabor que alegra tus momentos</p>
    </header>

    <nav>
        <a href="index.jsp">Inicio</a>
        <a href="#nosotros">Nosotros</a>
        <a href="#productos">Productos</a>
        <a href="#contacto">Contacto</a>
    </nav>

    <section class="principal">
        <h2>¡Bienvenidos a Cannoli Cream!</h2>

        <p>
            Descubre nuestras deliciosas gelatinas,
            elaboradas para endulzar tus momentos especiales.
        </p>

        <a href="${pageContext.request.contextPath}/ProductoServlet" class="boton">
    Conoce nuestros productos
</a>
    </section>

    <section id="nosotros" class="principal">
        <h2>Sobre nosotros</h2>
        <p>
            Somos Cannoli Cream, un emprendimiento dedicado
            a ofrecer deliciosas gelatinas con calidad y sabor.
        </p>
    </section>

    <section id="productos" class="principal">
        <h2>Nuestros productos</h2>
        <p>Próximamente podrás consultar nuestro catálogo de gelatinas.</p>
    </section>

    <footer id="contacto">
        <p>Cannoli Cream - Todos los derechos reservados</p>
    </footer>

</body>
</html>

