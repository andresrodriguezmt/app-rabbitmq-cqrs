package org.cqrs.postgres.command.persistencia.repositorio.crud;

import org.cqrs.postgres.command.persistencia.entidades.Conductor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CrudConductores extends JpaRepository<Conductor, Integer> {

}
