package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.SalesPO;
import com.IMS.Types.SalesVO;

import jakarta.transaction.Transactional;

@Repository
public interface SalesDao extends JpaRepository<SalesPO, String> {

	@Transactional
	@Modifying
	@Query(value = "UPDATE SALES_INVOICE SET CUSTOMER_ID = :#{#salesVO.customerId},BILL_DATE = :#{#salesVO.billDate},PRODUCT_LIST = :#{#salesVO.productList},GST = :#{#salesVO.gst},FREIGHT = :#{#salesVO.freight},DISCOUNT = :#{#salesVO.discount},NET_AMT = :#{#salesVO.netAmt},TOTAL_AMT = :#{#salesVO.totalAmt},PAYMENT_STS = :#{#salesVO.paymentSts} WHERE INVOICE_NO = :#{#salesVO.invoiceNo}", nativeQuery = true)
	public Integer updateSalesDao(@Param ("salesVO" )SalesVO salesVO);
}
