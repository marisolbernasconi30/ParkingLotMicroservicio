package com.example.staff_service.controller;

//import java.util.List;
import org.springframework.web.bind.annotation.*;

//import com.example.staff_service.dto.IngresoProyectadoDTO;
//import com.example.staff_service.dto.OcupacionDTO;
//import com.example.staff_service.dto.PagoPendienteDTO;
//import com.example.staff_service.dto.ParkingOcupadoDTO;
import com.example.staff_service.service.EstadisticasService;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticasController {

    //private final EstadisticasService estadisticasService;

    //public EstadisticasController(EstadisticasService estadisticasService) {
    //    this.estadisticasService = estadisticasService;
    //}

   /* @GetMapping("/ocupacion-hoy")
    public OcupacionDTO ocupacionHoy() {
        return estadisticasService.getOcupacionHoy();
    }

    @GetMapping("/pagos-pendientes")
    public List<PagoPendienteDTO> pagosPendientes() {
        return estadisticasService.getPagosPendientes();
    }

    @GetMapping("/ocupados")
    public List<ParkingOcupadoDTO> ocupados() {
        return estadisticasService.getOcupados();
    }

    @GetMapping("/ingreso-proyectado")
    public IngresoProyectadoDTO ingresoProyectado() {
        return estadisticasService.getIngresoProyectado();
    }*/
}