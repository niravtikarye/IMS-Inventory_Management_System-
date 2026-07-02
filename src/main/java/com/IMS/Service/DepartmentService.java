package com.IMS.Service;

import java.util.List;

import com.IMS.Types.DepartmentVO;

public interface DepartmentService {

	public String addDepartmentService(DepartmentVO departmentVO);
	public String updateDepartmentService(DepartmentVO departmentVO);
	public String deleteDepartmentService(DepartmentVO departmentVO);	
	public List<DepartmentVO> viewDepartmentService() throws Exception;
}
