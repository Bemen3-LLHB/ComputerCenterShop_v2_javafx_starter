package model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

// TODO RA3-ISSUE-05: completar @Entity, @Table i mapatge de l'historial.
public class ProductHistory {
	// TODO RA3-ISSUE-05: indicar @Id i estrategia de generacio.
	private int id;
	// TODO RA3-ISSUE-05: mapar la relacio amb Product.
	private Product product;
	// TODO RA3-ISSUE-05: mapar accio realitzada.
	private String action;
	// TODO RA3-ISSUE-05: mapar quantitat modificada.
	private int quantity;
	// TODO RA3-ISSUE-05: mapar data de creacio.
	private LocalDateTime createdAt;

	public ProductHistory() {
		super();
	}

	public ProductHistory(Product product, String action, int quantity) {
		super();
		this.product = product;
		this.action = action;
		this.quantity = quantity;
		this.createdAt = LocalDateTime.now();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}
