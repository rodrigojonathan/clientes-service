package com.banco.clientes_service.cliente.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    public Admin(String username, String password, String email, Rol rol) {
        super();
    }


    public Admin(String username, String password, String email) {
        super();
    }

    @Override
    public boolean login(String username, String password) {
        return this.getUsername().equals(username) && this.getPassword().equals(password);

    }
}
