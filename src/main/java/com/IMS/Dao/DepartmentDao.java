package com.IMS.Dao;

import java.util.List;

import com.IMS.Model.DepartmentPO;


public interface DepartmentDao {
	
	public String addDepartment(DepartmentPO departmentPO);
	public String updateDepartment(DepartmentPO departmentPO);
	public String deleteDepartment(DepartmentPO departmentPO);	
	public List<DepartmentPO> viewDepartment() throws Exception;
}
