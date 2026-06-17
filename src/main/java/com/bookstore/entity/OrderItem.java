package com.bookstore.entity;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

	@Entity
	@Table(name = "Order_Items")
	public class OrderItem {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private int quantity;

	    private double price;

	    @ManyToOne
	    @JoinColumn(name = "book_id")
	    private BookEntity book;

	    @ManyToOne
	    @JoinColumn(name = "order_id")
	    @JsonIgnore
	    private OrderEntity order;

	    public OrderItem() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public int getQuantity() {
	        return quantity;
	    }

	    public void setQuantity(
	            int quantity) {
	        this.quantity = quantity;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(
	            double price) {
	        this.price = price;
	    }

	    public BookEntity getBook() {
	        return book;
	    }

	    public void setBook(
	            BookEntity book) {
	        this.book = book;
	    }

	    public OrderEntity getOrder() {
	        return order;
	    }

	    public void setOrder(
	            OrderEntity order) {
	        this.order = order;
	    }
	}

