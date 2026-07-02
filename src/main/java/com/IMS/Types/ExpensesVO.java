package com.IMS.Types;

public class ExpensesVO {

	private String invoiceNo;
	private String expenseName;
	private String billDate;
	private String productList;
	private Integer gst;
	private Integer freight;
	private Integer discount;
	private Integer netAmt;
	private Integer totalAmt;
	private String paymentSts;
	
	public ExpensesVO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ExpensesVO(String invoiceNo, String expenseName, String billDate, String productList, Integer gst,
			Integer freight, Integer discount, Integer netAmt, Integer totalAmt, String paymentSts) {
		super();
		this.invoiceNo = invoiceNo;
		this.expenseName = expenseName;
		this.billDate = billDate;
		this.productList = productList;
		this.gst = gst;
		this.freight = freight;
		this.discount = discount;
		this.netAmt = netAmt;
		this.totalAmt = totalAmt;
		this.paymentSts = paymentSts;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getExpenseName() {
		return expenseName;
	}

	public void setExpenseName(String expenseName) {
		this.expenseName = expenseName;
	}

	public String getBillDate() {
		return billDate;
	}

	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}

	public String getProductList() {
		return productList;
	}

	public void setProductList(String productList) {
		this.productList = productList;
	}

	public Integer getGst() {
		return gst;
	}

	public void setGst(Integer gst) {
		this.gst = gst;
	}

	public Integer getFreight() {
		return freight;
	}

	public void setFreight(Integer freight) {
		this.freight = freight;
	}

	public Integer getDiscount() {
		return discount;
	}

	public void setDiscount(Integer discount) {
		this.discount = discount;
	}

	public Integer getNetAmt() {
		return netAmt;
	}

	public void setNetAmt(Integer netAmt) {
		this.netAmt = netAmt;
	}

	public Integer getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(Integer totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getPaymentSts() {
		return paymentSts;
	}

	public void setPaymentSts(String paymentSts) {
		this.paymentSts = paymentSts;
	}
	
	
}
