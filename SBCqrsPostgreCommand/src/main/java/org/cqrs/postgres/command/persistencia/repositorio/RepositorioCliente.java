package org.cqrs.postgres.command.persistencia.repositorio;

import org.cqrs.postgres.command.persistencia.entidades.Cliente;
import org.cqrs.postgres.command.persistencia.repositorio.crud.CrudCliente;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class RepositorioCliente {

    private final CrudCliente crudCliente;

    public RepositorioCliente(CrudCliente crudCliente){
        this.crudCliente = crudCliente;
    }

    public Cliente crear (Cliente cliente){
        return crudCliente.save(cliente);
    }

    public Cliente actualizar(Cliente cliente){
        return crudCliente.save(cliente);
    }
    public Optional<Cliente> obtenerPorPk(int pkCliente){
        return crudCliente.findById(pkCliente);
    }
}
