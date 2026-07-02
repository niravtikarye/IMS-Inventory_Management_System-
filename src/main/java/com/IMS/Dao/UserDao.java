package com.IMS.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.UserPO;

import com.IMS.Types.UserVO;

import jakarta.transaction.Transactional;

@Repository
public interface UserDao extends JpaRepository<UserPO,String> {

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO EMPLOYEE_MST (SR_NO, USERID, PASSWORD, STATUS, DEPARTMENT_ID) VALUES (:#{#userVO.srNo}, :#{#userVO.userId}, :#{#userVO.password}, :#{#userVO.status}, :#{#userVO.departmentId})", nativeQuery = true)
	public Integer addUserDao(@Param("userVO") UserVO userVO);

	@Transactional
	@Modifying
	@Query(value = "UPDATE EMPLOYEE_MST u SET u.USERID = :#{#userVO.userId}, u.PASSWORD = :#{#userVO.password}, u.STATUS = :#{#userVO.status}, u.DEPARTMENT_ID = :#{#userVO.departmentId} WHERE u.SR_NO = :#{#userVO.srNo}", nativeQuery = true)
	public Integer updateUserDao(@Param("userVO") UserVO userVO);
	
}
