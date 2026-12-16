package com.app.listings.web.dto;

import com.app.listings.domain.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ListingRequestDto {

    @NotBlank
    @Size(max = 120)
    private String title;

    @Size(max = 2000)
    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    private Category category;

    private Boolean active;

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    public Boolean getActive() {
        return active;
    }

    public ListingRequestDto withTitle(String title) {
        this.title = title;
        return this;
    }

    public ListingRequestDto withDescription(String description) {
        this.description = description;
        return this;
    }

    public ListingRequestDto withPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public ListingRequestDto withCategory(Category category) {
        this.category = category;
        return this;
    }

    public ListingRequestDto withActive(Boolean active) {
        this.active = active;
        return this;
    }
}