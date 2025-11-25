package org.cqrs.postgres.query.persistencia.entidades;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document("Conductores")
public class Conductor {

    @Id
    private Integer id;
    private String nombre;
    private String vehiculo;
    private String mensaje;
    private String disponibilidad;
    private String zona;
    private List<Asignacion> asignaciones;
}
