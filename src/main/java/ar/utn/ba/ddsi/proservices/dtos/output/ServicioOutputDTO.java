package ar.utn.ba.ddsi.proservices.dtos.output;

import ar.utn.ba.ddsi.proservices.models.entities.servicios.Servicio;
import lombok.Data;

@Data
public class ServicioOutputDTO {
    private Long id;
    private String nombre;
    private String descripcion;

    static public ServicioOutputDTO from(Servicio servicio) {
        return new ServicioOutputDTO() {{
            setId(servicio.getId());
            setNombre(servicio.getNombre());
            setDescripcion(servicio.getDescripcion());
        }};
    }
}
