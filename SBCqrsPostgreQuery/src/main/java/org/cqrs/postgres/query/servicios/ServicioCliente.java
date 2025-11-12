package org.cqrs.postgres.query.servicios;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.cqrs.postgres.query.dto.ClienteDto;
import org.cqrs.postgres.query.persistencia.entidades.Cliente;
import org.cqrs.postgres.query.dto.ClienteEvento;
import org.cqrs.postgres.query.persistencia.repositorio.RepositorioCliente;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioCliente {
    private final ModelMapper modelMapper = new ModelMapper();
    private final RepositorioCliente repositorioCliente;

    public ServicioCliente(RepositorioCliente repositorioCliente){
        this.repositorioCliente = repositorioCliente;
    }

    public List<ClienteDto> obtenerTodos(){
        TypeToken<List<ClienteDto>> typeToken = new TypeToken<>(){};
        return modelMapper.map(repositorioCliente.obtenerTodos(), typeToken.getType());
    }

    public Optional<ClienteDto> obtenerPorPk(int pkCliente){
        return Optional.ofNullable(modelMapper.map(repositorioCliente.obtenerPorPk(pkCliente).orElse(null), ClienteDto.class));
    }

    public ClienteDto crear(ClienteDto clienteDto) {

        if (clienteDto.getIdCliente() == null) {
            Cliente cliente = repositorioCliente.crear(modelMapper.map(clienteDto, Cliente.class));
            return modelMapper.map(cliente, ClienteDto.class);
        } else {
            Optional<ClienteDto> temporal = obtenerPorPk(clienteDto.getIdCliente());
            if (temporal.isPresent()) {
                return clienteDto;
            } else {
                Cliente cliente = repositorioCliente.crear(modelMapper.map(clienteDto, Cliente.class));
                return modelMapper.map(cliente, ClienteDto.class);
            }
        }
    }

    @RabbitListener(queues = "luxury-cqrs")
    public void RecibirMensaje(String mensajeJson) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            ClienteEvento clienteEvento = mapper.readValue(mensajeJson, ClienteEvento.class);
            ClienteDto clienteDto = clienteEvento.getClienteDto();

            if (clienteEvento.getTipoEvento().equals("CrearCliente")) {
                crear(clienteDto);
            }
        } catch (Exception e) {
            //
        }
    }
}
