package com.example.staff_service.service.login;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.staff_service.dto.login.StaffCreateDTO;
import com.example.staff_service.dto.login.StaffResponseDTO;
import com.example.staff_service.dto.login.StaffUpdateDTO;
import com.example.staff_service.entity.login.Staff;

import com.example.staff_service.repository.login.StaffRepository;

@Service
public class StaffService {

    private final StaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;

    public StaffService(StaffRepository staffRepository, PasswordEncoder passwordEncoder) {
        this.staffRepository = staffRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<StaffResponseDTO> listar() {
        return staffRepository.findAll().stream()
                .map(StaffResponseDTO::new)
                .toList();
    }

    public StaffResponseDTO obtenerPorId(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff no encontrado"));
        return new StaffResponseDTO(staff);
    }

    public StaffResponseDTO crear(StaffCreateDTO dto) {

        if (staffRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("Ya existe un staff con ese username");
        }

        Staff staff = Staff.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .firstname(dto.getFirstname())
                .lastname(dto.getLastname())
                .role(dto.getRole())
                .build();

        return new StaffResponseDTO(staffRepository.save(staff));
    }

    public StaffResponseDTO actualizar(Long id, StaffUpdateDTO dto) {

        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff no encontrado"));

        staff.setfirstname(dto.getFirstname());
        staff.setlastname(dto.getLastname());
        staff.setRole(dto.getRole());

        return new StaffResponseDTO(staffRepository.save(staff));
    }

    public void darDeBaja(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff no encontrado"));
        staff.setActivo(false);
        staffRepository.save(staff);
    }
}