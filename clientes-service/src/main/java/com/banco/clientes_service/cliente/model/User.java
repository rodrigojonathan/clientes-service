package com.banco.clientes_service.cliente.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public  abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @NotBlank(message = "Username is mandatory")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters" )
    @Column (nullable = false)
    private String username;
    @NotBlank(message = "Password is mandatory")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters" )
    @Column(unique = false)
    private String password;
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    @Column (unique = true, nullable = false)
    private String email;
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
    private Rol rol;

    protected User() {
        this.createdAt = LocalDateTime.now();
    }


    public User(String username, String password, String email, LocalDateTime createdAt, Rol rol) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.createdAt = createdAt;
        this.rol = rol;
    }

    public @NotBlank(message = "Username is mandatory") @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters") String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank(message = "Username is mandatory") @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters") String username) {
        this.username = username;
    }

    public @NotBlank(message = "Username is mandatory") @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "Username is mandatory") @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters") String password) {
        this.password = password;
    }

    public @NotBlank(message = "Email is mandatory") @Email(message = "Email should be valid") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email is mandatory") @Email(message = "Email should be valid") String email) {
        this.email = email;
    }

    public abstract boolean login(String username, String password);
}



