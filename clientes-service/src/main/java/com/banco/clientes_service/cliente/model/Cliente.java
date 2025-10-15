package com.banco.clientes_service.cliente.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Size;

@Entity
@DiscriminatorValue("CLIENT")

public class Cliente extends User {


    @Size(max = 255, message = "Adress cannot exceeed 255 characters")
    private String address;
    public Cliente(){
        super();
    }

    public Cliente(String username, String password, String email, String address){
        super();
        this.address = address;

    }

    public @Size(max = 255, message = "Adress cannot exceeed 255 characters") String getAddress() {
        return address;
    }

    public void setAddress(@Size(max = 255, message = "Adress cannot exceeed 255 characters") String address) {
        this.address = address;
    }

    @Override
    public boolean login(String username, String password) {
        return this.getUsername().equals(username) && this.getPassword().equals(password);

    }
}

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column
//    private Long id;
//
//    @Column(nullable = false)
//    private String nombre;
//
//    @Column(nullable = false, unique = true)
//    private String email;
//
//    @Column
//    private String telefono;
//
////    // Getters y Setters
////    public Long getId() { return id; }
////    public void setId(Long id) { this.id = id; }
////
////    public String getNombre() { return nombre; }
////    public void setNombre(String nombre) { this.nombre = nombre; }
////
////    public String getEmail() { return email; }
////    public void setEmail(String email) { this.email = email; }
////
////    public String getTelefono() { return telefono; }
////    public void setTelefono(String telefono) { this.telefono = telefono; }
//}
