package ru.continent.inventoryservice.exception;


public class NotAvailableQuantityProductException extends RuntimeException {

    public NotAvailableQuantityProductException(String message) {
        super(message);
    }
}
