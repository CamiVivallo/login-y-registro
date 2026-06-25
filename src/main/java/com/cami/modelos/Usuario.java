package com.cami.modelos;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Por favor, proporciona un nombre de usuario.")
    @Size(
        min = 3,
        max = 15,
        message = "El nombre de usuario debe tener entre 3 y 15 caracteres."
    )
    @Column(unique = true)
    private String nombreUsuario;

    @NotBlank(message = "Por favor, proporciona una contraseña.")
    @Size(
        min = 8,
        message = "La contraseña debe tener al menos 8 caracteres."
    )
    @Pattern(
        regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$",
        message = "La contraseña debe incluir una mayúscula, una minúscula y un número."
    )
    private String contrasena;

    @Transient
    @NotBlank(message = "Por favor, confirma tu contraseña.")
    private String confirmacionContrasena;

    @NotBlank(message = "Por favor, proporciona un correo.")
    @Email(message = "Por favor, proporciona un correo válido.")
    private String correo;

    @NotBlank(message = "Por favor, proporciona tu nombre.")
    @Size(
        min = 3,
        message = "El nombre debe tener al menos 3 caracteres."
    )
    @Pattern(
        regexp = "^[^0-9]*$",
        message = "El nombre no puede incluir números."
    )
    private String nombre;

    @NotBlank(message = "Por favor, proporciona tu apellido.")
    @Size(
        min = 3,
        message = "El apellido debe tener al menos 3 caracteres."
    )
    @Pattern(
        regexp = "^[^0-9]*$",
        message = "El apellido no puede incluir números."
    )
    private String apellido;

    @NotNull(message = "Por favor, proporciona tu fecha de nacimiento.")
    @Past(message = "La fecha de nacimiento debe ser una fecha pasada.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    private Date fechaDeNacimiento;

    @Column(updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;

    public Usuario() {
    }

    @PrePersist
    protected void alCrear() {
        this.fechaCreacion = new Date();
        this.fechaActualizacion = this.fechaCreacion;
    }

    @PreUpdate
    protected void alActualizar() {
        this.fechaActualizacion = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getConfirmacionContrasena() {
        return confirmacionContrasena;
    }

    public void setConfirmacionContrasena(String confirmacionContrasena) {
        this.confirmacionContrasena = confirmacionContrasena;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Date getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public void setFechaDeNacimiento(Date fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
