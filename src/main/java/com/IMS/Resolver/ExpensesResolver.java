package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.ExpensesService;
import com.IMS.Types.ExpensesVO;

@Controller
public class ExpensesResolver {

	@Autowired
	ExpensesService expensesService;
	
	@MutationMapping("addExpenses")
	public String addExpensesResolver(@Argument ExpensesVO expensesVO) {
		return expensesService.addExpensesService(expensesVO);
	}
	
	@MutationMapping("updateExpenses")
	public String updateExpensesResolver(@Argument ExpensesVO expensesVO) throws Exception {
		try {
			return expensesService.updateExpensesService(expensesVO);
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
	@MutationMapping("deleteExpenses")
	public String deleteExpensesResolver(@Argument String invoiceNo) {
		try {
			return expensesService.deleteExpensesService(invoiceNo);
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
	@QueryMapping("fetchExpensesById")
	public ExpensesVO fetchExpensesByIdResolver(@Argument String invoiceNo) throws Exception {
		try {
			return expensesService.fetchExpensesByIdService(invoiceNo);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllExpenses")
	public List<ExpensesVO> fetchAllExpensesResolver() throws Exception{
		return expensesService.fetchAllExpensesService();
	}
}
