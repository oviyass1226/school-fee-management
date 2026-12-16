package com.school.backend.dto;

public class FeeCategoryResponse {

    private Integer feeCategoryId;
    private String categoryName;
    private String description;

    public FeeCategoryResponse() {
    }

    public FeeCategoryResponse(
            Integer feeCategoryId,
            String categoryName,
            String description) {

        this.feeCategoryId = feeCategoryId;
        this.categoryName = categoryName;
        this.description = description;
    }

    public Integer getFeeCategoryId() {
        return feeCategoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getDescription() {
        return description;
    }
}