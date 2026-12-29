package com.example.customer_service.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
@Table(name = "CustomersMicroservice")

public class Customer {
    
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Customer")
    private Long idCustomer;
    private String name;
    private String lastname;
    private Long phone;
    @Column(name = "vehicle_plate")
    private String vehiclePlate;

    private boolean activo = true;

    private LocalDate fechaAltaCliente;
    private LocalDate fechaBajaCliente;

    public Customer(){}

    public Customer(Long idCustomer, String name, String lastname,Long phone, String vehiclePlate, LocalDate fechaAltaCliente, LocalDate fechaBajaCliente  ){
        this.idCustomer = idCustomer;
        this.name = name;
        this.lastname = lastname;
        this.phone =  phone;
        this.vehiclePlate =  vehiclePlate;
        this.fechaAltaCliente = fechaAltaCliente;
        this.fechaBajaCliente = fechaBajaCliente;
    }


    public Long getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(Long idCustomer) {
        this.idCustomer = idCustomer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public void setVehiclePlate(String vehiclePlate) {
        this.vehiclePlate = vehiclePlate;
    }
        public LocalDate getFechaAltaCliente() {
        return fechaAltaCliente;
    }

     public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public void setFechaAltaCliente(LocalDate fechaAltaCliente) {
        this.fechaAltaCliente = fechaAltaCliente;
    }

    public LocalDate getFechaBajaCliente() {
        return fechaBajaCliente;
    }

    public void setFechaBajaCliente(LocalDate fechaBajaCliente) {
        this.fechaBajaCliente = fechaBajaCliente;
    }

}
