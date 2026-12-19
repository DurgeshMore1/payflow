package com.payflow.payflow.model;

public enum PaymentStatus {

    CREATED,
    PROCESSING,
    PENDING,
    SUCCEEDED,
    FAILED,
    REFUNDED;

    public boolean canMoveTO(PaymentStatus next){

        if(next == null){
            return  false;
        }

        return  switch (this){
            case CREATED -> next == PROCESSING;
            case PROCESSING -> next == PENDING || next == SUCCEEDED || next == FAILED;
            case PENDING -> next == SUCCEEDED || next == FAILED;
            case SUCCEEDED -> next == REFUNDED;
            case FAILED,REFUNDED -> false;
        };

    }
}
