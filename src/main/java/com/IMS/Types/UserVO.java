package com.IMS.Types;



public class UserVO {


	private Integer srNo;	
	private String userId;	
	private String password;
	private String status;
	private Integer departmentId;
	
	public UserVO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public UserVO(Integer srNo, String userId, String password, String status, Integer departmentId) {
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
