package com.example.staff_service.dto.login;

import com.example.staff_service.entity.enums.Role;
import com.example.staff_service.entity.login.Staff;

public class StaffResponseDTO {
    private Long id;
    private String username;
    private String firstname;
    private String lastname;
    private Role role;
    private boolean activo;

    public StaffResponseDTO(Staff staff) {
        this.id = staff.getId();
        this.username = staff.getUsername();
        this.firstname = staff.getfirstname();
        this.lastname = staff.getlastname();
        this.role = staff.getRole();
        this.activo = staff.isActivo();
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public Role getRole() {
        return role;
    }

    public boolean isActivo() {
        return activo;
    }
}