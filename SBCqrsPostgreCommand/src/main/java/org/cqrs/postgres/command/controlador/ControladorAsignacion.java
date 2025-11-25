package org.cqrs.postgres.command.controlador;

import org.cqrs.postgres.command.dto.AsignacionDto;
import org.cqrs.postgres.command.dto.AsignacionEvento;
import org.cqrs.postgres.command.dto.ClienteDto;
import org.cqrs.postgres.command.dto.ClienteEvento;
import org.cqrs.postgres.command.servicios.ServicioAsignacion;
import org.cqrs.postgres.command.servicios.ServicioCliente;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/LuxuryRide/AsignacionCommand")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorAsignacion {

    private final ServicioAsignacion servicioAsignacion;

    public ControladorAsignacion(ServicioAsignacion servicioAsignacion){
        this.servicioAsignacion = servicioAsignacion;
    }

    @PostMapping("/crear")
    @ResponseStatus(HttpStatus.CREATED)
    public AsignacionDto crear(@RequestBody AsignacionEvento asignacionEvento){
        return servicioAsignacion.crear(asignacionEvento);
    }

    @PutMapping("/actualizar")
    @ResponseStatus(HttpStatus.CREATED)
    public AsignacionDto actualizar(@RequestBody AsignacionEvento asignacionEvento){
        return servicioAsignacion.actualizar(asignacionEvento);
    }

}
