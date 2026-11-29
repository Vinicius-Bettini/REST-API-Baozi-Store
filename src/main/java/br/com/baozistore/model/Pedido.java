package br.com.baozistore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "pedidos")
// Entidade persistida que relaciona um cliente a um produto e uma quantidade.
public class Pedido {

    // Definição dos campos da entidade Pedido, incluindo o identificador único, o cliente associado, o produto associado e a quantidade solicitada.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(nullable = false)
    @NotNull
    // A anotação @Min(1) é uma validação que garante que a quantidade seja no mínimo 1.
    @Min(1)
    private Integer quantidade;

    // Construtor padrão necessário para a criação de instâncias da entidade Pedido pelo JPA.
    public Pedido() {
    }

    // Retorna o identificador único do pedido.
    public Long getId() {
        return id;
    }

    // Retorna o cliente associado ao pedido.
    public Cliente getCliente() {
        return cliente;
    }

    // Associa um cliente ao pedido.
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    // Retorna o produto associado ao pedido.
    public Produto getProduto() {
        return produto;
    }

    // Associa um produto ao pedido.
    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    // Retorna a quantidade de produtos solicitada no pedido.
    public Integer getQuantidade() {
        return quantidade;
    }

    // Atualiza a quantidade de produtos solicitada no pedido.
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
