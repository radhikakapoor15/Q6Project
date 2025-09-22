package com.example.Q6.exception;

public class RequiredFieldException extends RuntimeException{
    public RequiredFieldException(String m){
        super(m);
    }
}
