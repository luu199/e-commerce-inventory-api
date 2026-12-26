package com.inventory.api.domain.exception;

public class InvalidCredentialsException extends RuntimeException{
    public InvalidCredentialsException(){
        super("Invalid email or passsword");
    }
}
