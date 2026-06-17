package com.bookstore.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Book_Details")
public class BookEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(name="Tittle")
	private String tittle;
	@Column(name="Author")
	private String author;
	@Column(name="Genre")
	private String genre;
	@Column(name="ISBN")
	private double isbn;
	@Column(name="Price")
	private int price;
	@Column(name="Description")
	private String description;
	@Column(name="StockQuantity")
	private int stockquantity;
	@Column(name="ImageURL")
	private String imageurl;
	public BookEntity() {
	
	}
	public BookEntity(String tittle, String author, String genre, double isbn, int price, String description,
			int stockquantity, String imageurl) {
	
		this.tittle = tittle;
		this.author = author;
		this.genre = genre;
		this.isbn = isbn;
		this.price = price;
		this.description = description;
		this.stockquantity = stockquantity;
		this.imageurl = imageurl;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTittle() {
		return tittle;
	}
	public void setTittle(String tittle) {
		this.tittle = tittle;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public double getIsbn() {
		return isbn;
	}
	public void setIsbn(double isbn) {
		this.isbn = isbn;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getStockquantity() {
		return stockquantity;
	}
	public void setStockquantity(int stockquantity) {
		this.stockquantity = stockquantity;
	}
	public String getImageurl() {
		return imageurl;
	}
	public void setImageurl(String imageurl) {
		this.imageurl = imageurl;
	}
	
	
	

}
