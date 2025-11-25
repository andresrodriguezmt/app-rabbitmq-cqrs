package org.cqrs.postgres.command.controlador;

import org.cqrs.postgres.command.dto.ClienteDto;
import org.cqrs.postgres.command.dto.ClienteEvento;
import org.cqrs.postgres.command.dto.ConductorDto;
import org.cqrs.postgres.command.dto.ConductorEvento;
import org.cqrs.postgres.command.servicios.ServicioCliente;
import org.cqrs.postgres.command.servicios.ServicioConductor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/LuxuryRide/ConductorCommand")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorConductor {
    private final ServicioConductor servicioConductor;

    public ControladorConductor(ServicioConductor servicioConductor){
        this.servicioConductor = servicioConductor;
    }

    @PostMapping("/crear")
    @ResponseStatus(HttpStatus.CREATED)
    public ConductorDto crear(@RequestBody ConductorEvento conductorEvento){
        return servicioConductor.crear(conductorEvento);
    }

    @PutMapping("/actualizar")
    @ResponseStatus(HttpStatus.CREATED)
    public ConductorDto actualizar(@RequestBody ConductorEvento conductorEvento){
        return servicioConductor.actualizar(conductorEvento);
    }
}
