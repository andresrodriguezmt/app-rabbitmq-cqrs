package org.cqrs.postgres.command.persistencia.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "ASIGNACIONES")
@Entity
public class Asignacion {

    @Id
    @Column(name = "ASI_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_ASIGNACION")
    @SequenceGenerator(name = "SEQ_ASIGNACION", sequenceName = "SEQ_ASIGNACION", allocationSize = 1)
    private Integer idAsignacion;

    @ManyToOne
    @JoinColumn(name = "CLI_ID")
    @JsonIgnore
    @ToString.Exclude
    @JsonIgnoreProperties({"asignaciones"})
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "CON_ID")
    @JsonIgnore
    @ToString.Exclude
    @JsonIgnoreProperties({"asignaciones"})
    private Conductor conductor;
}
