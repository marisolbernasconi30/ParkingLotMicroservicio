package com.example.reservation_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "reserveMicroservice")

public class Reserve {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Column(name = "id_reserve")
    private Long idReserve;
    
    @JoinColumn(name = "id_customer") 
    private Long idCustomer;

    @ManyToOne
 
    @JoinColumn(name = "parking_id_parking")
    private Parking parking;

    @Column(name = "check_in")
    private LocalDateTime checkIn;
    @Column(name = "check_out")
    private LocalDateTime checkOut;
    @Column(name = "is_active")
    private boolean isActive = true;

    public Reserve(){}

    public Reserve(Long idReserve, Long idCustomer, Parking parking,LocalDateTime checkIn, LocalDateTime checkOut, boolean isActive  ){
        this.idReserve = idReserve;
        this.idCustomer = idCustomer;
        this.parking = parking;
        this.checkIn =  checkIn;
        this.checkOut =  checkOut;
        this.isActive = isActive;
    }
    
    public Long getIdReserve() {
        return idReserve;
    }

    public void setIdReserve(Long idReserve) {
        this.idReserve = idReserve;
    }

    public Long getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(Long idCustomer) {
        this.idCustomer = idCustomer;
    }

    public Parking getParking() {
        return parking;
    }

    public void setParking(Parking parking) {
        this.parking = parking;
    }
    
     public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDateTime checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDateTime checkOut) {
        this.checkOut = checkOut;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
       this.isActive = isActive;
    }
}
