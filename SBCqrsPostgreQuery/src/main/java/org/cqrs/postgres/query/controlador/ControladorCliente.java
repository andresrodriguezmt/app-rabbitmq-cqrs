package org.cqrs.postgres.query.controlador;

import org.cqrs.postgres.query.dto.ClienteDto;
import org.cqrs.postgres.query.servicios.ServicioCliente;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/LuxuryRide/Cliente")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ControladorCliente {

    private final ServicioCliente servicioCliente;

    public ControladorCliente(ServicioCliente servicioCliente){
        this.servicioCliente = servicioCliente;
    }

    @GetMapping("/obtenerTodos")
    public List<ClienteDto> obtenerTodos(){
        return servicioCliente.obtenerTodos();
    }

}
