package com.IMS.Model;


import java.text.ParseException;
import java.time.LocalDate;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name= "EMPLOYEE_DETAILS")
public class EmployeeDetailPO {

	@Id
	@Column(name = "SR_NO")
	private Integer srNo;

	@Column(name = "EMPLOYEE_FIRSTNAME")
	private String empFirstName; 
	
	@Column(name = "EMPLOYEE_LASTNAME")
	private String empLastName;
	
	@Column(name = "BIRTH_DATE")
	private LocalDate birthDate;
	
	@Column(name = "GENDER")
	private String gender;
	
	@Column(name = "PHONE_NO")
	private String phoneNo;
	
	@Column(name = "JOINING_DATE")
	private LocalDate joiningDate;
	
	@Column(name = "SALARY")
	private Integer salary;
	
	@Column(name = "USERID")
	private String userId;

	
	public EmployeeDetailPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EmployeeDetailPO(Integer srNo, String empFirstName, String empLastName, LocalDate birthDate, String gender,
			String phoneNo, LocalDate joiningDate, Integer salary, String userId) {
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

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) throws ParseException {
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

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	 public void setJoiningDate(LocalDate joiningDate) {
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