package org.cqrs.postgres.command.servicios;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.cqrs.postgres.command.configuracion.ProducerConfig;
import org.cqrs.postgres.command.dto.AsignacionDto;
import org.cqrs.postgres.command.dto.AsignacionEvento;
import org.cqrs.postgres.command.persistencia.entidades.Asignacion;
import org.cqrs.postgres.command.persistencia.repositorio.RepositorioAsignacion;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ServicioAsignacion {
    private ModelMapper modelMapper = new ModelMapper();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ProducerConfig producerConfig;
    private RepositorioAsignacion repositorioAsignacion;

    private final String colaEnvioMensajes = "luxury-cqrs-asignacion";

    public ServicioAsignacion(RepositorioAsignacion repositorioAsignacion, ProducerConfig producerConfig){
        this.repositorioAsignacion = repositorioAsignacion;
        this.producerConfig = producerConfig;
    }
    public Optional<AsignacionDto> obtenerPorPk(int pkAsignacion){
        return Optional.ofNullable(modelMapper.map(repositorioAsignacion.obtenerPorPk(pkAsignacion).orElse(null), AsignacionDto.class));
    }

    public AsignacionDto crear (AsignacionEvento asignacionEvento){
        AsignacionDto asignacionDto = asignacionEvento.getAsignacionDto();

        if (asignacionDto.getIdAsignacion() == null){
            Asignacion asignacion = repositorioAsignacion.crear(modelMapper.map(asignacionDto, Asignacion.class));
            asignacionEvento.setAsignacionDto(modelMapper.map(asignacion, AsignacionDto.class));
            enviarMensajeRabbit(asignacionEvento);
            return modelMapper.map(asignacion, AsignacionDto.class);
        }else{
            Optional<AsignacionDto> temporal = obtenerPorPk(asignacionDto.getIdAsignacion());
            if(temporal.isPresent()){
                return asignacionDto;
            }else{
                Asignacion asignacion = repositorioAsignacion.crear(modelMapper.map(asignacionDto, Asignacion.class));
                asignacionEvento.setAsignacionDto(modelMapper.map(asignacion, AsignacionDto.class));
                enviarMensajeRabbit(asignacionEvento);
                return modelMapper.map(asignacion, AsignacionDto.class);
            }
        }
    }

    public AsignacionDto actualizar(AsignacionEvento asignacionEvento){
        AsignacionDto asignacionDto = asignacionEvento.getAsignacionDto();
        if (asignacionDto.getIdAsignacion() != null){
            Optional<AsignacionDto> nuevoasignacion = obtenerPorPk(asignacionDto.getIdAsignacion());

            if(nuevoasignacion.isPresent()){
                if(asignacionDto.getConductor() != null) nuevoasignacion.get().setConductor(asignacionDto.getConductor());
                if(asignacionDto.getCliente() != null) nuevoasignacion.get().setCliente(asignacionDto.getCliente());

                Asignacion asignacion = repositorioAsignacion.actualizar(modelMapper.map(nuevoasignacion.get(), Asignacion.class));
                asignacionEvento.setAsignacionDto(modelMapper.map(asignacion, AsignacionDto.class));
                enviarMensajeRabbit(asignacionEvento);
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

    public void enviarMensajeRabbit (AsignacionEvento asignacionEvento){

        try {
            String json = objectMapper.writeValueAsString(asignacionEvento);
            producerConfig.producer().sendToQueue(colaEnvioMensajes, json);
        }catch (Exception e){
            //
        }
    }
}
