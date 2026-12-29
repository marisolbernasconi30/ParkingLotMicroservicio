package parking_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import parking_service.entity.Parking;

public interface ParkingRepository extends JpaRepository<Parking, Long> {

}