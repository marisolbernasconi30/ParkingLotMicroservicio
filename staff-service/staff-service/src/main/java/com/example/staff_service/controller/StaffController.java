package com.example.staff_service.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

 
@RestController
@RequestMapping("/staff")
public class StaffController {
 
    private final StaffRepository staffRepository;
    private final ReserveRepository reserveRepository;
 
    public StaffController(StaffRepository staffRepository, ReserveRepository reserveRepository) {
        this.staffRepository = staffRepository;
        this.reserveRepository = reserveRepository;
    }
 
    @GetMapping("/vehiclePlate/{vehiclePlate}")
    public ResponseEntity<Staff> getByVehiclePlate(@PathVariable String vehiclePlate) {
        return staffRepository.findByVehiclePlate(vehiclePlate)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    @GetMapping
    public List<Staff> listarClientes() {
        return staffRepository.findByActivoTrue();
    }
 
    @GetMapping("/baja")
    public List<Staff> listarClientesInactivos() {
        return staffRepository.findByActivoFalse();
    }
 
    @PostMapping
    public ResponseEntity<Staff> crearCliente(@RequestBody Staff cliente) {
        cliente.setActivo(true);
        cliente.setFechaAltaCliente(java.time.LocalDate.now());
        Staff guardado = staffRepository.save(cliente);
        return ResponseEntity.status(201).body(guardado);
    }
 
    // NUEVO: clientes con un vehículo DENTRO del estacionamiento en este momento
    // (tienen una reserva no cancelada con checkIn <= ahora <= checkOut)
    @GetMapping("/con-vehiculo-activo")
    public List<Staff> clientesConVehiculoActivo() {
        LocalDateTime ahora = LocalDateTime.now();
        return reserveRepository.findOcupadosAhora(ahora).stream()
                .map(Reserve::getUser)
                .filter(User::isActivo)
                .distinct()
                .collect(Collectors.toList());
    }
 
    // NUEVO: clientes vigentes que AHORA MISMO no tienen un vehículo adentro
    // (pueden hacer una reserva nueva)
    @GetMapping("/sin-vehiculo-activo")
    public List<Staff> clientesSinVehiculoActivo() {
        LocalDateTime ahora = LocalDateTime.now();
        List<Long> idsConVehiculo = reserveRepository.findOcupadosAhora(ahora).stream()
                .map(r -> r.getUser().getIdUser())
                .collect(Collectors.toList());
 
        return staffRepository.findByActivoTrue().stream()
                .filter(u -> !idsConVehiculo.contains(u.getIdUser()))
                .collect(Collectors.toList());
    }
}