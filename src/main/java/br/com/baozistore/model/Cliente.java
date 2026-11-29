package br.com.baozistore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

// A anotação @Entity indica que a classe Cliente é uma entidade JPA, mapeada para uma tabela no banco de dados.
@Entity
// A anotação @Table(name = "clientes") especifica o nome da tabela no banco de dados que será usada para armazenar os registros de clientes.
@Table(name = "clientes")
// Entidade persistida que representa um cliente da loja.
public class Cliente {

    // A anotação @Id indica que o campo id é a chave primária da entidade Cliente.
    @Id
    // A anotação @GeneratedValue(strategy = GenerationType.IDENTITY) especifica que o valor do campo id será gerado automaticamente pelo banco de dados, usando a estratégia de identidade.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // A anotação @JsonProperty(access = JsonProperty.Access.READ_ONLY) indica que o campo id será apenas de leitura na serialização/deserialização JSON, ou seja,
    // não será possível definir o valor do id ao criar ou atualizar um cliente via API.
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    // A anotação @Column(nullable = false) indica que a coluna correspondente ao campo nome não pode ser nula no banco de dados.
    // A anotação @NotBlank é uma validação que garante que o campo nome não seja nulo, vazio ou contenha apenas espaços em branco.
    @Column(nullable = false)
    @NotBlank
    private String nome;

    @Column(name = "cliente_desde", nullable = false)
    // A anotação @NotNull é uma validação que garante que o campo clienteDesde não seja nulo.
    @NotNull
    private LocalDate clienteDesde;

    // Construtor padrão necessário para a criação de instâncias da entidade Cliente pelo JPA.
    public Cliente() {
    }

    // Retorna o identificador único do cliente.
    public Long getId() {
        return id;
    }

    // Retorna o nome cadastrado do cliente.
    public String getNome() {
        return nome;
    }

    // Atualiza o nome cadastrado do cliente.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Retorna a data desde a qual o cliente está cadastrado.
    public LocalDate getClienteDesde() {
        return clienteDesde;
    }

    // Atualiza a data desde a qual o cliente está cadastrado.
    public void setClienteDesde(LocalDate clienteDesde) {
        this.clienteDesde = clienteDesde;
    }
}
