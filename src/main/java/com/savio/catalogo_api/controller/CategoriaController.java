package com.savio.catalogo_api.controller;

import com.savio.catalogo_api.dto.CategoriaRequest;
import com.savio.catalogo_api.dto.CategoriaResponse;
import com.savio.catalogo_api.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/{id}")
    public CategoriaResponse buscarCategoria(@PathVariable long id) {
        return categoriaService.buscarPorId(id);
    }

    @GetMapping
    public PagedModel<CategoriaResponse> listar(Pageable pageable) {
        return new PagedModel<>(categoriaService.listar(pageable));
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> criar(@Valid @RequestBody CategoriaRequest request) {
        CategoriaResponse criado = categoriaService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criado.id())
                .toUri();

        return ResponseEntity.created(location).body(criado);
    }

    @PutMapping("/{id}")
    public CategoriaResponse atualizar(@PathVariable long id, @Valid @RequestBody CategoriaRequest request) {
        return categoriaService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable long id) {
        categoriaService.remover(id);
    }

}
