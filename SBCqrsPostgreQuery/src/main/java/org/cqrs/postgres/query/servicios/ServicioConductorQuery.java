package org.cqrs.postgres.query.servicios;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.cqrs.postgres.query.dto.ConductorDto;
import org.cqrs.postgres.query.dto.ConductorEvento;
import org.cqrs.postgres.query.persistencia.entidades.Conductor;
import org.cqrs.postgres.query.persistencia.repositorio.RepositorioCondutores;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioConductorQuery {
    private ModelMapper modelMapper = new ModelMapper();
    private RepositorioCondutores repositorioCondutores;

    public ServicioConductorQuery(RepositorioCondutores repositorioCondutores){
        this.repositorioCondutores = repositorioCondutores;
    }

    public List<ConductorDto> obtenerTodos(){
        TypeToken<List<Conductor>> typeToken = new TypeToken<>(){};
        return modelMapper.map(repositorioCondutores.obtenerTodos(), typeToken.getType());
    }

    public Optional<ConductorDto> obtenerPorPk(int pkConductor){
        return Optional.ofNullable(modelMapper.map(repositorioCondutores.obtenerConductor(pkConductor).orElse(null), ConductorDto.class));
    }

    public ConductorDto crear (ConductorDto conductorDto){
        if (conductorDto.getId() == null){
            Conductor conductor = repositorioCondutores.crear(modelMapper.map(conductorDto, Conductor.class));
            return modelMapper.map(conductor, ConductorDto.class);
        }else{
            Conductor conductor = repositorioCondutores.crear(modelMapper.map(conductorDto, Conductor.class));
            return modelMapper.map(conductor, ConductorDto.class);
        }
    }

    public ConductorDto actualizar(ConductorDto conductorDto){
        if (conductorDto.getId() != null){
            Optional<ConductorDto> nuevoConductor = obtenerPorPk(conductorDto.getId());

            if(nuevoConductor.isPresent()){
                if(conductorDto.getNombre() != null) nuevoConductor.get().setNombre(conductorDto.getNombre());
                if(conductorDto.getVehiculo() != null) nuevoConductor.get().setVehiculo(conductorDto.getVehiculo());
                if(conductorDto.getZona() != null) nuevoConductor.get().setZona(conductorDto.getZona());
                if(conductorDto.getDisponibilidad() != null) nuevoConductor.get().setDisponibilidad(conductorDto.getDisponibilidad());
                if(conductorDto.getMensaje() != null) nuevoConductor.get().setMensaje(conductorDto.getMensaje());

                Conductor conductor = repositorioCondutores.actualizar(modelMapper.map(nuevoConductor.get(), Conductor.class));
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

    @RabbitListener(queues = "luxury-cqrs-conductor")
    public void RecibirMensaje(String mensajeJson) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            ConductorEvento conductorEvento = mapper.readValue(mensajeJson, ConductorEvento.class);
            ConductorDto conductorDto = conductorEvento.getConductorDto();

            switch (conductorEvento.getTipoEvento()){
                case "CrearConductor":
                    crear(conductorDto);
                case "ActualizarConductor":
                    actualizar(conductorDto);
                default:
                    JOptionPane.showMessageDialog(null, "No se tiene ese tipo de evento para el conductor");
            }
        } catch (Exception e) {
            //
        }
    }
}
