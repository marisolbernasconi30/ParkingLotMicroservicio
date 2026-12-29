package com.example.payment_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "payment")

public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_payment")
    private Long idPayment;
    private double cost;
    @Column(name = "is_paid")
    private boolean isPaid = false;

    @Column(name = "id_reserve", unique = true)
    private Long idReserve;

    public Payment() {
    }

    public Payment(Long idPayment, Long idReserve, double cost, boolean isPaid) {
        this.idPayment = idPayment;
        this.idReserve = idReserve;
        this.cost = cost;
        this.isPaid = isPaid;
    }

    public Long getIdPayment() {
        return idPayment;
    }

    public void setIdPayment(Long idPayment) {
        this.idPayment = idPayment;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public Long getIdReserve() {
        return idReserve;
    }

    public void setIdReserve(Long idReserve) {
        this.idReserve = idReserve;
    }

}
