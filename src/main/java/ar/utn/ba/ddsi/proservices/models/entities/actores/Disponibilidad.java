package ar.utn.ba.ddsi.proservices.models.entities.actores;

import ar.utn.ba.ddsi.proservices.converters.DiaDeLaSemanaAttributeConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "prestador_disponibilidad")
public class Disponibilidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private LocalTime horaInicio;

    @Column
    private LocalTime horaFin;

    @Convert(converter = DiaDeLaSemanaAttributeConverter.class)
    private DayOfWeek dia;
}
