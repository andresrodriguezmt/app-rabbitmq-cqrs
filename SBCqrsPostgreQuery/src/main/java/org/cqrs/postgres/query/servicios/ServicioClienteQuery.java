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

import javax.swing.*;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioClienteQuery {
    private final ModelMapper modelMapper = new ModelMapper();
    private RepositorioCliente repositorioCliente;

    public ServicioClienteQuery(RepositorioCliente repositorioCliente){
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
            Cliente cliente = repositorioCliente.crear(modelMapper.map(clienteDto, Cliente.class));
            return modelMapper.map(cliente, ClienteDto.class);
        }
    }

    public ClienteDto actualizar (ClienteDto clienteDto){
        if(clienteDto.getIdCliente() != null){
            Optional<ClienteDto> nuevoCliente = obtenerPorPk(clienteDto.getIdCliente());

            if(nuevoCliente.isPresent()){
                if(clienteDto.getEstado() != null) nuevoCliente.get().setEstado(clienteDto.getEstado());
                if(clienteDto.getDestino() != null) nuevoCliente.get().setDestino(clienteDto.getDestino());
                if(clienteDto.getZona() != null) nuevoCliente.get().setZona(clienteDto.getZona());
                if(clienteDto.getOrigen() != null) nuevoCliente.get().setOrigen(clienteDto.getOrigen());

                Cliente cliente = repositorioCliente.actualizar(modelMapper.map(nuevoCliente.get(), Cliente.class));

                return modelMapper.map(cliente, ClienteDto.class);
            }
        }
        return clienteDto;
    }

    @RabbitListener(queues = "luxury-cqrs-cliente")
    public void RecibirMensaje(String mensajeJson) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            ClienteEvento clienteEvento = mapper.readValue(mensajeJson, ClienteEvento.class);
            ClienteDto clienteDto = clienteEvento.getClienteDto();

            switch (clienteEvento.getTipoEvento()){
                case "CrearCliente":
                    crear(clienteDto);
                case "ActualizarCliente":
                    actualizar(clienteDto);
                default:
                    JOptionPane.showMessageDialog(null, "No se tiene ese tipo de evento para el cliente");
            }

        } catch (Exception e) {
            //
        }
    }
}
