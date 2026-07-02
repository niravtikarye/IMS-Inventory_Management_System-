package com.IMS.Service;

import java.util.List;

import com.IMS.Types.ExpensesVO;

public interface ExpensesService {
	
	public String addExpensesService(ExpensesVO expensesVO);
	public String updateExpensesService(ExpensesVO expensesVO) throws Exception;
	public String deleteExpensesService(String invoiceNo);
	public ExpensesVO fetchExpensesByIdService(String invoiceNo) throws Exception;
	public List<ExpensesVO> fetchAllExpensesService() throws Exception;

}
