package org.cqrs.postgres.command.persistencia.repositorio.crud;

import org.cqrs.postgres.command.persistencia.entidades.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrudCliente extends JpaRepository<Cliente, Integer> {

}
