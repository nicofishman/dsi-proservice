package ar.utn.ba.ddsi.proservices.services.impl;

import ar.utn.ba.ddsi.proservices.dtos.input.ServicioInputDTO;
import ar.utn.ba.ddsi.proservices.dtos.input.TareaInputDTO;
import ar.utn.ba.ddsi.proservices.dtos.output.ServicioOutputDTO;
import ar.utn.ba.ddsi.proservices.dtos.output.TareaOutputDTO;
import ar.utn.ba.ddsi.proservices.models.entities.servicios.Servicio;
import ar.utn.ba.ddsi.proservices.models.entities.servicios.Tarea;
import ar.utn.ba.ddsi.proservices.models.repositories.IServicioRepository;
import ar.utn.ba.ddsi.proservices.models.repositories.ITareaRepository;
import ar.utn.ba.ddsi.proservices.services.IServiciosService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiciosService implements IServiciosService {
    private final IServicioRepository servicioRepository;
    private final ITareaRepository tareaRepository;

    public ServiciosService(IServicioRepository servicioRepository, ITareaRepository tareaRepository) {
        this.servicioRepository = servicioRepository;
        this.tareaRepository = tareaRepository;
    }


    @Override
    public List<ServicioOutputDTO> buscarTodos() {
        List<Servicio> servicios = this.servicioRepository.findAll();
        return servicios.stream().map(ServicioOutputDTO::from).toList();
    }

    @Override
    public Long agregarServicio(ServicioInputDTO servicioInputDTO) {
        Servicio servicio = new Servicio();
        servicio.setNombre(servicioInputDTO.getNombre());
        servicio.setDescripcion(servicioInputDTO.getDescripcion());

        this.servicioRepository.save(servicio); // Setea el ID al guardar

        return servicio.getId();
    }

    @Override
    public List<TareaOutputDTO> agregarTareasAlSerivicio(Long idServicio, List<TareaInputDTO> tareasInputDTO) {
        Servicio servicio = this.servicioRepository
                .findById(idServicio)
                .orElseThrow(() -> new RuntimeException("No se encontró el servicio con id " + idServicio));

        List<Tarea> tareas = tareasInputDTO.stream().map(tareaInputDTO -> {
            Tarea tarea = new Tarea();
            tarea.setNombre(tareaInputDTO.getNombre());
            tarea.setDescripcion(tareaInputDTO.getDescripcion());
            tarea.setServicio(servicio);
            return tarea;
        }).toList();

        List<Tarea> tareasGuardadas = this.tareaRepository.saveAll(tareas);
        return tareasGuardadas.stream().map(TareaOutputDTO::from).toList();
    }

    @Override
    public List<TareaOutputDTO> obtenerTareasDeServicio(Long idServicio) {
        Servicio servicio = this.servicioRepository
                .findById(idServicio)
                .orElseThrow(() -> new RuntimeException("No se encontró el servicio con id " + idServicio));

        return servicio.getTareas() // El objeto de Servicio ya tiene las tareas cargadas
                .stream()
                .map(TareaOutputDTO::from)
                .toList();
    }
}
