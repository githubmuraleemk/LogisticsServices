package com.logistics.master.mapper;

import com.logistics.master.dto.request.ArticleRequestDTO;
import com.logistics.master.dto.response.ArticleResponseDTO;
import com.logistics.master.entity.Article;

public class ArticleMapper {

    public static Article toEntity(ArticleRequestDTO dto) {
        Article entity = new Article();
        entity.setArticleName(dto.getArticleName());
        entity.setDescription(dto.getDescription());
        return entity;
    }

    public static ArticleResponseDTO toDTO(Article entity) {
        ArticleResponseDTO dto = new ArticleResponseDTO();
        dto.setArticleId(entity.getArticleId());
        dto.setArticleName(entity.getArticleName());
        dto.setDescription(entity.getDescription());
        return dto;
    }
}
