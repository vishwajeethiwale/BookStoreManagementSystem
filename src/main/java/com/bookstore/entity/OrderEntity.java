package com.bookstore.entity;

import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Order_details")
public class OrderEntity {
   
	 @Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private Long id;
	
	 @Column(name="Order_Date")
	 private LocalDateTime  orderDate;
	 
	 @Column(name="Total_Price")
	 private double totalPrice;
	 
	 @Enumerated(EnumType.STRING)
	 private OrderStatus orderStatus;
  
	 @Enumerated(EnumType.STRING)
	 private PaymentStatus paymentStatus;
	 
	  @ManyToOne
	    @JoinColumn(name = "user_id")
	  @JsonIgnoreProperties({"orders"})
	    private UserEntity user;

	  @OneToMany
	    (mappedBy="order",
	    cascade=CascadeType.ALL)
	  private List<OrderItem> items;
	  

	    public OrderEntity() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public LocalDateTime getOrderDate() {
	        return orderDate;
	    }

	    public void setOrderDate(LocalDateTime orderDate) {
	        this.orderDate = orderDate;
	    }

	    public double getTotalPrice() {
	        return totalPrice;
	    }

	    public void setTotalPrice(double totalPrice) {
	        this.totalPrice = totalPrice;
	    }

	    public OrderStatus getOrderStatus() {
	        return orderStatus;
	    }

	    public void setOrderStatus(
	            OrderStatus orderStatus) {
	        this.orderStatus = orderStatus;
	    }

	    public PaymentStatus getPaymentStatus() {
	        return paymentStatus;
	    }

	    public void setPaymentStatus(
	            PaymentStatus paymentStatus) {
	        this.paymentStatus = paymentStatus;
	    }

	    public UserEntity getUser() {
	        return user;
	    }

	    public void setUser(UserEntity user) {
	        this.user = user;
	    }

	    public List<OrderItem> getItems() {
	        return items;
	    }

	    public void setItems(
	            List<OrderItem> items) {
	        this.items = items;
	    }
	}
	  
	  	

