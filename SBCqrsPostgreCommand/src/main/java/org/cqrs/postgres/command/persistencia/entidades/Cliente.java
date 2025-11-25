package org.cqrs.postgres.command.persistencia.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Table(name = "CLIENTES")
@ToString
@Entity
@Builder
@Data
public class Cliente {

    @Id
    @Column(name = "CLI_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_CLIENTE")
    @SequenceGenerator(name = "SEQ_CLIENTE", sequenceName = "SEQ_CLIENTE", allocationSize = 1)
    private Integer idCliente;

    @Column(name = "CLI_NOMBRE", nullable = false)
    private String nombre;

    @Column(name = "CLI_ORIGEN", nullable = true)
    private String origen;

    @Column(name = "CLI_DESTINO", nullable = true)
    private String destino;

    @Column(name = "CLI_ESTADO", nullable = true)
    private String estado;

    @Column(name = "CLI_ZONA", nullable = true)
    private String zona;

    @OneToMany(cascade = {CascadeType.PERSIST}, mappedBy = "cliente")
    @JsonIgnore
    @ToString.Exclude
    @JsonIgnoreProperties({"cliente", "conductor"})
    private List<Asignacion> asignaciones;

}
