package com.savio.catalogo_api.service;

import com.savio.catalogo_api.dto.CategoriaRequest;
import com.savio.catalogo_api.dto.CategoriaResponse;
import com.savio.catalogo_api.entity.CategoriaEntity;
import com.savio.catalogo_api.exception.ResourceNotFoundException;
import com.savio.catalogo_api.repository.CategoriaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaResponse buscarPorId(long id) {
        CategoriaEntity categoriaEntity = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada: id " + id));

        return CategoriaResponse.from(categoriaEntity);
    }

    public Page<CategoriaResponse> listar(Pageable pageable) {
        Page<CategoriaEntity> pagina = categoriaRepository.findAll(pageable);
        return pagina.map(CategoriaResponse::from);
    }

    @Transactional
    public CategoriaResponse criar(CategoriaRequest request) {
        CategoriaEntity salvo = categoriaRepository.save(request.toEntity());
        return CategoriaResponse.from(salvo);
    }


}
