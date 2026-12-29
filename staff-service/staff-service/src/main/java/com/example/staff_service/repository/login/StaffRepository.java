package com.example.staff_service.repository.login;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.staff_service.entity.login.Staff;


public interface StaffRepository extends JpaRepository<Staff, Long>  {
     public Optional<Staff> findByUsername (String username);

    Optional<Staff> findByEmail(String email); 
}
