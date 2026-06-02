package com.logistics.master.dto.request;

import jakarta.validation.constraints.*;

public class ArticleRequestDTO {

    @NotBlank(message = "Article name is required")
    @Size(max = 100)
    private String articleName;

    private String description;

    // Getters & Setters
    
    public ArticleRequestDTO() {}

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
