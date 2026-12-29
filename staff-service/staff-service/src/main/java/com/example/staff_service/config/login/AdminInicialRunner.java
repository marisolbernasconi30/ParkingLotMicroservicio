package com.example.staff_service.config.login;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.staff_service.entity.enums.Role;
import com.example.staff_service.entity.login.Staff;
import com.example.staff_service.repository.login.StaffRepository;

@Component
public class AdminInicialRunner implements CommandLineRunner {

    private final StaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInicialRunner(StaffRepository staffRepository, PasswordEncoder passwordEncoder) {
        this.staffRepository = staffRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        boolean existeAdmin = staffRepository.findAll().stream()
                .anyMatch(s -> s.getRole() == Role.ADMIN);

        if (!existeAdmin) {
           Staff admin = Staff.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("cambiar123"))
                    .firstname("Administrador")
                    .lastname("Sistema")
                    .role(Role.ADMIN)
                    .build();
            staffRepository.save(admin);
            System.out.println("Usuario ADMIN inicial creado: admin / cambiar123");
        }
    }
}
