package com.practica.gestionproyectos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterDTO {
    @NotBlank(message = "Es necesario ingresar el nombre de usuario")
    private String username;
    @NotBlank(message = "Es necesario ingresar email")
    @Email
    private String email;
    @NotBlank(message = "Es necesario ingresar la contraseña")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
