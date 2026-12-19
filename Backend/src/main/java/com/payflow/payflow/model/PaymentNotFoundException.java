package com.payflow.payflow.model;

public class PaymentNotFoundException extends  RuntimeException{

    public PaymentNotFoundException(Long id) {
        super("NO payment found with id "+ id);
    }
}
