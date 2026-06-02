package com.logistics.master.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.logistics.master.entity.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}
