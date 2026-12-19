package com.payflow.payflow.model;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name="Payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="amount_in_paise",nullable = false)
    private long amountInPaise;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentStatus status;

    @Column(name = "updated_at", nullable = false )
    private Instant updatedAt;


    protected Payment(){}


    public Payment(long amountInPaise, String currency){
        this.amountInPaise =amountInPaise;
        this.currency =currency;
        this.status =PaymentStatus.CREATED;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public long getAmountInPaise() {
        return amountInPaise;
    }

    public void setAmountInPaise(long amountInPaise) {
        this.amountInPaise = amountInPaise;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void  moveTo(PaymentStatus next){

        if(!status.canMoveTO(next)){
            throw new InvalidStatusChangeException(status,next);
        }

        this.status =next;
        this.updatedAt = Instant.now();
    }
}
