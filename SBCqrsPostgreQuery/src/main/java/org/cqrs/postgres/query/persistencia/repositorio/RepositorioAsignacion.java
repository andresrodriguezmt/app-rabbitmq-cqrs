package org.cqrs.postgres.query.persistencia.repositorio;

import org.cqrs.postgres.query.persistencia.entidades.Asignacion;
import org.cqrs.postgres.query.persistencia.repositorio.crud.CrudAsignacion;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RepositorioAsignacion {

    private final CrudAsignacion crudAsignacion;

    public RepositorioAsignacion(CrudAsignacion crudAsignacion){
        this.crudAsignacion = crudAsignacion;
    }

    public List<Asignacion> obtenerTodos(){
        return crudAsignacion.findAll();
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
