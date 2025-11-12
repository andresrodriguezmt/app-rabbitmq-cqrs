package org.cqrs.postgres.command.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClienteEvento {

    private String tipoEvento;
    private ClienteDto clienteDto;
}