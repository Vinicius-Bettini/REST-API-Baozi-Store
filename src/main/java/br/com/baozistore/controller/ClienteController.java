package br.com.baozistore.controller;

import br.com.baozistore.model.Cliente;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

// A anotação @RestController indica que a classe é um controlador REST, responsável por lidar com requisições HTTP e retornar respostas no formato JSON ou XML.
// A anotação @RequestMapping("/clientes") define o caminho base para todas as rotas do controlador, neste caso, "/clientes".
@RestController
@RequestMapping("/clientes")
// Camada HTTP responsável pelas operações de clientes.
public class ClienteController {

    // Declaração de dependências do controlador, que são injetadas através do construtor.
    // O ClienteRepository é usado para acessar os dados dos clientes no banco de dados.
    // O PedidoRepository é usado para verificar se existem pedidos associados a um cliente antes de permitir sua exclusão.
    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;

    // Construtor do controlador, que recebe as dependências como parâmetros e as atribui aos campos correspondentes.
    public ClienteController(ClienteRepository clienteRepository, PedidoRepository pedidoRepository) {
        this.clienteRepository = clienteRepository;
        this.pedidoRepository = pedidoRepository;
    }

    // A anotação @PostMapping indica que o método criar será chamado quando uma requisição HTTP POST for feita para a rota "/clientes".
    // O método criar recebe uma requisição POST com os dados de um novo cliente, valida os dados e cria um novo registro no banco de dados.
    // Ele retorna uma resposta HTTP com status 201 (Created) e o cabeçalho Location.
    @PostMapping
    public ResponseEntity<Cliente> criar(@Valid @RequestBody Cliente dados) {
        Cliente salvo = clienteRepository.save(dados);
        return ResponseEntity.created(URI.create("/clientes/" + salvo.getId())).body(salvo);
    }

    // A anotação @GetMapping indica que o método listar será chamado quando uma requisição HTTP GET for feita para a rota "/clientes".
    // O método listar retorna uma lista de todos os clientes cadastrados no banco de dados,
    // ordenados pelo campo "id". A resposta é retornada no formato JSON.
    @GetMapping
    public List<Cliente> listar() {
        return clienteRepository.findAll(Sort.by("id"));
    }

    // A anotação @GetMapping("/{id}") indica que o método buscarPorId será chamado quando uma requisição HTTP GET for feita para a rota "/clientes/{id}".
    // O método buscarPorId recebe um parâmetro de caminho "id" e retorna os dados do cliente correspondente a esse id.
    // Se o cliente não for encontrado, uma exceção ResponseStatusException é lançada com status 404 (Not Found).
    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable Long id) {
        return encontrar(id);
    }

    // A anotação @PutMapping("/{id}") indica que o método atualizar será chamado quando uma requisição HTTP PUT for feita para a rota "/clientes/{id}".
    // O método atualizar recebe um parâmetro de caminho "id" e os dados atualizados do cliente no corpo da requisição.
    // Ele atualiza os dados do cliente correspondente a esse id e salva as alterações no banco de dados. A resposta é retornada no formato JSON.
    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable Long id, @Valid @RequestBody Cliente dados) {
        Cliente cliente = encontrar(id);
        cliente.setNome(dados.getNome());
        cliente.setClienteDesde(dados.getClienteDesde());
        return clienteRepository.save(cliente);
    }

    // A anotação @DeleteMapping("/{id}") indica que o método excluir será chamado quando uma requisição HTTP DELETE for feita para a rota "/clientes/{id}".
    // O método excluir recebe um parâmetro de caminho "id" e remove o cliente correspondente a esse id do banco de dados.
    // Antes de excluir, ele verifica se existem pedidos associados a esse cliente e, se houver, uma exceção ResponseStatusException é lançada com status 409 (Conflict)
    // e uma mensagem informando que os pedidos devem ser excluídos primeiro.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Cliente cliente = encontrar(id);
        // Verifica se há pedidos associados ao cliente antes de permitir a exclusão.
        if (pedidoRepository.existsByCliente_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Exclua os pedidos do cliente antes de remover seu cadastro");
        }
        clienteRepository.delete(cliente);
        return ResponseEntity.noContent().build();
    }

    // Método auxiliar para encontrar um cliente pelo id. Se o cliente não for encontrado, uma exceção ResponseStatusException é lançada com status 404 (Not Found).
    private Cliente encontrar(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
    }

}
