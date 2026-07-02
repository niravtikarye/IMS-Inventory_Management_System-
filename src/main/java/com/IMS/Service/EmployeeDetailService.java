package com.IMS.Service;

import java.util.List;

import com.IMS.Types.EmployeeDetailVO;

public interface EmployeeDetailService {
	
	public String addEmployeeDetails(EmployeeDetailVO empDetailsVO);
	public String updateEmployeeDetails(EmployeeDetailVO empDetailsVO) throws Exception;
	public String deleteEmployeeDetails(Integer srNo) throws Exception;
	public EmployeeDetailVO fetchEmployeeDetailsByIdService(Integer srNo) throws Exception;
	public List<EmployeeDetailVO> fetchAllEmployeeDetailsService() throws Exception;

}
