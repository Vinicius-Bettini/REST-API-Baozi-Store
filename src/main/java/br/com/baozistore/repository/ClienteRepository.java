package br.com.baozistore.repository;

import br.com.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

// A interface ClienteRepository estende JpaRepository, fornecendo operações de persistência padrão para a entidade Cliente.
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
