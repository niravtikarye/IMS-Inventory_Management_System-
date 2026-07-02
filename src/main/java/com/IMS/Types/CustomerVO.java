package com.IMS.Types;

public class CustomerVO {
	
	private Integer customerId;
	private String partyName;
	private String address;
	private String mobileNo;
	private String gstNo;
	private String nameOnPassbook;
	private String bankAcNo;
	private String ifscCode;
	
	
	
	public CustomerVO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CustomerVO(Integer customerId, String partyName, String address, String mobileNo, String gstNo,
			String nameOnPassbook, String bankAcNo, String ifscCode) {
		super();
		this.customerId = customerId;
		this.partyName = partyName;
		this.address = address;
		this.mobileNo = mobileNo;
		this.gstNo = gstNo;
		this.nameOnPassbook = nameOnPassbook;
		this.bankAcNo = bankAcNo;
		this.ifscCode = ifscCode;
	}
	public Integer getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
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
