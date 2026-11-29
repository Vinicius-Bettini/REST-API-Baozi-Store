package br.com.baozistore.controller;

import br.com.baozistore.model.Pedido;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import br.com.baozistore.repository.ProdutoRepository;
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
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/pedidos")
// Camada HTTP responsável pelas operações de pedidos.
public class PedidoController {

    // Classes internas para representar os dados de requisição e resposta de pedidos.
    public record PedidoRequest(
            @NotNull @Positive Long clienteId,
            @NotNull @Positive Long produtoId,
            @NotNull @Min(1) Integer quantidade
    ) {
    }
    public record PedidoResponse(
            Long id,
            Long clienteId,
            Long produtoId,
            Integer quantidade
    ) {
        public static PedidoResponse from(Pedido pedido) {
            return new PedidoResponse(
                    pedido.getId(),
                    pedido.getCliente().getId(),
                    pedido.getProduto().getId(),
                    pedido.getQuantidade()
            );
        }
    }

    // Declaração de dependências do controlador, que são injetadas através do construtor.
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    // O construtor do controlador recebe as dependências como parâmetros e as atribui aos campos correspondentes.
    public PedidoController(PedidoRepository pedidoRepository,
                            ClienteRepository clienteRepository,
                            ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    // Define o endpoint para criar um novo pedido por meio da requisição HTTP POST "/pedidos".
    @PostMapping
    public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody PedidoRequest dados) {
        Pedido pedido = preencher(new Pedido(), dados);
        Pedido salvo = pedidoRepository.save(pedido);
            // A resposta reduz o pedido ao conjunto de dados necessário ao cliente da API.
        return ResponseEntity.created(URI.create("/pedidos/" + salvo.getId()))
                .body(PedidoResponse.from(salvo));
    }

    // Define o endpoint para listar todos os pedidos por meio da requisição HTTP GET "/pedidos".
    @GetMapping
    public List<PedidoResponse> listar() {
        return pedidoRepository.findAll(Sort.by("id"))
                .stream().map(PedidoResponse::from).toList();
    }

    // Define o endpoint para buscar um pedido por ID por meio da requisição HTTP GET "/pedidos/{id}".
    @GetMapping("/{id}")
    public PedidoResponse buscarPorId(@PathVariable Long id) {
        return PedidoResponse.from(encontrar(id));
    }

    // Define o endpoint para atualizar um pedido existente por meio da requisição HTTP PUT "/pedidos/{id}".
    @PutMapping("/{id}")
    public PedidoResponse atualizar(@PathVariable Long id, @Valid @RequestBody PedidoRequest dados) {
        Pedido pedido = preencher(encontrar(id), dados);
        return PedidoResponse.from(pedidoRepository.save(pedido));
    }

    // Define o endpoint para excluir um pedido existente por meio da requisição HTTP DELETE "/pedidos/{id}".
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Pedido pedido = encontrar(id);
        pedidoRepository.delete(pedido);
        return ResponseEntity.noContent().build();
    }

    // Método auxiliar para encontrar um pedido pelo id. Se o pedido não for encontrado, uma exceção ResponseStatusException é lançada com status 404 (Not Found).
    private Pedido encontrar(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    // Método auxiliar para preencher os dados de um pedido com base nos dados recebidos na requisição.
    private Pedido preencher(Pedido pedido, PedidoRequest dados) {
        pedido.setCliente(clienteRepository.findById(dados.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado")));
        pedido.setProduto(produtoRepository.findById(dados.produtoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado")));
        pedido.setQuantidade(dados.quantidade());
        return pedido;
    }
}
