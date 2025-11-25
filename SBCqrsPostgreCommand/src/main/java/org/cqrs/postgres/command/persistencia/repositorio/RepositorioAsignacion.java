package org.cqrs.postgres.command.persistencia.repositorio;

import org.cqrs.postgres.command.persistencia.entidades.Asignacion;
import org.cqrs.postgres.command.persistencia.repositorio.crud.CrudAsignacion;
import org.springframework.stereotype.Repository;

import java.awt.geom.AffineTransform;
import java.util.Optional;

@Repository
public class RepositorioAsignacion {

    private final CrudAsignacion crudAsignacion;

    public RepositorioAsignacion(CrudAsignacion crudAsignacion){
        this.crudAsignacion = crudAsignacion;
    }

    public Optional<Asignacion> obtenerPorPk(int pkAsignacion){
        return crudAsignacion.findById(pkAsignacion);
    }

    public Asignacion crear(Asignacion asignacion){
        return crudAsignacion.save(asignacion);
    }

    public Asignacion actualizar(Asignacion asignacion){
        return crudAsignacion.save(asignacion);
    }

    public void eliminarTodos(){
         crudAsignacion.deleteAll();
    }

    public void eliminarAsignacion(Asignacion asignacion){
        crudAsignacion.delete(asignacion);
    }
}
