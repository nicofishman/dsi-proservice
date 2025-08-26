package ar.utn.ba.ddsi.proservices.controllers;

import ar.utn.ba.ddsi.proservices.dtos.input.ServicioInputDTO;
import ar.utn.ba.ddsi.proservices.dtos.input.TareaInputDTO;
import ar.utn.ba.ddsi.proservices.dtos.output.ServicioOutputDTO;
import ar.utn.ba.ddsi.proservices.dtos.output.TareaOutputDTO;
import ar.utn.ba.ddsi.proservices.services.IServiciosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/servicios")
public class ServicioController {
    private final IServiciosService servicioService;

    public ServicioController(IServiciosService servicioService) {
        this.servicioService = servicioService;
    }

    @GetMapping
    public ResponseEntity<List<ServicioOutputDTO>> obtenerTodos() {
        List<ServicioOutputDTO> servicios = this.servicioService.buscarTodos();
        return ResponseEntity.ok(servicios);
    }

    @PostMapping
    public ResponseEntity<Long> crearServicio(@RequestBody ServicioInputDTO servicioInputDTO) {
        Long id = this.servicioService.agregarServicio(servicioInputDTO);
        return ResponseEntity.ok(id);
    }
    
    @PostMapping("{id}/tareas")
    public ResponseEntity<List<TareaOutputDTO>> crearTareasParaServicio(
            @PathVariable("id") Long idServicio,
            @RequestBody List<TareaInputDTO> tareasInputDTO
    ) {
        List<TareaOutputDTO> tareasCreadas = this.servicioService.agregarTareasAlSerivicio(idServicio, tareasInputDTO);
        return ResponseEntity.ok(tareasCreadas);
    }

    @GetMapping("{id}/tareas")
    public ResponseEntity<List<TareaOutputDTO>> obtenerTareasDeServicio(@PathVariable("id") Long idServicio) {
        List<TareaOutputDTO> servicios = this.servicioService.obtenerTareasDeServicio(idServicio);
        return ResponseEntity.ok(servicios);
    }
}
