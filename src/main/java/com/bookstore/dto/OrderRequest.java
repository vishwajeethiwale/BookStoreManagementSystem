package com.bookstore.dto;

import java.util.List;

public class OrderRequest {

    private List<OrderItemRequest> books;

    public List<OrderItemRequest> getBooks() {
        return books;
    }

    public void setBooks(
            List<OrderItemRequest> books) {
        this.books = books;
    }
}