package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.VendorPO;

import com.IMS.Types.VendorVO;

import jakarta.transaction.Transactional;

@Repository
public interface VendorDao extends JpaRepository<VendorPO, Integer> {

	@Transactional
	@Modifying
	@Query(value = "UPDATE VENDOR_MST v SET v.PARTY_NAME = :#{#vendorVO.partyName}, v.ADDRESS = :#{#vendorVO.address}, v.MOBILE_NO = :#{#vendorVO.mobileNo}, v.GST_NO = :#{#vendorVO.gstNo}, v.NAME_ON_PASSBOOK = :#{#vendorVO.nameOnPassbook}, v.BANK_AC_NO = :#{#vendorVO.bankAcNo}, v.IFSC_CODE = :#{#vendorVO.ifscCode} WHERE v.VENDOR_ID = :#{#vendorVO.vendorId}", nativeQuery = true)
	public Integer updateVendorDao(@Param("vendorVO") VendorVO vendorVO);

	
}
