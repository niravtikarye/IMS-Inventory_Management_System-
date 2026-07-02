package com.IMS.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "STOCK_MANAGEMENT")
public class StockPO {
	
	@Id
	@Column(name ="SR_NO")
	private Integer srNo;
	
	@Column(name="PRODUCT_ID")
	private Integer productId;

	@Column(name = "COLOR_ID")
	private Integer colorId;
	
	@Column(name = "QUANTITY")
	private Integer quantity;

	public Integer getSrNo() {
		return srNo;
	}
	
	public StockPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public StockPO(Integer srNo, Integer productId, Integer colorId, Integer quantity) {
		super();
		this.srNo = srNo;
		this.productId = productId;
		this.colorId = colorId;
		this.quantity = quantity;
	}



	public void setSrNo(Integer srNo) {
		this.srNo = srNo;
	}

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public Integer getColorId() {
		return colorId;
	}

	public void setColorId(Integer colorId) {
		this.colorId = colorId;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
}
