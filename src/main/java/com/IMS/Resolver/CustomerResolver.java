package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.CustomerService;
import com.IMS.Types.CustomerVO;

@Controller
public class CustomerResolver {
	
	@Autowired
	private CustomerService customerService;
	
	@MutationMapping("addCustomer")
	public String addCustomerResolver(@Argument CustomerVO customerVO) {
		return customerService.addCustomerService(customerVO);
	}
	
	@QueryMapping("fetchCustomerById")
	public CustomerVO fetchCustomerByIdResolver(@Argument Integer customerId) throws Exception {
		try {
			return customerService.fetchCustomerByIdService(customerId);
		}
		catch(Exception e) {
				throw new Exception(e.getMessage());
			}
		}
	
	@MutationMapping("updateCustomer")
	public String updateCustomerResolver(@Argument CustomerVO customerVO) throws Exception {
		return customerService.updateCustomerService(customerVO);
	}
	
	@MutationMapping("deleteCustomer")
	public String deleteCustomerResolver(@Argument Integer customerId) throws Exception {
		try {
			return customerService.deleteCustomerService(customerId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllCustomer")
	public List<CustomerVO> fetchAllCustomerResolver() throws Exception {
		return customerService.fetchAllCustomerService();
	}
}
