<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="form"
    uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Login y Registro</title>

    <style>
        .contenedor {
            display: flex;
            gap: 60px;
            align-items: flex-start;
        }

        .formulario {
            width: 520px;
        }

        .campo {
            margin-bottom: 15px;
        }

        label {
            display: inline-block;
            width: 180px;
        }

        input {
            padding: 5px;
        }

        .error {
            color: red;
            margin-left: 10px;
        }
    </style>
</head>

<body>

    <h1>Login y Registro</h1>

    <div class="contenedor">

        <!-- FORMULARIO DE REGISTRO -->
        <section class="formulario">

            <h2>Registro</h2>

            <form:form
                action="/procesa/registro"
                method="POST"
                modelAttribute="usuario">

                <div class="campo">
                    <form:label path="nombreUsuario">
                        Nombre de usuario:
                    </form:label>

                    <form:input
                        path="nombreUsuario"
                        type="text"
                    />

                    <span class="error">
                        <form:errors path="nombreUsuario" />
                    </span>
                </div>

                <div class="campo">
                    <form:label path="contrasena">
                        Contraseña:
                    </form:label>

                    <form:input
                        path="contrasena"
                        type="password"
                    />

                    <span class="error">
                        <form:errors path="contrasena" />
                    </span>
                </div>

                <div class="campo">
                    <form:label path="confirmacionContrasena">
                        Confirmar contraseña:
                    </form:label>

                    <form:input
                        path="confirmacionContrasena"
                        type="password"
                    />

                    <span class="error">
                        <form:errors path="confirmacionContrasena" />
                    </span>
                </div>

                <div class="campo">
                    <form:label path="correo">
                        Correo:
                    </form:label>

                    <form:input
                        path="correo"
                        type="email"
                    />

                    <span class="error">
                        <form:errors path="correo" />
                    </span>
                </div>

                <div class="campo">
                    <form:label path="nombre">
                        Nombre:
                    </form:label>

                    <form:input
                        path="nombre"
                        type="text"
                    />

                    <span class="error">
                        <form:errors path="nombre" />
                    </span>
                </div>

                <div class="campo">
                    <form:label path="apellido">
                        Apellido:
                    </form:label>

                    <form:input
                        path="apellido"
                        type="text"
                    />

                    <span class="error">
                        <form:errors path="apellido" />
                    </span>
                </div>

                <div class="campo">
                    <form:label path="fechaDeNacimiento">
                        Fecha de nacimiento:
                    </form:label>

                    <form:input
                        path="fechaDeNacimiento"
                        type="date"
                    />

                    <span class="error">
                        <form:errors path="fechaDeNacimiento" />
                    </span>
                </div>

                <button type="submit">
                    Registrarme
                </button>

            </form:form>

        </section>

        <!-- FORMULARIO DE LOGIN -->
        <section class="formulario">

            <h2>Iniciar sesión</h2>

            <form:form
                action="/procesa/login"
                method="POST"
                modelAttribute="loginUsuario">

                <div class="campo">
                    <form:label path="nombreUsuarioLogin">
                        Nombre de usuario:
                    </form:label>

                    <form:input
                        path="nombreUsuarioLogin"
                        type="text"
                    />

                    <span class="error">
                        <form:errors path="nombreUsuarioLogin" />
                    </span>
                </div>

                <div class="campo">
                    <form:label path="contrasenaLogin">
                        Contraseña:
                    </form:label>

                    <form:input
                        path="contrasenaLogin"
                        type="password"
                    />

                    <span class="error">
                        <form:errors path="contrasenaLogin" />
                    </span>
                </div>

                <button type="submit">
                    Iniciar sesión
                </button>

            </form:form>

        </section>

    </div>

</body>
</html>