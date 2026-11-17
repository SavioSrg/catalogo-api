package com.savio.catalogo_api.dto;

import com.savio.catalogo_api.entity.CategoriaEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(
        @NotBlank @Size(max = 100) String nome
) {

    public CategoriaEntity toEntity() {
        CategoriaEntity categoria = new CategoriaEntity();

        categoria.setNome(nome);
        return categoria;
    }
}
