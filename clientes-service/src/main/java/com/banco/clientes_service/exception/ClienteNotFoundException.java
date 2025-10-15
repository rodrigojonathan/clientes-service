package com.banco.clientes_service.exception;

public class ClienteNotFoundException extends RuntimeException{
    public ClienteNotFoundException (long id ){
        super("Cliente con ID "+ id + " no encotrado");
    }
}
