package com.savio.catalogo_api.repository;

import com.savio.catalogo_api.entity.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, Long> {

}
