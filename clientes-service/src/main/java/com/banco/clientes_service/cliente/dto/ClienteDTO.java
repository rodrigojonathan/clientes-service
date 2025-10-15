package com.banco.clientes_service.cliente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.io.Serializable;


public class ClienteDTO implements Serializable {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe ser válido")
    private String email;
    private String direccion;

//    @Size(max = 20, message = "El teléfono no puede tener más de 20 caracteres")
//    private String telefono;

    public ClienteDTO(@NotBlank(message = "Username is mandatory") @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters") String username, @NotBlank(message = "Email is mandatory") @Email(message = "Email should be valid") String email) {
    }

    public ClienteDTO( String nombre, String email, String direccion) {
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
//        this.telefono = telefono;
    }

//    public @Size(max = 20, message = "El teléfono no puede tener más de 20 caracteres") String getTelefono() {
//        return telefono;
//    }

//    public void setTelefono(@Size(max = 20, message = "El teléfono no puede tener más de 20 caracteres") String telefono) {
//        this.telefono = telefono;
//    }

    public @NotBlank(message = "El email es obligatorio") @Email(message = "El email debe ser válido") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "El email es obligatorio") @Email(message = "El email debe ser válido") String email) {
        this.email = email;
    }

    public @NotBlank(message = "El nombre es obligatorio") @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres") String getNombre() {
        return nombre;
    }

    public void setNombre(@NotBlank(message = "El nombre es obligatorio") @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres") String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // Opcional: Generar un serialVersionUID
    private static final long serialVersionUID = 1L;
}
