package org.example;

public class CartNotFountException extends RuntimeException {
    public CartNotFountException(String message) {
        super(message);
    }
}
