package com.IMS.Service;


import java.util.List;


import com.IMS.Types.CustomerVO;

public interface CustomerService {
	
	public String addCustomerService(CustomerVO customerVO);
	public CustomerVO fetchCustomerByIdService(Integer customerId) throws Exception;
	public String updateCustomerService(CustomerVO customerVO) throws Exception;
	public String deleteCustomerService(Integer customerVO) throws Exception;
	public List<CustomerVO> fetchAllCustomerService() throws Exception;
}

