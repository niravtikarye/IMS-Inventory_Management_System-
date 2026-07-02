package com.IMS.Types;


public class DepartmentVO {

	private int departmentId;
	private String departmentName;
	
	
	
	public DepartmentVO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DepartmentVO(int departmentId, String departmentName) {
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
