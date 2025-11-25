package org.cqrs.postgres.query.persistencia.entidades;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Document("Clientes")
@Builder
@Data
public class Cliente {

    @Id
    private Integer idCliente;
    private String nombre;
    private String origen;
    private String destino;
    private String estado;
    private String zona;
    private List<Asignacion> asignaciones;
}
