package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.CustomerPO;
import com.IMS.Types.CustomerVO;

import jakarta.transaction.Transactional;

@Repository
public interface CustomerDao extends JpaRepository<CustomerPO, Integer>{
	

	
	@Transactional
	@Modifying
	@Query(value = "UPDATE CUSTOMER_MST c SET c.PARTY_NAME = :#{#customerVO.partyName}, c.ADDRESS = :#{#customerVO.address}, c.MOBILE_NO = :#{#customerVO.mobileNo}, c.GST_NO = :#{#customerVO.gstNo}, c.NAME_ON_PASSBOOK = :#{#customerVO.nameOnPassbook}, c.BANK_AC_NO = :#{#customerVO.bankAcNo}, c.IFSC_CODE = :#{#customerVO.ifscCode} WHERE c.CUSTOMER_ID = :#{#customerVO.customerId}", nativeQuery = true)
	public Integer updateCustomerDao(@Param("customerVO") CustomerVO customerVO);
	
}
