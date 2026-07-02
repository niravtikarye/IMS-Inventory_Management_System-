package com.IMS.DaoImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Repository;

import com.IMS.Dao.DepartmentDao;
import com.IMS.Model.DepartmentPO;


import jakarta.persistence.EntityManager;

import jakarta.transaction.Transactional;

@Repository
public class DepartmentDaoImpl implements DepartmentDao{

	@Autowired
	private EntityManager entityManager;
	
	@Transactional
	@Override
	public String addDepartment(DepartmentPO departmentPO) {
		// TODO Auto-generated method stub
		
		try {
			entityManager.createNativeQuery("INSERT INTO DEPARTMENT_MST(DEPARTMENT_ID,DEPARTMENT_NAME) VALUES(:a,:b)")
			.setParameter("a", departmentPO.getDepartmentId())
			.setParameter("b", departmentPO.getDepartmentName())
			.executeUpdate();
		}
		
		catch (Exception e) {
			return e.getMessage();
		}
		
		return "Department Added...!";
	}

	
	@SuppressWarnings("unchecked")
	@Override
	public List<DepartmentPO> viewDepartment() throws Exception {
		try
		{
			
			
			List<DepartmentPO> deptpo = entityManager.createNativeQuery("SELECT * FROM DEPARTMENT_MST", DepartmentPO.class)
                    .getResultList();

			return deptpo;
		}
		catch (Exception e) {
			// TODO: handle exception
			throw new Exception(e.getMessage());
		}	 
	}
	
	@Transactional
	@Override
	public String updateDepartment(DepartmentPO departmentPO) {
		// TODO Auto-generated method stub
		
		try {
			entityManager.createNativeQuery("UPDATE DEPARTMENT_MST SET DEPARTMENT_NAME = :a WHERE DEPARTMENT_ID = :b")
			.setParameter("a", departmentPO.getDepartmentName())
			.setParameter("b", departmentPO.getDepartmentId())
			.executeUpdate();
		}
		catch (Exception e) {
			return e.getMessage();
		}
		
		return "Department Updated...!";
	}

	@Transactional
	@Override
	public String deleteDepartment(DepartmentPO departmentPO) {
		// TODO Auto-generated method stub
		try {
			entityManager.createNamedQuery("DELETE FROM SA_MANAGEMENT.DEPARTMENT_MST WHERE DEPARTMENT_ID = (:a)")
			.setParameter("a", departmentPO.getDepartmentId())
			.executeUpdate();
		}
		catch (Exception e) {
			return e.getMessage();
		}
		
		return "Department Deleted...!";
	}

	

}
