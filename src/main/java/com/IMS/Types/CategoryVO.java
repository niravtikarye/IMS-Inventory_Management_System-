package com.IMS.Types;



public class CategoryVO {

	private Integer categoryId;
	private String categoryName;
	
	
	public CategoryVO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CategoryVO(Integer categoryId, String categoryName) {
		super();
		this.categoryId = categoryId;
		this.categoryName = categoryName;
	}
	
	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	
	
}
