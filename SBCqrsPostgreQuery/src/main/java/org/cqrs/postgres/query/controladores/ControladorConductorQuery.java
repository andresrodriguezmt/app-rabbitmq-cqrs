package org.cqrs.postgres.query.controladores;

import org.cqrs.postgres.query.dto.ClienteDto;
import org.cqrs.postgres.query.dto.ConductorDto;
import org.cqrs.postgres.query.servicios.ServicioClienteQuery;
import org.cqrs.postgres.query.servicios.ServicioConductorQuery;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/LuxuryRide/ConductorQuery")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorConductorQuery {

    private final ServicioConductorQuery servicioConductorQuery;

    public ControladorConductorQuery(ServicioConductorQuery servicioConductorQuery){
        this.servicioConductorQuery = servicioConductorQuery;
    }

    @GetMapping("/obtenerTodos")
    public List<ConductorDto> obtenerClientes() {
        return servicioConductorQuery.obtenerTodos();
    }

    @GetMapping("/obtener/{pkConductor}")
    public Optional<ConductorDto> obtenerCliente(@PathVariable("pkConductor") int pkConductor) {
        return servicioConductorQuery.obtenerPorPk(pkConductor);
    }
}
