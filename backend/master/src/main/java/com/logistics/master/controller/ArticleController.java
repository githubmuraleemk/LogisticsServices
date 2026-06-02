package com.logistics.master.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.logistics.master.dto.request.ArticleRequestDTO;
import com.logistics.master.dto.response.ArticleResponseDTO;
import com.logistics.master.service.ArticleService;

@RestController
@RequestMapping("/api/v1/master/articles")
@CrossOrigin
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {
        this.service = service;
    }

    @PostMapping
    public ArticleResponseDTO create(@Valid @RequestBody ArticleRequestDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public ArticleResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<ArticleResponseDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public ArticleResponseDTO update(@PathVariable Long id,
                                    @Valid @RequestBody ArticleRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
