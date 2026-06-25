<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Inicio</title>
</head>

<body>

    <h1>
        Bienvenid@ de vuelta a la aplicación de Login y Registro
    </h1>

    <p>
        Sesión iniciada como:
        <strong>${sessionScope.nombreUsuario}</strong>
    </p>

    <form action="/procesa/logout" method="POST">

        <button type="submit">
            Cerrar sesión
        </button>

    </form>

</body>
</html>