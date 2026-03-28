package io.github.savioemanuelf.produtosapi.Produto.application;

import io.github.savioemanuelf.produtosapi.Produto.domain.Produto;
import io.github.savioemanuelf.produtosapi.Produto.infrastructure.ProdutoRepository;
import io.github.savioemanuelf.produtosapi.Produto.presentation.dto.CriarProdutoRequest;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto criarProduto(CriarProdutoRequest dto) {
        Produto produto = new Produto(
                dto.nome(),
                dto.descricao(),
                dto.preco()
        );
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public void deletarProduto(UUID id) {
        if (!produtoRepository.existsById(id)) {
            throw new IllegalStateException("Produto com ID " + id + " não encontrado");
        }
        produtoRepository.deleteById(id);
    }

    public Produto obterProdutoPorId(UUID id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Produto com ID " + id + " não encontrado"));
    }

    public Produto atualizarProduto(UUID id, CriarProdutoRequest dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Produto com ID " + id + " não encontrado"));

        produto.atualizarNome(dto.nome());
        produto.setDescricao(dto.descricao());
        produto.atualizarPreco(dto.preco());

        return produtoRepository.save(produto);
    }
}
