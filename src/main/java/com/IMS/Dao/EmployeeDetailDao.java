package com.IMS.Dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.IMS.Model.EmployeeDetailPO;
import com.IMS.Types.EmployeeDetailVO;

import jakarta.transaction.Transactional;

@Repository
public interface EmployeeDetailDao extends JpaRepository<EmployeeDetailPO, Integer> {

	@Transactional
	@Modifying
	@Query(value = "UPDATE SA_MANAGEMENT.EMPLOYEE_DETAILS SET EMPLOYEE_FIRSTNAME = :#{#employeeDetailVO.empFirstName},EMPLOYEE_LASTNAME = :#{#employeeDetailVO.empLastName},BIRTH_DATE =:#{#employeeDetailVO.birthDate},GENDER = :#{#employeeDetailVO.gender},PHONE_NO = :#{#employeeDetailVO.phoneNo},JOINING_DATE = :#{#employeeDetailVO.joiningDate},SALARY = :#{#employeeDetailVO.salary},USERID = :#{#employeeDetailVO.userId} WHERE SR_NO = :#{#employeeDetailVO.srNo}", nativeQuery = true)
	public Integer updateEmployeeDetailDao(@Param ("employeeDetailVO" )EmployeeDetailVO employeeDetailVO);

}
