package com.logistics.master.service;

import java.util.List;
import com.logistics.master.dto.request.ArticleRequestDTO;
import com.logistics.master.dto.response.ArticleResponseDTO;

public interface ArticleService {

    ArticleResponseDTO create(ArticleRequestDTO dto);

    ArticleResponseDTO getById(Long id);

    List<ArticleResponseDTO> getAll();

    ArticleResponseDTO update(Long id, ArticleRequestDTO dto);

    void delete(Long id);
}
