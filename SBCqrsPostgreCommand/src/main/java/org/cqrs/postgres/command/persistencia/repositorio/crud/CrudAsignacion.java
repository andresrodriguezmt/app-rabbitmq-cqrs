package org.cqrs.postgres.command.persistencia.repositorio.crud;

import org.cqrs.postgres.command.persistencia.entidades.Asignacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrudAsignacion extends JpaRepository<Asignacion, Integer> {
}
