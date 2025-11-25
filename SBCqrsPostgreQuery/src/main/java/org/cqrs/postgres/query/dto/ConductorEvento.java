package org.cqrs.postgres.query.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConductorEvento {

    private String tipoEvento;
    private ConductorDto conductorDto;
}
