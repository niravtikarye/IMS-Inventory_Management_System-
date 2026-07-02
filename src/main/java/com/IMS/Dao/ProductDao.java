package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.ProductPO;
import com.IMS.Types.ProductVO;


import jakarta.transaction.Transactional;

@Repository
public interface ProductDao extends JpaRepository<ProductPO, Integer>{
	
	@Transactional
	@Modifying
	@Query(value="UPDATE PRODUCT_MST p SET p.PRODUCT_ID = :#{#productVO.productId}, p.SALES_PRICE = :#{#productVO.salesPrice}, p.PURCHASE_PRICE = :#{#productVO.purchasePrice}, p.CATEGORY_ID = :#{#productVO.categoryId}, p.HSN_CODE = :#{#productVO.hsnCode},p.IMAGE = :#{#productVO.image} WHERE p.PRODUCT_ID = :#{#productVO.productId} ",nativeQuery=true)
	public Integer updateProductDao(@Param("productVO") ProductVO productVO);
	
}
