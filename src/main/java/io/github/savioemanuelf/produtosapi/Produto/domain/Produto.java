package io.github.savioemanuelf.produtosapi.Produto.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;


@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, updatable = false)
    private UUID id;
    @Column(nullable = false)
    private String nome;

    private String descricao;
    @Column(nullable = false)
    private BigDecimal preco;

    public Produto(String nome, String descricao, BigDecimal preco) {
        if(nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório");
        }

        if(preco == null ||
           preco.compareTo(BigDecimal.ZERO) < 0 ||
           preco.compareTo(new BigDecimal("1000000.00")) > 0) {
            throw new IllegalArgumentException("O preço do produto é obrigatório e deve estar entre R$0,00 e R$1.000.000,00");
        }

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    public Produto() {}

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void atualizarNome(String novoNome) {
        if(novoNome == null || novoNome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório");
        }
        this.nome = novoNome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String novaDescricao) {
        this.descricao = novaDescricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void atualizarPreco(BigDecimal novoPreco) {
        if(novoPreco == null ||
           novoPreco.compareTo(BigDecimal.ZERO) < 0 ||
           novoPreco.compareTo(new BigDecimal("1000000.00")) > 0) {
            throw new IllegalArgumentException("O preço deve ser informado e deve estar entre R$0,00 e R$1.000.000,00");
        }
        this.preco = novoPreco;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", preco=" + preco +
                '}';
    }
}

