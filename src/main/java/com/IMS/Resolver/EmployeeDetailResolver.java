package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.EmployeeDetailService;
import com.IMS.Types.EmployeeDetailVO;

@Controller
public class EmployeeDetailResolver {

	@Autowired EmployeeDetailService employeeDetailService;
	
	@MutationMapping("addEmployeeDetail")
	public String addEmployeeDetailResolver(@Argument EmployeeDetailVO employeeDetailVO) {
		return employeeDetailService.addEmployeeDetails(employeeDetailVO);
	}
	
	@MutationMapping("updateEmployeeDetail")
	public String updateemployeeDetailResolver(@Argument EmployeeDetailVO employeeDetailVO) throws Exception {
		try {
			return employeeDetailService.updateEmployeeDetails(employeeDetailVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@MutationMapping("deleteEmployeeDetail")
	public String deleteEmployeeDetailResolver(@Argument Integer srNo) throws Exception {
		try {
			return employeeDetailService.deleteEmployeeDetails(srNo);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@QueryMapping("fetchEmployeeDetailById")
	public EmployeeDetailVO fetchemployeeDetailByIdResolver(@Argument Integer srNo) throws Exception {
		try {
			return employeeDetailService.fetchEmployeeDetailsByIdService(srNo);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllEmployeeDetail")
	public List<EmployeeDetailVO> fetchAllemployeeDetail() throws Exception{
		return employeeDetailService.fetchAllEmployeeDetailsService();
	}
}
