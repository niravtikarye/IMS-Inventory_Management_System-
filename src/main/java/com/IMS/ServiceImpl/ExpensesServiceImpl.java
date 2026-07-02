package com.IMS.ServiceImpl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.ExpensesDao;
import com.IMS.Model.ExpensesPO;
import com.IMS.Service.ExpensesService;
import com.IMS.Types.ExpensesVO;

@Service
public class ExpensesServiceImpl implements ExpensesService {

	@Autowired
	private ExpensesDao expensesDao;
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	@Override
	public String addExpensesService(ExpensesVO expensesVO) {
		// TODO Auto-generated method stub
		try {
			ExpensesPO expensesPO = new ExpensesPO();
			expensesPO.setInvoiceNo(expensesVO.getInvoiceNo());
			expensesPO.setExpenseName(expensesVO.getExpenseName());
			LocalDate billDate = LocalDate.parse(expensesVO.getBillDate(), formatter);
			expensesPO.setBillDate(billDate);
			expensesPO.setProductList(expensesVO.getProductList());
			expensesPO.setGst(expensesVO.getGst());
			expensesPO.setFreight(expensesVO.getFreight());
			expensesPO.setDiscount(expensesVO.getDiscount());
			expensesPO.setNetAmt(expensesVO.getNetAmt());
			expensesPO.setTotalAmt(expensesVO.getTotalAmt());
			expensesPO.setPaymentSts(expensesVO.getPaymentSts());
			
			expensesDao.save(expensesPO);
			return "Expenses Invoice Added";
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updateExpensesService(ExpensesVO expensesVO) throws Exception  {
		// TODO Auto-generated method stub
		try {
			int updateResult = expensesDao.updateExpensesDao(expensesVO);
			if(updateResult!=0) {
				return "Expenses InvUpdated";
			}
			else {
				throw new Exception("Data not updated...");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteExpensesService(String invoiceNo) {
		// TODO Auto-generated method stub
		try {
			Optional<ExpensesPO> optional = expensesDao.findById(invoiceNo);
			
			if(optional.get() != null) {
			expensesDao.deleteById(invoiceNo);
			return "Expenses Invoice Deleted";
			}
			else {
				throw new Exception("Invoice No not Found...");
			}
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public ExpensesVO fetchExpensesByIdService(String invoiceNO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<ExpensesPO> optional =  expensesDao.findById(invoiceNO);
			ExpensesPO expensesPO = optional.get();
			
			if(expensesPO != null) {
				ExpensesVO expensesVO = new ExpensesVO(expensesPO.getInvoiceNo(),expensesPO.getExpenseName(),expensesPO.getBillDate().toString(),
						expensesPO.getProductList(),expensesPO.getGst(),expensesPO.getFreight(),expensesPO.getDiscount(),
						expensesPO.getNetAmt(),expensesPO.getTotalAmt(),expensesPO.getPaymentSts());
				
				return expensesVO;
			}
			else {
				throw new Exception("Invoice No not Found...");
			}
			
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<ExpensesVO> fetchAllExpensesService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<ExpensesPO> expensesPO = expensesDao.findAll();
			List<ExpensesVO> expensesVO = new ArrayList<>();
			for(ExpensesPO expenses : expensesPO) {
				expensesVO.add(new ExpensesVO(expenses.getInvoiceNo(),expenses.getExpenseName(),expenses.getBillDate().toString(),
						expenses.getProductList(),expenses.getGst(),expenses.getFreight(),expenses.getDiscount(),
						expenses.getNetAmt(),expenses.getTotalAmt(),expenses.getPaymentSts()));
			}
			return expensesVO;
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

}
