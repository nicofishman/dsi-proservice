package ar.utn.ba.ddsi.proservices.models.entities.servicios;

import ar.utn.ba.ddsi.proservices.models.entities.actores.Prestador;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ServicioOfrecido")
public class ServicioOfrecido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "prestador_id")
    private Prestador prestador;

    @ManyToOne
    @JoinColumn(name = "servicio_id")
    private Servicio servicio;

    @Column(name = "experiencias")
    private String experiencias;

    @ElementCollection
    @CollectionTable(name = "servicioOfrecido_foto", joinColumns = @JoinColumn(name = "servicioOfrecido_id", referencedColumnName = "id"))
    @Column(name = "foto")
    private List<String> fotos;

    @Column
    private Float radioCoberturaEnKms;

}
