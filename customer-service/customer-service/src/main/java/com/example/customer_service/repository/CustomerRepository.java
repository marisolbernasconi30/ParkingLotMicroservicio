package com.example.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer_service.entity.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByVehiclePlate(String vehiclePlate);

    List<Customer> findByActivoTrue();

    List<Customer> findByActivoFalse();

    /*
     * En CustomerRepository tienen que estar findByVehiclePlate, findByActivoTrue y
     * findByActivoFalse
     */
}
