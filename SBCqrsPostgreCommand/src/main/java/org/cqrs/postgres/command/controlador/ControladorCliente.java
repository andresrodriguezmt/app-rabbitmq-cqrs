package org.cqrs.postgres.command.controlador;

import org.cqrs.postgres.command.dto.ClienteDto;
import org.cqrs.postgres.command.dto.ClienteEvento;
import org.cqrs.postgres.command.servicios.ServicioCliente;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/LuxuryRide/ClienteCommand")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorCliente {

    private final ServicioCliente servicioCliente;

    public ControladorCliente(ServicioCliente servicioCliente){
        this.servicioCliente = servicioCliente;
    }

    @PostMapping("/crear")
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteDto crear(@RequestBody ClienteEvento clienteEvento){
        return servicioCliente.crear(clienteEvento);
    }

    @PutMapping("/actualizar")
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteDto actualizar(@RequestBody ClienteEvento clienteEvento){
        return servicioCliente.actualizar(clienteEvento);
    }

}
