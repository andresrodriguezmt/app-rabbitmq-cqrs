package org.cqrs.postgres.query.controladores;


import org.cqrs.postgres.query.dto.ClienteDto;
import org.cqrs.postgres.query.servicios.ServicioClienteQuery;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/LuxuryRide/ClienteQuery")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorClienteQuery {

    private final ServicioClienteQuery servicioClienteQuery;

    public ControladorClienteQuery(ServicioClienteQuery servicioClienteQuery){
        this.servicioClienteQuery = servicioClienteQuery;
    }

    @GetMapping("/obtenerTodos")
    public List<ClienteDto> obtenerClientes() {
        return servicioClienteQuery.obtenerTodos();
    }

    @GetMapping("/obtener/{pkCliente}")
    public Optional<ClienteDto> obtenerCliente(@PathVariable("pkCliente") int pkCliente) {
        return servicioClienteQuery.obtenerPorPk(pkCliente);
    }

}