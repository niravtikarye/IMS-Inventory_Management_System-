package com.IMS.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "EXPENSES")
public class ExpensesPO {
	
	@Id
	@Column(name = "INVOICE_NO")
	private String invoiceNo;
	
	@Column(name = "EXPENSE_NAME")
	private String expenseName;
	
	@Column(name = "BILL_DATE")
	private LocalDate billDate;
	
	@Column(name = "PRODUCT_LIST")
	private String productList;
	
	@Column(name = "GST")
	private Integer gst;
	
	@Column(name = "FREIGHT")
	private Integer freight;
	
	@Column(name = "DISCOUNT")
	private Integer discount;
	
	@Column(name = "NET_AMT")
	private Integer netAmt;
	
	@Column(name = "TOTAL_AMT")
	private Integer totalAmt;
	
	@Column(name = "PAYMENT_STS")
	private String paymentSts;
	
	
	public ExpensesPO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ExpensesPO(String invoiceNo, String expenseName, LocalDate billDate, String productList, Integer gst,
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

	public LocalDate getBillDate() {
		return billDate;
	}

	public void setBillDate(LocalDate billDate) {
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
