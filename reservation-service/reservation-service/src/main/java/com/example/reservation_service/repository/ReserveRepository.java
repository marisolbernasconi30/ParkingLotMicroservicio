package com.example.reservation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.reservation_service.entity.Reserve;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;

public interface ReserveRepository extends JpaRepository<Reserve, Long> {

        @Query("""
                        SELECT COUNT(r) > 0
                        FROM Reserve r
                        WHERE r.parking.idParking = :idParking
                        AND r.isActive = true
                        AND r.checkIn < :checkOut
                        AND r.checkOut > :checkIn
                        """)
        boolean existsOverlappingReservation(
                        @Param("idParking") Long idParking,
                        @Param("checkIn") LocalDateTime checkIn,
                        @Param("checkOut") LocalDateTime checkOut);

        // aunque sean en parkings distintos.
        @Query("""
                        SELECT COUNT(r) > 0
                        FROM Reserve r
                        WHERE r.idCustomer = :idCustomer
                        AND r.isActive = true
                        AND r.checkIn < :checkOut
                        AND r.checkOut > :checkIn
                        """)
        boolean existsOverlappingReservationForCustomer(
                        @Param("idCustomer") Long idCustomer,
                        @Param("checkIn") LocalDateTime checkIn,
                        @Param("checkOut") LocalDateTime checkOut);

        Optional<Reserve> findByParking_IdParking(Long idParking);

        List<Reserve> findByIsActiveTrue();

        List<Reserve> findByIsActiveFalse();

        @Query("SELECT r FROM Reserve r WHERE r.isActive = true AND r.checkIn <= :ahora AND r.checkOut >= :ahora ORDER BY r.checkOut ASC")
        List<Reserve> findOcupadosAhora(@Param("ahora") LocalDateTime ahora);

        List<Reserve> findByIdCustomer(Long idCustomer);
}
