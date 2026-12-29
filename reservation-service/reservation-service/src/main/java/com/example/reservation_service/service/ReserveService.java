package com.example.reservation_service.service;
 
import java.time.LocalDateTime;
//import java.util.Comparator;
import java.util.List;

import org.springframework.http.HttpStatus;
//import java.util.Optional;
//import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.reservation_service.dto.ClienteDTO;
import com.example.reservation_service.dto.ReserveDTO;
//import com.example.reservation_service.dto.ReserveResumenDTO;
import com.example.reservation_service.entity.Parking;
//import com.example.reservation_service.entity.Payment;
import com.example.reservation_service.entity.Reserve;
//import com.example.reservation_service.entity.User;
//import com.example.reservation_service.repository.PaymentRepository;
import com.example.reservation_service.repository.ReserveRepository;
//import com.example.reservation_service.repository.UserRepository;
import com.example.reservation_service.client.CustomerClient;
import com.example.reservation_service.repository.ParkingRepository;
@Service
public class ReserveService {
 
    private final ReserveRepository reserveRepository;
    private final ParkingRepository parkingRepository;
    //private final UserRepository userRepository;
    //private final PaymentRepository paymentRepository;
    //private final PaymentService paymentService;
    private final CustomerClient customerClient;
 
   /*  public ReserveService(ReserveRepository reserveRepository,
                           UserRepository userRepository,
                           PaymentRepository paymentRepository,
                           PaymentService paymentService) {
        this.reserveRepository = reserveRepository;
        this.userRepository = userRepository;
        this.paymentRepository = paymentRepository;
        this.paymentService = paymentService;
    }*/
 
