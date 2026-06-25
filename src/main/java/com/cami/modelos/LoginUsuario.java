package com.cami.modelos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginUsuario {

    @NotBlank(message = "Por favor, proporciona tu nombre de usuario.")
    @Size(
        min = 3,
        max = 15,
        message = "El nombre de usuario debe tener entre 3 y 15 caracteres."
    )
    private String nombreUsuarioLogin;

    @NotBlank(message = "Por favor, proporciona tu contraseña.")
    private String contrasenaLogin;

    public LoginUsuario() {
    }

    public String getNombreUsuarioLogin() {
        return nombreUsuarioLogin;
    }

    public void setNombreUsuarioLogin(String nombreUsuarioLogin) {
        this.nombreUsuarioLogin = nombreUsuarioLogin;
    }

    public String getContrasenaLogin() {
        return contrasenaLogin;
    }

    public void setContrasenaLogin(String contrasenaLogin) {
        this.contrasenaLogin = contrasenaLogin;
    }
}
