package com.example.reservation_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "parkingMicroservice")
public class Parking {

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_parking")
    private Long idParking; 

    public Parking(){}

    public Parking(Long idParking){
        this.idParking = idParking;
    }
    
    public Long getIdParking(){
        return idParking;
    }

    public void setIdParking(Long idParking){
        this.idParking = idParking;
    }

}
