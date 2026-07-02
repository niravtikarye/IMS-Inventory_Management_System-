package com.IMS.Types;

public class VendorVO {
	
	private Integer vendorId;
	private String partyName;
	private String address;
	private String mobileNo;
	private String gstNo;
	private String nameOnPassbook;
	private String bankAcNo;
	private String ifscCode;
	
	

	
	public VendorVO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public VendorVO(Integer vendorId, String partyName, String address, String mobileNo, String gstNo,
			String nameOnPassbook, String bankAcNo, String ifscCode) {
		super();
		this.vendorId = vendorId;
		this.partyName = partyName;
		this.address = address;
		this.mobileNo = mobileNo;
		this.gstNo = gstNo;
		this.nameOnPassbook = nameOnPassbook;
		this.bankAcNo = bankAcNo;
		this.ifscCode = ifscCode;
	}
	
	public Integer getVendorId() {
		return vendorId;
	}
	public void setVendorId(Integer vendorId) {
		this.vendorId = vendorId;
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
