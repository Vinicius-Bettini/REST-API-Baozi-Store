package br.com.baozistore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
// Entidade persistida que representa um produto da loja.
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @Column(nullable = false)
    @NotBlank
    private String nome;

    // O preço deve ser informado e possuir valor decimal mínimo de 0,01.
    @Column(nullable = false, precision = 10, scale = 2)
    @NotNull
    @DecimalMin("0.01")
    private BigDecimal preco;

    // A disponibilidade do produto é obrigatória.
    @Column(nullable = false)
    @NotNull
    // "True" indica que o produto está disponível.
    // "False" indica que está indisponível.
    private Boolean estoque;

    // Construtor padrão necessário para a criação de instâncias da entidade Produto pelo JPA.
    public Produto() {
    }

    // Retorna o identificador único do produto.
    public Long getId() {
        return id;
    }

    // Retorna o nome cadastrado do produto.
    public String getNome() {
        return nome;
    }

    // Atualiza o nome cadastrado do produto.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Retorna o preço cadastrado do produto.
    public BigDecimal getPreco() {
        return preco;
    }

    // Atualiza o preço cadastrado do produto.
    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    // Retorna a disponibilidade atual do produto.
    public Boolean getEstoque() {
        return estoque;
    }

    // Atualiza a disponibilidade do produto.
    public void setEstoque(Boolean estoque) {
        this.estoque = estoque;
    }
}
