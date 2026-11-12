package com.phamphu.saas.exception;

public class InvalidSignatureException extends RuntimeException{
    public InvalidSignatureException(String message) {
        super(message);
    }
}
