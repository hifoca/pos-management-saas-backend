package com.phamphu.saas.exception;

import java.util.List;

public class InsufficientStockException extends RuntimeException{
    private final List<String> outOfStockItems;
    public InsufficientStockException(String message, List<String> outOfStockItems) {
        super(message);
        this.outOfStockItems = outOfStockItems;
    }
}
