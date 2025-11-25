package org.cqrs.postgres.query.persistencia.repositorio;

import org.cqrs.postgres.query.persistencia.entidades.Conductor;
import org.cqrs.postgres.query.persistencia.repositorio.crud.CrudConductores;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public class RepositorioCondutores {
    private final CrudConductores crudConductores;

    public RepositorioCondutores(CrudConductores crudConductores){
        this.crudConductores = crudConductores;
    }

    public List<Conductor> obtenerTodos(){
        return crudConductores.findAll();
    }
    public Optional<Conductor> obtenerConductor(int pkConductor){
        return crudConductores.findById(pkConductor);
    }
    public Conductor crear (Conductor conductor){
        return crudConductores.save(conductor);
    }
    public Conductor actualizar(Conductor conductor){
        return crudConductores.save(conductor);
    }
    public void eliminarConductor(Conductor conductor){
        crudConductores.delete(conductor);
    }
    public void eliminarTodos(){
        crudConductores.deleteAll();
    }
}
