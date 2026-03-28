package io.github.savioemanuelf.produtosapi.Produto.application;

import io.github.savioemanuelf.produtosapi.Produto.domain.Produto;
import io.github.savioemanuelf.produtosapi.Produto.infrastructure.ProdutoRepository;
import io.github.savioemanuelf.produtosapi.Produto.presentation.dto.CriarProdutoRequest;
import org.springframework.stereotype.Service;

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

}
