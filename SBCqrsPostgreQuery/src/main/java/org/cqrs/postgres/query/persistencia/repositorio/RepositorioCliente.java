package org.cqrs.postgres.query.persistencia.repositorio;

import org.cqrs.postgres.query.persistencia.entidades.Cliente;
import org.cqrs.postgres.query.persistencia.repositorio.crud.CrudCliente;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RepositorioCliente {

    private final CrudCliente crudCliente;

    public RepositorioCliente(CrudCliente crudCliente){
        this.crudCliente = crudCliente;
    }

    public List<Cliente> obtenerTodos(){
        return crudCliente.findAll();
    }

    public Optional<Cliente> obtenerPorPk(int pkCliente){
        return crudCliente.findById(pkCliente);
    }

    public Cliente crear(Cliente cliente){
        return crudCliente.save(cliente);
    }

    public Cliente actualizar(Cliente cliente){
        return crudCliente.save(cliente);
    }
}
