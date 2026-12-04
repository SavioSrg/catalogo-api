package com.savio.catalogo_api.dto;

import com.savio.catalogo_api.entity.CategoriaEntity;

public record CategoriaResponse(
        long id,
        String nome
) {

    public static  CategoriaResponse from(CategoriaEntity entity) {
        return new CategoriaResponse(
                entity.getId(),
                entity.getNome()
        );
    }
}
