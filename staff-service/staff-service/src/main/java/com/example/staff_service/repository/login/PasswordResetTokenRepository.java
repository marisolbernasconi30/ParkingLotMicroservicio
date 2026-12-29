package com.example.staff_service.repository.login;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.staff_service.entity.login.PasswordResetToken;
import com.example.staff_service.entity.login.Staff;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
    void deleteByStaff(Staff staff);
}
