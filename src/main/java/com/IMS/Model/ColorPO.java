package com.IMS.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "COLOR_MST")
public class ColorPO {
	
	@Id
	@Column(name ="COLOR_ID")
	private Integer colorId;
	
	@Column(name="COLOR_NAME")
	private String colorName;

	
	
	public ColorPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ColorPO(Integer colorId, String colorName) {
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
