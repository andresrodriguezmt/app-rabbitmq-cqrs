package org.cqrs.postgres.command.servicios;

import co.rabbitmq.Producer;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.cqrs.postgres.command.configuracion.ProducerConfig;
import org.cqrs.postgres.command.dto.ClienteDto;
import org.cqrs.postgres.command.dto.ClienteEvento;
import org.cqrs.postgres.command.persistencia.entidades.Cliente;
import org.cqrs.postgres.command.persistencia.repositorio.RepositorioCliente;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ServicioCliente {
    private final ModelMapper modelMapper = new ModelMapper();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ProducerConfig producerConfig;
    private final RepositorioCliente repositorioCliente;
    private final String colaEnvioMensajes = "luxury-cqrs-cliente";

    public ServicioCliente(RepositorioCliente repositorioCliente, ProducerConfig producerConfig){
        this.repositorioCliente = repositorioCliente;
        this.producerConfig = producerConfig;
    }

    public Optional<ClienteDto> obtenerPorPk(int pkCliente){
        return Optional.ofNullable(modelMapper.map(repositorioCliente.obtenerPorPk(pkCliente).orElse(null), ClienteDto.class));
    }
    public ClienteDto crear (ClienteEvento clienteEvento) {

        ClienteDto clienteDto = clienteEvento.getClienteDto();

        if (clienteDto.getIdCliente() == null) {
            Cliente cliente = repositorioCliente.crear(modelMapper.map(clienteDto, Cliente.class));
            clienteEvento.setClienteDto(modelMapper.map(cliente, ClienteDto.class));
            enviarmensajeRabbit(clienteEvento);
            return modelMapper.map(cliente, ClienteDto.class);
        } else {
            Optional<ClienteDto> temporal = obtenerPorPk(clienteDto.getIdCliente());
            if (temporal.isPresent()) {
                return clienteDto;
            } else {
                Cliente cliente = repositorioCliente.crear(modelMapper.map(clienteDto, Cliente.class));
                clienteEvento.setClienteDto(modelMapper.map(cliente, ClienteDto.class));
                enviarmensajeRabbit(clienteEvento);
                return modelMapper.map(cliente, ClienteDto.class);
            }
        }
    }

    public ClienteDto actualizar (ClienteEvento clienteEvento){
        ClienteDto clienteDto = clienteEvento.getClienteDto();
        if(clienteDto.getIdCliente() != null){
            Optional<ClienteDto> nuevoCliente = obtenerPorPk(clienteDto.getIdCliente());
            if(nuevoCliente.isPresent()){
                if(clienteDto.getEstado() != null) nuevoCliente.get().setEstado(clienteDto.getEstado());
                if(clienteDto.getDestino() != null) nuevoCliente.get().setDestino(clienteDto.getDestino());
                if(clienteDto.getZona() != null) nuevoCliente.get().setZona(clienteDto.getZona());
                if(clienteDto.getOrigen() != null) nuevoCliente.get().setOrigen(clienteDto.getOrigen());

                Cliente cliente = repositorioCliente.actualizar(modelMapper.map(nuevoCliente.get(), Cliente.class));
                clienteEvento.setClienteDto(modelMapper.map(cliente, ClienteDto.class));
                enviarmensajeRabbit(clienteEvento);
                return modelMapper.map(cliente, ClienteDto.class);
            }
        }
        return clienteDto;
    }

    public void enviarmensajeRabbit (ClienteEvento clienteEvento){

        try {
            String json = objectMapper.writeValueAsString(clienteEvento);
            producerConfig.producer().sendToQueue(colaEnvioMensajes, json);
        }catch (Exception e){
            //
        }
    }
}
