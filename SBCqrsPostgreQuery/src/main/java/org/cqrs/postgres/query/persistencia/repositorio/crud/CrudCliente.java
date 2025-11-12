package org.cqrs.postgres.query.persistencia.repositorio.crud;

import org.cqrs.postgres.query.persistencia.entidades.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrudCliente extends JpaRepository<Cliente, Integer> {

}
