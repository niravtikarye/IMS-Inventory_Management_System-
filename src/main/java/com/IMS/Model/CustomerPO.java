package com.IMS.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "CUSTOMER_MST")
public class CustomerPO {
	
	@Id
	@Column(name = "CUSTOMER_ID")
	private Integer customerID;
	
	@Column(name = "PARTY_NAME")
	private String partyName;
	
	@Column(name = "ADDRESS")
	private String address;
	
	@Column(name = "MOBILE_NO")
	private String mobileNo;
	
	@Column(name = "GST_NO")
	private String gstNo;
	
	@Column(name = "NAME_ON_PASSBOOK")
	private String nameOnPassbook;
	
	@Column (name = "BANK_AC_NO")
	private String bankAcNo;
	
	@Column (name = "IFSC_CODE")
	private String ifscCode;

	
	
	public CustomerPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CustomerPO(Integer customerID, String partyName, String address, String mobileNo, String gstNo,
			String nameOnPassbook, String bankAcNo, String ifscCode) {
		super();
		this.customerID = customerID;
		this.partyName = partyName;
		this.address = address;
		this.mobileNo = mobileNo;
		this.gstNo = gstNo;
		this.nameOnPassbook = nameOnPassbook;
		this.bankAcNo = bankAcNo;
		this.ifscCode = ifscCode;
	}

	public Integer getCustomerID() {
		return customerID;
	}

	public void setCustomerID(Integer customerID) {
		this.customerID = customerID;
	}

	public String getPartyName() {
		return partyName;
	}

	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getGstNo() {
		return gstNo;
	}

	public void setGstNo(String gstNo) {
		this.gstNo = gstNo;
	}

	public String getNameOnPassbook() {
		return nameOnPassbook;
	}

	public void setNameOnPassbook(String nameOnPassbook) {
		this.nameOnPassbook = nameOnPassbook;
	}

	public String getBankAcNo() {
		return bankAcNo;
	}

	public void setBankAcNo(String bankAcNo) {
		this.bankAcNo = bankAcNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	
	
}
