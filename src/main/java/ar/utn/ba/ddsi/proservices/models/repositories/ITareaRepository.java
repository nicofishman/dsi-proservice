package ar.utn.ba.ddsi.proservices.models.repositories;

import ar.utn.ba.ddsi.proservices.models.entities.servicios.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITareaRepository extends JpaRepository<Tarea, Long> {
}
