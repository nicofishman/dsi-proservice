package ar.utn.ba.ddsi.proservices.dtos.output;

import ar.utn.ba.ddsi.proservices.models.entities.servicios.Tarea;
import lombok.Data;

@Data
public class TareaOutputDTO {
    private Long id;
    private String nombre;
    private String descripcion;

    static public TareaOutputDTO from(Tarea tarea) {
        return new TareaOutputDTO() {{
            setId(tarea.getId());
            setNombre(tarea.getNombre());
            setDescripcion(tarea.getDescripcion());
        }};
    }
}
