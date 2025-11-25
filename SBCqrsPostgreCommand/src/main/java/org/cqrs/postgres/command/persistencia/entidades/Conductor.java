package org.cqrs.postgres.command.persistencia.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "CONDUCTORES")
@Entity
public class Conductor {

    @Id
    @Column(name = "CON_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CON_CONDUCTOR")
    @SequenceGenerator(name = "CON_CONDUCTOR", sequenceName = "CON_CONDUCTOR", allocationSize = 1)
    private Integer id;

    @Column(name = "CON_NOMBRE", nullable = false)
    private String nombre;

    @Column(name = "CON_VEHICULO", nullable = false)
    private String vehiculo;

    @Column(name = "CON_MENSAJE", nullable = false)
    private String mensaje;

    @Column(name = "CON_DISPONIBILIDAD", nullable = false)
    private String disponibilidad;

    @Column(name = "CON_ZONA", nullable = false)
    private String zona;

    @OneToMany(cascade = {CascadeType.PERSIST}, mappedBy = "conductor")
    @JsonIgnore
    @ToString.Exclude
    @JsonIgnoreProperties({"conductor", "cliente" })
    private List<Asignacion> asignaciones;

}
