package com.example.staff_service.service.login;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.staff_service.entity.login.PasswordResetToken;
import com.example.staff_service.entity.login.Staff;
import com.example.staff_service.exception.TokenExpiradoException;
import com.example.staff_service.exception.TokenInvalidoException;
import com.example.staff_service.repository.login.PasswordResetTokenRepository;
import com.example.staff_service.repository.login.StaffRepository;

@Service
public class PasswordResetService {

    private final StaffRepository staffRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final MailService mailService;

    public PasswordResetService(StaffRepository staffRepository,
            PasswordResetTokenRepository tokenRepository,
            PasswordEncoder passwordEncoder,
            MailService mailService) {
        this.staffRepository = staffRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailService = mailService;
    }

    @Transactional
    public void solicitarReset(String email) {

        Optional<Staff> userOpt = staffRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            return;
        }

        Staff staff = userOpt.get();

        tokenRepository.deleteByStaff(staff);
        tokenRepository.flush(); // ← esta es la línea nueva

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = new PasswordResetToken(
                token, staff, LocalDateTime.now().plusMinutes(30));

        tokenRepository.save(resetToken);

        mailService.enviarEmailReset(staff.getEmail(), token);
    }

    @Transactional
    public void resetearPassword(String token, String nuevaPassword) {

        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new TokenInvalidoException("El link no es válido o ya fue usado."));

        if (resetToken.getFechaExpiracion().isBefore(LocalDateTime.now())) {
            tokenRepository.delete(resetToken);
            throw new TokenExpiradoException("El link expiró. Solicitá uno nuevo.");
        }

        Staff staff = resetToken.getStaff();
        staff.setpassword(passwordEncoder.encode(nuevaPassword));
        staffRepository.save(staff);

        tokenRepository.delete(resetToken);
    }
}