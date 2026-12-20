package com.example.bookstore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Du lieu client gui len khi them / sua sach */
public class BookRequest {

    @NotBlank(message = "Tieu de sach khong duoc de trong")
    @Size(max = 200)
    private String title;

    @NotNull(message = "author_id khong duoc de trong")
    private Long authorId;

    @NotNull(message = "category_id khong duoc de trong")
    private Long categoryId;

    @NotNull(message = "So luong khong duoc de trong")
    @Min(value = 0, message = "So luong phai >= 0")
    private Integer quantity;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
