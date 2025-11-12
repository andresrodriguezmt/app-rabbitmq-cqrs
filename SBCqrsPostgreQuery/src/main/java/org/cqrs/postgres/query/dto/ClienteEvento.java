package org.cqrs.postgres.query.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cqrs.postgres.query.dto.ClienteDto;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClienteEvento {

    private String tipoEvento;
    private ClienteDto clienteDto;
}
