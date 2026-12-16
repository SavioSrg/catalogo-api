package com.savio.catalogo_api.dto;

import com.savio.catalogo_api.entity.CategoriaEntity;
import com.savio.catalogo_api.entity.ProdutoEntity;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProdutoRequest(
        @NotBlank @Size(max = 150) String nome,
        @NotBlank @Size(max = 50) String sku,
        @Size(max = 180) String descricao,
        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal preco,
        @NotNull @Positive Long categoriaId
) {

    public ProdutoEntity toEntity(CategoriaEntity categoria) {
        ProdutoEntity produto = new ProdutoEntity();
        produto.setNome(this.nome);
        produto.setSku(this.sku);
        produto.setDescricao(this.descricao);
        produto.setPreco(this.preco);
        produto.setAtivo(true);
        produto.setCategoria(categoria);

        return produto;
    }
}
