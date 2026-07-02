package com.IMS.Types;

public class StockVO {

	private Integer srNo;
	private Integer productId;
	private Integer colorId;
	private Integer quantity;
	
	public StockVO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public StockVO(Integer srNo, Integer productId, Integer colorId, Integer quantity) {
		super();
		this.srNo = srNo;
		this.productId = productId;
		this.colorId = colorId;
		this.quantity = quantity;
	}
	
	public Integer getSrNo() {
		return srNo;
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
