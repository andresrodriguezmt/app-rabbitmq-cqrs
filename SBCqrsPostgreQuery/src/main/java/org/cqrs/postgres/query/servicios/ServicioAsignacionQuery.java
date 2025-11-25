package org.cqrs.postgres.query.servicios;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.cqrs.postgres.query.dto.AsignacionDto;
import org.cqrs.postgres.query.dto.AsignacionEvento;
import org.cqrs.postgres.query.persistencia.entidades.Asignacion;
import org.cqrs.postgres.query.persistencia.repositorio.RepositorioAsignacion;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioAsignacionQuery {
    private ModelMapper modelMapper = new ModelMapper();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private RepositorioAsignacion repositorioAsignacion;

    private final String colaEnvioMensajes = "luxury-cqrs-cliente";

    public ServicioAsignacionQuery(RepositorioAsignacion repositorioAsignacion){
        this.repositorioAsignacion = repositorioAsignacion;
    }

    public List<AsignacionDto> obtenerTodos(){
        TypeToken<List<AsignacionDto>> typeToken = new TypeToken<>(){};
        return modelMapper.map(repositorioAsignacion.obtenerTodos(), typeToken.getType());
    }

    public Optional<AsignacionDto> obtenerPorPk(int pkAsignacion){
        return Optional.ofNullable(modelMapper.map(repositorioAsignacion.obtenerPorPk(pkAsignacion).orElse(null), AsignacionDto.class));
    }

    public AsignacionDto crear (AsignacionDto asignacionDto){
        if (asignacionDto.getIdAsignacion() == null){
            Asignacion asignacion = repositorioAsignacion.crear(modelMapper.map(asignacionDto, Asignacion.class));
            return modelMapper.map(asignacion, AsignacionDto.class);
        }else{
            Asignacion asignacion = repositorioAsignacion.crear(modelMapper.map(asignacionDto, Asignacion.class));
            return modelMapper.map(asignacion, AsignacionDto.class);
        }
    }

    public AsignacionDto actualizar(AsignacionDto asignacionDto){
        if (asignacionDto.getIdAsignacion() != null){
            Optional<AsignacionDto> nuevoasignacion = obtenerPorPk(asignacionDto.getIdAsignacion());

            if(nuevoasignacion.isPresent()){
                if(asignacionDto.getConductor() != null) nuevoasignacion.get().setConductor(asignacionDto.getConductor());
                if(asignacionDto.getCliente() != null) nuevoasignacion.get().setCliente(asignacionDto.getCliente());

                Asignacion asignacion = repositorioAsignacion.actualizar(modelMapper.map(nuevoasignacion.get(), Asignacion.class));
                return modelMapper.map(asignacion, AsignacionDto.class);
            }
        }
        return asignacionDto;
    }

    public boolean eliminarTodos(){
        try{
            repositorioAsignacion.eliminarTodos();
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public boolean eliminar(int pkasignacion){
        return obtenerPorPk(pkasignacion).map(asignacionDto -> {
            repositorioAsignacion.eliminarAsignacion(modelMapper.map(asignacionDto, Asignacion.class));
            return true;
        }).orElse(false);
    }

    @RabbitListener(queues = "luxury-cqrs-asignacion")
    public void RecibirMensaje(String mensajeJson) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            AsignacionEvento asignacionEvento = mapper.readValue(mensajeJson, AsignacionEvento.class);
            AsignacionDto asignacionDto = asignacionEvento.getAsignacionDto();

            switch (asignacionEvento.getTipoEvento()){
                case "CrearAsignacion":
                    crear(asignacionDto);
                case "ActualizarAsignacion":
                    actualizar(asignacionDto);
                default:
                    JOptionPane.showMessageDialog(null, "No se tiene ese tipo de evento para la asignacion");
            }

        } catch (Exception e) {
            //
        }
    }
}
