package com.IMS.Types;




public class EmployeeDetailVO {

	private Integer srNo;
	private String empFirstName; 
	private String empLastName;
	private String birthDate;
	private String gender;
	private String phoneNo;
	private String joiningDate;
	private Integer salary;
	private String userId;
	
	public EmployeeDetailVO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public EmployeeDetailVO(Integer srNo, String empFirstName, String empLastName, String birthDate, String gender,
			String phoneNo, String joiningDate, Integer salary, String userId) {
		super();
		this.srNo = srNo;
		this.empFirstName = empFirstName;
		this.empLastName = empLastName;
		this.birthDate = birthDate;
		this.gender = gender;
		this.phoneNo = phoneNo;
		this.joiningDate = joiningDate;
		this.salary = salary;
		this.userId = userId;
	}
	
	

	
	public Integer getSrNo() {
		return srNo;
	}
	public void setSrNo(Integer srNo) {
		this.srNo = srNo;
	}
	public String getEmpFirstName() {
		return empFirstName;
	}
	public void setEmpFirstName(String empFirstName) {
		this.empFirstName = empFirstName;
	}
	public String getEmpLastName() {
		return empLastName;
	}
	public void setEmpLastName(String empLastName) {
		this.empLastName = empLastName;
	}
	public String getBirthDate() {
		return birthDate;
	}
	public void setBirthDate(String birthDate) {
		 this.birthDate = birthDate;
    }
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getJoiningDate() {
		return joiningDate;
	}
	 public void setJoiningDate(String joiningDate) {
		 this.joiningDate = joiningDate;
	    }
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary = salary;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	

}
