package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.PurchasePO;
import com.IMS.Types.PurchaseVO;

import jakarta.transaction.Transactional;

@Repository
public interface PurchaseDao extends JpaRepository<PurchasePO, String> {

	@Transactional
	@Modifying
	@Query(value = "UPDATE PURCHASE_INVOICE SET VENDOR_ID = :#{#purchaseVO.vendorId},BILL_DATE = :#{#purchaseVO.billDate},PRODUCT_LIST = :#{#purchaseVO.productList},GST = :#{#purchaseVO.gst},FREIGHT = :#{#purchaseVO.freight},DISCOUNT = :#{#purchaseVO.discount},NET_AMT = :#{#purchaseVO.netAmt},TOTAL_AMT = :#{#purchaseVO.totalAmt},PAYMENT_STS = :#{#purchaseVO.paymentSts} WHERE INVOICE_NO = :#{#purchaseVO.invoiceNo}", nativeQuery = true)
	public Integer updatePurchaseDao(@Param ("purchaseVO" )PurchaseVO purchaseVO);
}
