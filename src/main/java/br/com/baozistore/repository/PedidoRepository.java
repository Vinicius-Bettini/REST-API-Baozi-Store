package br.com.baozistore.repository;

import br.com.baozistore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

// A interface PedidoRepository estende JpaRepository, fornecendo operações de persistência padrão para a entidade Pedido.
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Métodos personalizados para verificar a existência de pedidos associados a um cliente ou produto específico.
    boolean existsByCliente_Id(Long clienteId);
    boolean existsByProduto_Id(Long produtoId);
}
