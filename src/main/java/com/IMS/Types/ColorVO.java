package com.IMS.Types;



public class ColorVO {

	private Integer colorId;
	private String colorName;
	
	
	public ColorVO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public ColorVO(Integer colorId, String colorName) {
		super();
		this.colorId = colorId;
		this.colorName = colorName;
	}
	
	public Integer getColorId() {
		return colorId;
	}
	public void setColorId(Integer colorId) {
		this.colorId = colorId;
	}
	public String getColorName() {
		return colorName;
	}
	public void setColorName(String colorName) {
		this.colorName = colorName;
	}
	
	
}
