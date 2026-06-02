package com.logistics.master.dto.response;

public class ArticleResponseDTO {

    private Long articleId;
    private String articleName;
    private String description;

    // Getters & Setters
    public ArticleResponseDTO() {}

	public Long getArticleId() {
		return articleId;
	}

	public void setArticleId(Long articleId) {
		this.articleId = articleId;
	}

	public String getArticleName() {
		return articleName;
	}

	public void setArticleName(String articleName) {
		this.articleName = articleName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
    
    
}
