package org.cqrs.postgres.command.controlador;

import org.cqrs.postgres.command.dto.ClienteDto;
import org.cqrs.postgres.command.dto.ClienteEvento;
import org.cqrs.postgres.command.servicios.ServicioCliente;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/LuxuryRide/Cliente")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorCliente {

    private final ServicioCliente servicioCliente;

    public ControladorCliente(ServicioCliente servicioCliente){
        this.servicioCliente = servicioCliente;
    }

    @PostMapping("/crear")
    public ClienteDto crear(@RequestBody ClienteEvento clienteEvento){
        return servicioCliente.crear(clienteEvento);
    }

}
