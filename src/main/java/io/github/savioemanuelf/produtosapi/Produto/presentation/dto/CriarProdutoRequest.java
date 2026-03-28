package io.github.savioemanuelf.produtosapi.Produto.presentation.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record CriarProdutoRequest(
    @NotBlank
    String nome,

    String descricao,

    @DecimalMax(value = "1000000.00", message = "Preço deve ser menor ou igual a R$ 1.000.000,00")
    @DecimalMin(value = "0.0", message = "Preço deve ser maior ou igual a R$ 0,00")
    BigDecimal preco
) {}
