package org.cqrs.postgres.query.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cqrs.postgres.query.persistencia.entidades.Cliente;
import org.cqrs.postgres.query.persistencia.entidades.Conductor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AsignacionDto {

    private Integer idAsignacion;
    private Cliente cliente;
    private Conductor conductor;
}
