package org.cqrs.postgres.query.persistencia.repositorio.crud;

import org.cqrs.postgres.query.persistencia.entidades.Asignacion;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CrudAsignacion extends MongoRepository<Asignacion, Integer> {
}
