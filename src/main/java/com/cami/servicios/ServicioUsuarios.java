package com.cami.servicios;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.cami.modelos.LoginUsuario;
import com.cami.modelos.Usuario;
import com.cami.repositorios.RepositorioUsuarios;

@Service
public class ServicioUsuarios {

    private final RepositorioUsuarios repositorioUsuarios;

    @Autowired
    public ServicioUsuarios(
            RepositorioUsuarios repositorioUsuarios) {

        this.repositorioUsuarios = repositorioUsuarios;
    }

    // Validaciones personalizadas del registro
    public BindingResult validarRegistro(
            BindingResult validaciones,
            Usuario usuario) {

        // Comprobar que ambas contraseñas sean iguales
        if (usuario.getContrasena() != null
                && !usuario.getContrasena().equals(
                        usuario.getConfirmacionContrasena())) {

            validaciones.rejectValue(
                    "confirmacionContrasena",
                    "contrasenasNoCoinciden",
                    "Las contraseñas deben ser iguales."
            );
        }

        // Comprobar que el nombre de usuario no esté registrado
        if (usuario.getNombreUsuario() != null
                && repositorioUsuarios.existsByNombreUsuario(
                        usuario.getNombreUsuario())) {

            validaciones.rejectValue(
                    "nombreUsuario",
                    "nombreUsuarioDuplicado",
                    "Este nombre de usuario ya está registrado."
            );
        }

        return validaciones;
    }

    // Guardar el usuario con su contraseña protegida mediante BCrypt
    public Usuario registrarUsuario(Usuario usuarioNuevo) {

        String contrasenaHasheada = BCrypt.hashpw(
                usuarioNuevo.getContrasena(),
                BCrypt.gensalt()
        );

        usuarioNuevo.setContrasena(contrasenaHasheada);

        return this.repositorioUsuarios.save(usuarioNuevo);
    }

    // Validar las credenciales del login
    public BindingResult validarLogin(
            BindingResult validaciones,
            LoginUsuario loginUsuario) {

        Usuario usuarioExistente =
                this.repositorioUsuarios.findByNombreUsuario(
                        loginUsuario.getNombreUsuarioLogin()
                );

        if (usuarioExistente == null) {

            validaciones.rejectValue(
                    "contrasenaLogin",
                    "credencialesIncorrectas",
                    "Nombre de usuario o contraseña incorrectos."
            );

            return validaciones;
        }

        boolean contrasenaCorrecta = BCrypt.checkpw(
                loginUsuario.getContrasenaLogin(),
                usuarioExistente.getContrasena()
        );

        if (!contrasenaCorrecta) {

            validaciones.rejectValue(
                    "contrasenaLogin",
                    "credencialesIncorrectas",
                    "Nombre de usuario o contraseña incorrectos."
            );
        }

        return validaciones;
    }

    // Obtener un usuario después de iniciar sesión
    public Usuario obtenerUsuarioPorNombreUsuario(
            String nombreUsuario) {

        return this.repositorioUsuarios
                .findByNombreUsuario(nombreUsuario);
    }
}


