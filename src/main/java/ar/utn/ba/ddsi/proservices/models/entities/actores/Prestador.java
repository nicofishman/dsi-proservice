package ar.utn.ba.ddsi.proservices.models.entities.actores;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Prestadores")
public class Prestador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellido", nullable = false)
    private String apellido;

    @Column(name = "foto")
    private String foto;

    @Column(name = "fechaNacimiento")
    private LocalDate fechaNacimiento;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoDocumento")
    private TipoDocumento tipoDocumento;

    @Column(name = "nroDocumento")
    private String nroDocumento;

    @Column(name = "cuitCuil")
    private String cuitCuil;

    @ElementCollection()
    @CollectionTable(name = "prestador_email", joinColumns = @JoinColumn(name = "prestador_id", referencedColumnName = "id"))
    @Column(name = "email")
    private List<String> emails;

    @ElementCollection()
    @CollectionTable(name = "prestador_telefono", joinColumns = @JoinColumn(name = "prestador_id", referencedColumnName = "id"))
    @Column(name = "telefono")
    private List<String> telefonos;

    @OneToMany
    @JoinColumn(name = "prestador_id")
    private List<Disponibilidad> disponibilidades;
}

