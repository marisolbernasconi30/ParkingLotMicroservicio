package com.example.customer_service.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.customer_service.entity.Customer;
import com.example.customer_service.repository.CustomerRepository;

@RestController
@RequestMapping("/clientes")
public class CustomerController {

    private final CustomerRepository CustomerRepository;

    public CustomerController(CustomerRepository CustomerRepository) {
        this.CustomerRepository = CustomerRepository;
    }

    // Nuevo: lo va a usar reservation-service
    @GetMapping("/{idCustomer}")
    public ResponseEntity<Customer> getById(@PathVariable Long idCustomer) {
        return CustomerRepository.findById(idCustomer)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/vehiclePlate/{vehiclePlate}")
    public ResponseEntity<Customer> getByVehiclePlate(@PathVariable String vehiclePlate) {
        return CustomerRepository.findByVehiclePlate(vehiclePlate)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Customer> listarClientes() {
        return CustomerRepository.findByActivoTrue();
    }

    @GetMapping("/baja")
    public List<Customer> listarClientesInactivos() {
        return CustomerRepository.findByActivoFalse();
    }

    @PostMapping
    public ResponseEntity<Customer> crearCliente(@RequestBody Customer cliente) {
        cliente.setActivo(true);
        cliente.setFechaAltaCliente(LocalDate.now());
        return ResponseEntity.status(201).body(CustomerRepository.save(cliente));
    }

    /*
    Necesitan datos de reservas, así que los agregamos cuando reservation-service esté andando.

    Las rutas cambian: para probar, hacé el POST y el GET a http://localhost:8081/clientes. 
    En CustomerClient, la ruta va a ser /clientes/{id}.
    */
}