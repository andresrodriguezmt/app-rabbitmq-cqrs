package org.cqrs.postgres.command.persistencia.entidades;

import jakarta.persistence.*;
import lombok.*;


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

    @Column(name = "CLI_CEDULA", nullable = false)
    private String cedula;

    @Column(name = "CLI_CONTRASENIA", nullable = false)
    private String contrasenia;

    @Column(name = "CLI_ORIGEN", nullable = false)
    private String origen;

    @Column(name = "CLI_DESTINO", nullable = false)
    private String destino;

    @Column(name = "CLI_ESTADO", nullable = false)
    private String estado;

    @Column(name = "CLI_ZONA", nullable = false)
    private String zona;
}
