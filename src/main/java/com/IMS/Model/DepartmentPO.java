package com.IMS.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "DEPARTMENT_MST")
public class DepartmentPO {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	@Column(name = "DEPARTMENT_ID")
	private int departmentId;
	
	@Column(name = "DEPARTMENT_NAME")
	private String departmentName;
	
	

	public DepartmentPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DepartmentPO(int departmentId, String departmentName) {
		super();
		this.departmentId = departmentId;
		this.departmentName = departmentName;
	}

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	
	
}
