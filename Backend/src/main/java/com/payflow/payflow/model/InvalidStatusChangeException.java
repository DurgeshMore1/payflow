package com.payflow.payflow.model;

public class InvalidStatusChangeException extends  RuntimeException{
    public InvalidStatusChangeException(PaymentStatus from, PaymentStatus to ) {
        super("A payment can not move from " + from + " to " + to);
    }
}
