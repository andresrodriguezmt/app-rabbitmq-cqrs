package org.cqrs.postgres.command.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteDto {

    private Integer idCliente;
    private String nombre;
    private String cedula;
    private String contrasenia;
    private String origen;
    private String destino;
    private String estado;
    private String zona;
}
