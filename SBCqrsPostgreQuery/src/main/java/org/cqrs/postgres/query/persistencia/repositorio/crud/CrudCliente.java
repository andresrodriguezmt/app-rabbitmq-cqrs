package org.cqrs.postgres.query.persistencia.repositorio.crud;

import org.cqrs.postgres.query.persistencia.entidades.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CrudCliente extends MongoRepository<Cliente, Integer> {

}
