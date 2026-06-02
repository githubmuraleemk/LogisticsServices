package com.logistics.master.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.logistics.master.dto.request.ArticleRequestDTO;
import com.logistics.master.dto.response.ArticleResponseDTO;
import com.logistics.master.entity.Article;
import com.logistics.master.exception.ResourceNotFoundException;
import com.logistics.master.mapper.ArticleMapper;
import com.logistics.master.repository.ArticleRepository;
import com.logistics.master.service.ArticleService;

@Service
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository repo;

    public ArticleServiceImpl(ArticleRepository repo) {
        this.repo = repo;
    }

    @Override
    public ArticleResponseDTO create(ArticleRequestDTO dto) {
        Article entity = ArticleMapper.toEntity(dto);
        return ArticleMapper.toDTO(repo.save(entity));
    }

    @Override
    public ArticleResponseDTO getById(Long id) {
        Article entity = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found"));
        return ArticleMapper.toDTO(entity);
    }

    @Override
    public List<ArticleResponseDTO> getAll() {
        return repo.findAll()
                .stream()
                .map(ArticleMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ArticleResponseDTO update(Long id, ArticleRequestDTO dto) {
        Article entity = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found"));

        entity.setArticleName(dto.getArticleName());
        entity.setDescription(dto.getDescription());

        return ArticleMapper.toDTO(repo.save(entity));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
