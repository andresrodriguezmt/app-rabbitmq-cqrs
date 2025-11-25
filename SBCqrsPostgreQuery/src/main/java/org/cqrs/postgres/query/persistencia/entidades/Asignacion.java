package org.cqrs.postgres.query.persistencia.entidades;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document("asignaciones")
public class Asignacion {

    @Id
    private Integer idAsignacion;

    private Cliente cliente;

    private Conductor conductor;
}
