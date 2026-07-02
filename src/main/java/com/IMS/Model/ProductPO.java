package com.IMS.Model;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity(name="PRODUCT_MST")
public class ProductPO {

	@Id
	@Column(name = "PRODUCT_ID")
	private Integer productId;
	
	@Column(name = "PRODUCT_NAME")
	private String productName;
	
	@Column(name = "SALES_PRICE")
	private Integer salesPrice;
	
	@Column(name = "PURCHASE_PRICE")
	private Integer purchasePrice;
	
	@Column(name = "CATEGORY_ID")
	private Integer categoryId;
	
	@Column(name = "HSN_CODE")
	private Integer hsnCode;
	
	@Lob
	@Column (name = "IMAGE")
	private byte[] image;

	
	
	
	public ProductPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ProductPO(Integer productId, String productName, Integer salesPrice, Integer purchasePrice,
			Integer categoryId, Integer hsnCode, byte[] image) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.salesPrice = salesPrice;
		this.purchasePrice = purchasePrice;
		this.categoryId = categoryId;
		this.hsnCode = hsnCode;
		this.image = image;
	}

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Integer getSalesPrice() {
		return salesPrice;
	}

	public void setSalesPrice(Integer salesPrice) {
		this.salesPrice = salesPrice;
	}

	public Integer getPurchasePrice() {
		return purchasePrice;
	}

	public void setPurchasePrice(Integer purchasePrice) {
		this.purchasePrice = purchasePrice;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public Integer getHsnCode() {
		return hsnCode;
	}

	public void setHsnCode(Integer hsnCode) {
		this.hsnCode = hsnCode;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}
	
	
}
