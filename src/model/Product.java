package model;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PostLoad;
import javax.persistence.Table;
import javax.persistence.Transient;

// TODO RA3-ISSUE-04: completar @Entity, @Table i anotacions de mapatge ORM.
public class Product {
	// TODO RA3-ISSUE-04: indicar @Id i estrategia de generacio.
	private int id;
	// TODO RA3-ISSUE-04: mapar columna de nom.
    private String name;
	// TODO RA3-ISSUE-04: decidir si el preu public es persistent o transitori.
    private Amount publicPrice;
	// TODO RA3-ISSUE-04: mapar Amount com objecte valor incrustat.
    private Amount wholesalerPrice;
	// TODO RA3-ISSUE-04: mapar disponibilitat.
    private boolean available;
	// TODO RA3-ISSUE-04: mapar estoc.
    private int stock;
	// TODO RA3-ISSUE-04: aquest comptador no ha de persistir com a columna.
    private static int totalProducts;
    
    public final static double EXPIRATION_RATE=0.60;

	public Product() {
		super();
	}
    
	public Product(String name, Amount wholesalerPrice, boolean available, int stock) {
		super();
		this.name = name;
		this.wholesalerPrice = wholesalerPrice;
		refreshPublicPrice();
		this.available = available;
		this.stock = stock;
		totalProducts++;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	public Amount getPublicPrice() {
		return publicPrice;
	}

	public void setPublicPrice(Amount publicPrice) {
		this.publicPrice = publicPrice;
	}

	public Amount getWholesalerPrice() {
		return wholesalerPrice;
	}

	public void setWholesalerPrice(Amount wholesalerPrice) {
		this.wholesalerPrice = wholesalerPrice;
		refreshPublicPrice();
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public static int getTotalProducts() {
		return totalProducts;
	}

	public static void setTotalProducts(int totalProducts) {
		Product.totalProducts = totalProducts;
	}
	
	public void expire() {
		this.publicPrice.setValue(this.getPublicPrice().getValue()*EXPIRATION_RATE); ;
	}

	@PostLoad
	private void refreshPublicPrice() {
		if (wholesalerPrice != null) {
			this.publicPrice = new Amount(wholesalerPrice.getValue() * 2);
		}
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", publicPrice=" + publicPrice + ", wholesalerPrice=" + wholesalerPrice
				+ ", available=" + available + ", stock=" + stock + "]";
	}

	
	
	
	
	

    

    
}
