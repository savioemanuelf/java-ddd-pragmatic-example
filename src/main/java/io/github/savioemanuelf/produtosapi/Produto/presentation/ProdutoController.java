package io.github.savioemanuelf.produtosapi.Produto.presentation;

import io.github.savioemanuelf.produtosapi.Produto.application.ProdutoService;
import io.github.savioemanuelf.produtosapi.Produto.domain.Produto;
import io.github.savioemanuelf.produtosapi.Produto.presentation.dto.CriarProdutoRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> criarProduto(@RequestBody @Valid CriarProdutoRequest dto) {
        return ResponseEntity.ok(produtoService.criarProduto(dto));
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listarProdutos() {
        return ResponseEntity.ok(produtoService.listarProdutos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> obterProdutoPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(produtoService.obterProdutoPorId(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(@PathVariable UUID id,
                                                    @RequestBody @Valid CriarProdutoRequest dto) {
        return ResponseEntity.ok(produtoService.atualizarProduto(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable UUID id) {
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }
}
