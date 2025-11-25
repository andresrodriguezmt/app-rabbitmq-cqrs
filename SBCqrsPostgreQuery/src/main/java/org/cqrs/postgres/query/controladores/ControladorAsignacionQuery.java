package org.cqrs.postgres.query.controladores;

import org.cqrs.postgres.query.dto.AsignacionDto;
import org.cqrs.postgres.query.dto.ClienteDto;
import org.cqrs.postgres.query.servicios.ServicioAsignacionQuery;
import org.cqrs.postgres.query.servicios.ServicioClienteQuery;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/LuxuryRide/AsignacionQuery")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorAsignacionQuery {

    private final ServicioAsignacionQuery servicioAsignacionQuery;

    public ControladorAsignacionQuery(ServicioAsignacionQuery servicioAsignacionQuery){
        this.servicioAsignacionQuery = servicioAsignacionQuery;
    }

    @GetMapping("/obtenerTodos")
    public List<AsignacionDto> obtenerClientes() {
        return servicioAsignacionQuery.obtenerTodos();
    }

    @GetMapping("/obtener/{pkAsignacion}")
    public Optional<AsignacionDto> obtenerCliente(@PathVariable("pkAsignacion") int pkAsignacion) {
        return servicioAsignacionQuery.obtenerPorPk(pkAsignacion);
    }
}
