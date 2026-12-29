package com.example.staff_service.entity.login;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "password_reset_token")
public class PasswordResetToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String token;

    @OneToOne 
    @JoinColumn(name = "staff_id") 
    private Staff staff;

    private LocalDateTime fechaExpiracion;

    public PasswordResetToken() {
    }

    public PasswordResetToken(String token, Staff staff, LocalDateTime fechaExpiracion) {
        this.token = token;
        this.staff = staff;
        this.fechaExpiracion = fechaExpiracion;
    }

    public Long getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public Staff getStaff() {
        return staff;
    }

    public LocalDateTime getFechaExpiracion() {
        return fechaExpiracion;
    }
}