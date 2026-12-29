package com.example.payment_service.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.payment_service.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{

    List<Payment> findByIsPaidTrue(boolean isPaid);
    List<Payment> findByIsPaidFalse(boolean isPaid);
    Optional<Payment> findByReserve_IdReserve(Long idReserve);
}
