package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.CategoryPO;
import com.IMS.Types.CategoryVO;

import jakarta.transaction.Transactional;

@Repository
public interface CategoryDao extends JpaRepository<CategoryPO, Integer> {
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE CATEGORY_MST SET CATEGORY_NAME = :#{#categoryVO.categoryName} WHERE CATEGORY_ID = :#{#categoryVO.categoryId}", nativeQuery = true)
	public Integer updateCategoryDao(@Param ("categoryVO" )CategoryVO catetgoryVO);
}
