package com.IMS.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity(name = "EMPLOYEE_MST")
public class UserPO {
	
	@Column(name = "SR_NO")
	private Integer srNo;
	
	@Id
	@Column(name = "USERID")
	private String userId;
	
	@Column(name = "PASSWORD")
	private String password;
	
	@Column(name = "STATUS")
	private String status;
	
	@Column(name = "DEPARTMENT_ID")
	private Integer departmentId;
	
	
	public UserPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserPO(Integer srNo, String userId, String password, String status, Integer departmentId) {
		super();
		this.srNo = srNo;
		this.userId = userId;
		this.password = password;
		this.status = status;
		this.departmentId = departmentId;
	}

	public Integer getSrNo() {
		return srNo;
	}

	public void setSrNo(Integer srNo) {
		this.srNo = srNo;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
	}
	
	
	

}
