package org.cqrs.postgres.command.servicios;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.cqrs.postgres.command.configuracion.ProducerConfig;
import org.cqrs.postgres.command.dto.ClienteDto;
import org.cqrs.postgres.command.dto.ClienteEvento;
import org.cqrs.postgres.command.dto.ConductorDto;
import org.cqrs.postgres.command.dto.ConductorEvento;
import org.cqrs.postgres.command.persistencia.entidades.Conductor;
import org.cqrs.postgres.command.persistencia.repositorio.RepositorioCondutores;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioConductor {
    private ModelMapper modelMapper = new ModelMapper();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ProducerConfig producerConfig;
    private RepositorioCondutores repositorioCondutores;

    private final String colaEnvioMensajes = "luxury-cqrs-conductor";

    public ServicioConductor(RepositorioCondutores repositorioCondutores, ProducerConfig producerConfig){
        this.repositorioCondutores = repositorioCondutores;
        this.producerConfig = producerConfig;
    }
    public Optional<ConductorDto> obtenerPorPk(int pkConductor){
        return Optional.ofNullable(modelMapper.map(repositorioCondutores.obtenerConductor(pkConductor).orElse(null), ConductorDto.class));
    }

    public ConductorDto crear (ConductorEvento conductorEvento){
        ConductorDto conductorDto = conductorEvento.getConductorDto();

        if (conductorDto.getId() == null){
            Conductor conductor = repositorioCondutores.crear(modelMapper.map(conductorDto, Conductor.class));
            conductorEvento.setConductorDto(modelMapper.map(conductor, ConductorDto.class));
            enviarMensajeRabbit(conductorEvento);
            return modelMapper.map(conductor, ConductorDto.class);
        }else{
            Optional<ConductorDto> temporal = obtenerPorPk(conductorDto.getId());
            if(temporal.isPresent()){
                return conductorDto;
            }else{
                Conductor conductor = repositorioCondutores.crear(modelMapper.map(conductorDto, Conductor.class));
                conductorEvento.setConductorDto(modelMapper.map(conductor, ConductorDto.class));
                enviarMensajeRabbit(conductorEvento);
                return modelMapper.map(conductor, ConductorDto.class);
            }
        }
    }

    public ConductorDto actualizar(ConductorEvento conductorEvento){
        ConductorDto conductorDto = conductorEvento.getConductorDto();

        if (conductorDto.getId() != null){
            Optional<ConductorDto> nuevoConductor = obtenerPorPk(conductorDto.getId());

            if(nuevoConductor.isPresent()){
                if(conductorDto.getNombre() != null) nuevoConductor.get().setNombre(conductorDto.getNombre());
                if(conductorDto.getVehiculo() != null) nuevoConductor.get().setVehiculo(conductorDto.getVehiculo());
                if(conductorDto.getZona() != null) nuevoConductor.get().setZona(conductorDto.getZona());
                if(conductorDto.getDisponibilidad() != null) nuevoConductor.get().setDisponibilidad(conductorDto.getDisponibilidad());
                if(conductorDto.getMensaje() != null) nuevoConductor.get().setMensaje(conductorDto.getMensaje());

                Conductor conductor = repositorioCondutores.actualizar(modelMapper.map(nuevoConductor.get(), Conductor.class));
                conductorEvento.setConductorDto(modelMapper.map(conductor, ConductorDto.class));
                enviarMensajeRabbit(conductorEvento);
                return modelMapper.map(conductor, ConductorDto.class);
            }
        }
        return conductorDto;
    }

    public boolean eliminarTodos(){
        try{
            repositorioCondutores.eliminarTodos();
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public boolean eliminar(int pkConductor){
        return obtenerPorPk(pkConductor).map(conductorDto -> {
            repositorioCondutores.eliminarConductor(modelMapper.map(conductorDto, Conductor.class));
            return true;
        }).orElse(false);
    }

    public void enviarMensajeRabbit (ConductorEvento conductorEvento){

        try {
            String json = objectMapper.writeValueAsString(conductorEvento);
            producerConfig.producer().sendToQueue(colaEnvioMensajes, json);
        }catch (Exception e){
            //
        }
    }
}
