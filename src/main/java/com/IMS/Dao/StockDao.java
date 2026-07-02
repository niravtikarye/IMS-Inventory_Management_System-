package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.StockPO;
import com.IMS.Types.StockVO;

import jakarta.transaction.Transactional;

@Repository
public interface StockDao extends JpaRepository<StockPO, Integer> {

	@Transactional
	@Modifying
	@Query(value="UPDATE STOCK_MANAGEMENT SET PRODUCT_ID = :#{#stockVO.productId}, COLOR_ID = :#{#stockVO.colorId}, QUANTITY = :#{#stockVO.quantity} WHERE SR_NO = :#{#stockVO.srNo} ",nativeQuery=true)
	public Integer updateProductDao(@Param("stockVO") StockVO stockVO);
}
