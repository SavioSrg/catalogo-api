package com.savio.catalogo_api.service;

import com.savio.catalogo_api.dto.CategoriaRequest;
import com.savio.catalogo_api.dto.CategoriaResponse;
import com.savio.catalogo_api.entity.CategoriaEntity;
import com.savio.catalogo_api.exception.ConflictException;
import com.savio.catalogo_api.exception.ResourceNotFoundException;
import com.savio.catalogo_api.repository.CategoriaRepository;
import com.savio.catalogo_api.repository.ProdutoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    private final ProdutoRepository produtoRepository;

    public CategoriaService(CategoriaRepository categoriaRepository, ProdutoRepository produtoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.produtoRepository = produtoRepository;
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
        if (categoriaRepository.existsByNome(request.nome())) {
            throw new ConflictException("Já existe uma categoria com o nome: " + request.nome());
        }

        CategoriaEntity salvo = categoriaRepository.save(request.toEntity());
        return CategoriaResponse.from(salvo);
    }

    @Transactional
    public CategoriaResponse atualizar(long id, CategoriaRequest request) {
        CategoriaEntity categoriaEntity = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada."));

        if (categoriaRepository.existsByNomeAndIdNot(request.nome(), id)) {
            throw new ConflictException("Já existe outra categoria com o nome informado: " + request.nome());
        }

        categoriaEntity.setNome(request.nome());
        return CategoriaResponse.from(categoriaEntity);
    }

    @Transactional
    public void deletar(long id) {
        CategoriaEntity categoriaEntity = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada."));

        if (produtoRepository.existsByCategoriaId(id)) {
            throw new ConflictException("Não é possivel remover categoria que possui produtos vinculados");
        }

        categoriaRepository.delete(categoriaEntity);
    }

}
