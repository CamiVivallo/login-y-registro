package com.cami.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.cami.modelos.LoginUsuario;
import com.cami.modelos.Usuario;
import com.cami.servicios.ServicioUsuarios;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ControladorUsuarios {

    private final ServicioUsuarios servicioUsuarios;

    @Autowired
    public ControladorUsuarios(
            ServicioUsuarios servicioUsuarios) {

        this.servicioUsuarios = servicioUsuarios;
    }

    // Mostrar los formularios de registro y login
    @GetMapping("/")
    public String mostrarFormularios(
            @ModelAttribute("usuario") Usuario usuario,
            @ModelAttribute("loginUsuario") LoginUsuario loginUsuario) {

        return "index";
    }

    // Procesar el registro
    @PostMapping("/procesa/registro")
    public String procesarRegistro(
            @Valid
            @ModelAttribute("usuario") Usuario usuario,
            BindingResult validacionesRegistro,
            @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
            HttpSession sesion) {

        validacionesRegistro =
                this.servicioUsuarios.validarRegistro(
                        validacionesRegistro,
                        usuario
                );

        if (validacionesRegistro.hasErrors()) {
            return "index";
        }

        Usuario usuarioRegistrado =
                this.servicioUsuarios.registrarUsuario(usuario);

        sesion.setAttribute(
                "idUsuario",
                usuarioRegistrado.getId()
        );

        sesion.setAttribute(
                "nombreUsuario",
                usuarioRegistrado.getNombreUsuario()
        );

        return "redirect:/inicio";
    }

    // Procesar el login
    @PostMapping("/procesa/login")
    public String procesarLogin(
            @Valid
            @ModelAttribute("loginUsuario")
            LoginUsuario loginUsuario,
            BindingResult validacionesLogin,
            @ModelAttribute("usuario") Usuario usuario,
            HttpSession sesion) {

        if (!validacionesLogin.hasErrors()) {

            validacionesLogin =
                    this.servicioUsuarios.validarLogin(
                            validacionesLogin,
                            loginUsuario
                    );
        }

        if (validacionesLogin.hasErrors()) {
            return "index";
        }

        Usuario usuarioExistente =
                this.servicioUsuarios
                        .obtenerUsuarioPorNombreUsuario(
                                loginUsuario
                                        .getNombreUsuarioLogin()
                        );

        sesion.setAttribute(
                "idUsuario",
                usuarioExistente.getId()
        );

        sesion.setAttribute(
                "nombreUsuario",
                usuarioExistente.getNombreUsuario()
        );

        return "redirect:/inicio";
    }

    // Mostrar la página de inicio solamente si existe una sesión
    @GetMapping("/inicio")
    public String mostrarInicio(HttpSession sesion) {

        if (sesion.getAttribute("idUsuario") == null) {
            return "redirect:/";
        }

        return "inicio";
    }

    // Cerrar la sesión
    @PostMapping("/procesa/logout")
    public String cerrarSesion(HttpSession sesion) {

        sesion.invalidate();

        return "redirect:/";
    }
}

