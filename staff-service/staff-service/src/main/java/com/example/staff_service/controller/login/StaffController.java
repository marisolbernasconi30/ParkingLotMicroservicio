package com.example.staff_service.controller.login;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.example.staff_service.dto.login.StaffCreateDTO;
import com.example.staff_service.dto.login.StaffResponseDTO;
import com.example.staff_service.dto.login.StaffUpdateDTO;
import com.example.staff_service.service.login.StaffService;

@RestController
@RequestMapping("/staff")
public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<StaffResponseDTO> listar() {
        return staffService.listar();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public StaffResponseDTO obtenerPorId(@PathVariable Long id) {
        return staffService.obtenerPorId(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public StaffResponseDTO crear(@RequestBody StaffCreateDTO dto) {
        return staffService.crear(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public StaffResponseDTO actualizar(@PathVariable Long id, @RequestBody StaffUpdateDTO dto) {
        return staffService.actualizar(id, dto);
    }

    @PutMapping("/{id}/baja")
    @PreAuthorize("hasAuthority('ADMIN')")
    public void darDeBaja(@PathVariable Long id) {
        staffService.darDeBaja(id);
    }
}