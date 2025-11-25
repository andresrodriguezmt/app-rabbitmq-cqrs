package org.cqrs.postgres.command.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConductorDto {

    private Integer id;
    private String nombre;
    private String vehiculo;
    private String mensaje;
    private String disponibilidad;
    private String zona;
}
