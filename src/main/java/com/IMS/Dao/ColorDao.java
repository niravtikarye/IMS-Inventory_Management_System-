package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.IMS.Model.ColorPO;
import com.IMS.Types.ColorVO;
import jakarta.transaction.Transactional;

@Repository
public interface ColorDao extends JpaRepository<ColorPO, Integer> {
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE COLOR_MST SET COLOR_NAME = :#{#colorVO.colorName} WHERE COLOR_ID = :#{#colorVO.colorId}", nativeQuery = true)
	public Integer updateColorDao(@Param ("colorVO" )ColorVO colorVO);
}
