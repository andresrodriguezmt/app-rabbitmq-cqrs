package org.cqrs.postgres.query.persistencia.repositorio.crud;

import org.cqrs.postgres.query.persistencia.entidades.Conductor;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface CrudConductores extends MongoRepository<Conductor, Integer> {

}