        public ReserveService(ReserveRepository reserveRepository,CustomerClient customerClient,ParkingRepository parkingRepository) {
        this.reserveRepository = reserveRepository;
        this.customerClient = customerClient;
        this.parkingRepository = parkingRepository;
    }
    public ReserveDTO create(ReserveDTO reserveDTO) {
 
        Parking parking = parkingRepository.findById(reserveDTO.getParking().getIdParking())
        .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "La cochera no existe"));
        ClienteDTO cliente = customerClient.buscar(reserveDTO.getIdCustomer());

        //tengo que crear un customerRepository? 
        //Un repository busca en tu base, y los clientes no están ahí.
        //Quien los busca es customerClient

        if (!cliente.activo()) { //isActivo() me da error
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The client is not active");
        }
 
        if (reserveDTO.getCheckIn().isAfter(reserveDTO.getCheckOut())
                || reserveDTO.getCheckIn().isEqual(reserveDTO.getCheckOut())) {
            throw new RuntimeException(
                    "The check-in date cannot be equal to or later than the check-out date.");
        }
 
        if (reserveRepository.existsOverlappingReservation(
                parking.getIdParking(),
                reserveDTO.getCheckIn(),
                reserveDTO.getCheckOut())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"This parking is already reserved");
        }
 
        //  el mismo cliente no puede tener otra reserva solapada en otro parking
        if (reserveRepository.existsOverlappingReservationForCustomer(
                reserveDTO.getIdCustomer(), //solucione
                reserveDTO.getCheckIn(),
                reserveDTO.getCheckOut())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This client already has an overlapping reservation");
        }
 
        Reserve reserve = new Reserve();
        reserve.setParking(parking);
        reserve.setIdCustomer(reserveDTO.getIdCustomer()); //solucione
        reserve.setCheckIn(reserveDTO.getCheckIn());
        reserve.setCheckOut(reserveDTO.getCheckOut());
        reserve.setActive(true);
 
        reserveRepository.save(reserve);
 
        ReserveDTO reserveSaveDTO = new ReserveDTO();
        reserveSaveDTO.setIdReserve(reserve.getIdReserve());
        reserveSaveDTO.setIdCustomer(reserve.getIdCustomer());
        reserveSaveDTO.setParking(reserve.getParking());
        reserveSaveDTO.setCheckIn(reserve.getCheckIn());
        reserveSaveDTO.setCheckOut(reserve.getCheckOut());
        reserveSaveDTO.setActive(reserve.isActive());
 
        return reserveSaveDTO;
    }
 
    public List<Reserve> listAllReserve() {
        return reserveRepository.findAll();
    }
 
    public Reserve update(Long idReserve, Reserve reserve) {
        Reserve reserveUpdate = reserveRepository.findById(idReserve)
                .orElseThrow(() -> new RuntimeException("Reserve not found"));
 
        if (reserve.getCheckIn().isAfter(reserve.getCheckOut())
                || reserve.getCheckIn().isEqual(reserve.getCheckOut())) {
            throw new IllegalArgumentException(
                    "El check-in no puede ser igual o posterior al check-out.");
        }
 
        reserveUpdate.setIdCustomer(reserve.getIdCustomer());
        reserveUpdate.setParking(reserve.getParking());
        reserveUpdate.setCheckIn(reserve.getCheckIn());
        reserveUpdate.setCheckOut(reserve.getCheckOut());
        reserveUpdate.setActive(reserve.isActive());
 
        return reserveRepository.save(reserveUpdate);
    }
 
    // Borrado lógico: "cancelar" la reserva, no tiene nada que ver con si está
    // ocupando el parking ahora mismo (eso se calcula por fecha).
    public boolean deleteReserve(Long idReserve) {
        return reserveRepository.findById(idReserve).map(reserve -> {
            reserve.setActive(false);
            reserveRepository.save(reserve);
            return true;
        }).orElse(false);
    }
 
    public Reserve getReserveById(Long idReserve) {
        return reserveRepository.findById(idReserve)
                .orElseThrow(() -> new RuntimeException("Id for Reserve not found"));
    }
 
    public Reserve getParkingById(Long idParking) {
        return reserveRepository.findByParking_IdParking(idParking)
                .orElseThrow(() -> new RuntimeException("IdParking for Reserve not found"));
    }
 
    // resumen con estado calculado por fecha ----------
 
    /*
    
    public List<ReserveResumenDTO> getResumen() {
        LocalDateTime ahora = LocalDateTime.now();
        return reserveRepository.findByIsActiveTrue().stream()
                .sorted(Comparator.comparing(Reserve::getCheckIn))
                .map(r -> armarResumen(r, ahora))
                .collect(Collectors.toList());
    }
 
    public List<ReserveResumenDTO> getResumenCanceladas() {
        LocalDateTime ahora = LocalDateTime.now();
        return reserveRepository.findByIsActiveFalse().stream()
                .sorted(Comparator.comparing(Reserve::getCheckIn).reversed())
                .map(r -> armarResumen(r, ahora))
                .collect(Collectors.toList());
    }
 
    public List<ReserveResumenDTO> getResumenPorCliente(Long idUser) {
        LocalDateTime ahora = LocalDateTime.now();
        return reserveRepository.findByUser_IdUser(customerClient).stream()
                .filter(Reserve::isActive)
                .sorted(Comparator.comparing(Reserve::getCheckIn))
                .map(r -> armarResumen(r, ahora))
                .collect(Collectors.toList());
    }
 
   /*  private ReserveResumenDTO armarResumen(Reserve r, LocalDateTime ahora) {
        Optional<Payment> pagoOpt = paymentRepository.findByReserve_IdReserve(r.getIdReserve());
        boolean pagada = pagoOpt.isPresent() && pagoOpt.get().isPaid();
 
        double monto;
        if (pagoOpt.isPresent()) {
            monto = pagoOpt.get().getCost();
        } else {
            try {
                monto = paymentService.calculateCostParking(r.getCheckIn(), r.getCheckOut());
            } catch (IllegalArgumentException e) {
                monto = 0.0; // reserva con fechas inconsistentes: no rompemos el listado
            }
        }
 
        ReserveResumenDTO dto = new ReserveResumenDTO();
        dto.setIdReserve(r.getIdReserve());
        dto.setIdParking(r.getParking().getIdParking());
        dto.setCliente(r.getUser().getName() + " " + r.getUser().getLastname());
        dto.setCheckIn(r.getCheckIn());
        dto.setCheckOut(r.getCheckOut());
        dto.setEstado(calcularEstado(r, ahora));
        dto.setPagada(pagada);
        dto.setMonto(monto);
        return dto;
    }
 
    private String calcularEstado(Reserve r, LocalDateTime ahora) {
        if (ahora.isBefore(r.getCheckIn())) return "PENDIENTE";
        if (ahora.isAfter(r.getCheckOut())) return "VENCIDA";
        return "ACTIVA";
    }*/
}