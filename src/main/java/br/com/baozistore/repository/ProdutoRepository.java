package br.com.baozistore.repository;

import br.com.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

// A interface ProdutoRepository estende JpaRepository, fornecendo operações de persistência padrão para a entidade Produto.
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
