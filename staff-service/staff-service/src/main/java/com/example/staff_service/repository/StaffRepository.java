package com.example.staff_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.parkinglot.entity.User;
import java.util.List;
import java.util.Optional;

public interface StaffRepository extends JpaRepository<User, Long> {

Optional<User> findByVehiclePlate(String vehiclePlate);
List<User> findByActivoTrue();
List<User> findByActivoFalse();
}