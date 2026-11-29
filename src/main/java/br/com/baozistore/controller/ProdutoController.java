package br.com.baozistore.controller;

import br.com.baozistore.model.Produto;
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

@RestController
@RequestMapping("/produtos")
// Camada HTTP responsável pelas operações de produtos.
public class ProdutoController {

    // Declaração de dependências do controlador, que são injetadas através do construtor.
    private final ProdutoRepository produtoRepository;
    private final PedidoRepository pedidoRepository;

    // O construtor do controlador recebe as dependências como parâmetros e as atribui aos campos correspondentes.
    public ProdutoController(ProdutoRepository produtoRepository, PedidoRepository pedidoRepository) {
        this.produtoRepository = produtoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    // Define o endpoint para criar um novo produto por meio da requisição HTTP POST "/produtos".
    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto dados) {
        Produto salvo = produtoRepository.save(dados);
        // O cabeçalho Location informa a URL do recurso criado.
        return ResponseEntity.created(URI.create("/produtos/" + salvo.getId())).body(salvo);
    }

    // Define o endpoint para listar todos os produtos por meio da requisição HTTP GET "/produtos".
    @GetMapping
    public List<Produto> listar() {
        return produtoRepository.findAll(Sort.by("id"));
    }

    // Define o endpoint para buscar um produto por ID por meio da requisição HTTP GET "/produtos/{id}".
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return encontrar(id);
    }

    // Define o endpoint para atualizar um produto existente por meio da requisição HTTP PUT "/produtos/{id}".
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @Valid @RequestBody Produto dados) {
        Produto produto = encontrar(id);
        produto.setNome(dados.getNome());
        produto.setPreco(dados.getPreco());
        produto.setEstoque(dados.getEstoque());
        return produtoRepository.save(produto);
    }

    // Define o endpoint para excluir um produto existente por meio da requisição HTTP DELETE "/produtos/{id}".
    // Antes de excluir, verifica se existem pedidos associados ao produto. Se houver, lança uma exceção com status 409 (Conflict).
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Produto produto = encontrar(id);
        if (pedidoRepository.existsByProduto_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Exclua os pedidos do produto antes de remover seu cadastro");
        }
        produtoRepository.delete(produto);
        return ResponseEntity.noContent().build();
    }

    // Método auxiliar para encontrar um produto pelo id. Se o produto não for encontrado, uma exceção ResponseStatusException é lançada com status 404 (Not Found).
    private Produto encontrar(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }

}
