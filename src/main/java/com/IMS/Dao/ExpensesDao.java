package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.ExpensesPO;
import com.IMS.Types.ExpensesVO;

import jakarta.transaction.Transactional;

@Repository
public interface ExpensesDao extends JpaRepository<ExpensesPO, String> {

	@Transactional
	@Modifying
	@Query(value = "UPDATE SA_MANAGEMENT.EXPENSES SET EXPENSE_NAME = :#{#expensesVO.expenseName},BILL_DATE = :#{#expensesVO.billDate},PRODUCT_LIST = :#{#expensesVO.productList},GST = :#{#expensesVO.gst},FREIGHT = :#{#expensesVO.freight},DISCOUNT = :#{#expensesVO.discount},NET_AMT = :#{#expensesVO.netAmt},TOTAL_AMT = :#{#expensesVO.totalAmt},PAYMENT_STS = :#{#expensesVO.paymentSts} WHERE INVOICE_NO = :#{#expensesVO.invoiceNo}", nativeQuery = true)
	public Integer updateExpensesDao(@Param ("expensesVO" )ExpensesVO expensesVO);
}
