package com.IMS.ServiceImpl;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.CustomerDao;
import com.IMS.Model.CustomerPO;
import com.IMS.Service.CustomerService;
import com.IMS.Types.CustomerVO;



@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	private CustomerDao customerDao;
	
	@Override
	public String addCustomerService(CustomerVO customerVO) {
		// TODO Auto-generated method stub
		
		
		try
		{
			CustomerPO customerPO = new CustomerPO();
			customerPO.setCustomerID(customerVO.getCustomerId());
			customerPO.setAddress(customerVO.getAddress());
			customerPO.setBankAcNo(customerVO.getBankAcNo());
			customerPO.setGstNo(customerVO.getGstNo());
			customerPO.setIfscCode(customerVO.getIfscCode());
			customerPO.setMobileNo(customerVO.getMobileNo());
			customerPO.setNameOnPassbook(customerVO.getNameOnPassbook());
			customerPO.setPartyName(customerVO.getPartyName());
			customerDao.save(customerPO);
			return "Customer Added...!";
			
		}
		catch (Exception e) {
			// TODO: handle exception
			return e.getMessage();
		}
	}
	@Override
	public CustomerVO fetchCustomerByIdService(Integer customerId) throws Exception {
		// TODO Auto-generated method stub
		try {
		Optional<CustomerPO> optioanal = customerDao.findById(customerId);
		CustomerPO custPO = optioanal.get();
		
		if(custPO != null) {
				CustomerVO custVO = new CustomerVO();
				custVO.setCustomerId(custPO.getCustomerID());
				custVO.setAddress(custPO.getAddress());
				custVO.setBankAcNo(custPO.getBankAcNo());
				custVO.setGstNo(custPO.getGstNo());
				custVO.setIfscCode(custPO.getIfscCode());
				custVO.setMobileNo(custPO.getMobileNo());
				custVO.setNameOnPassbook(custPO.getNameOnPassbook());
				custVO.setPartyName(custPO.getPartyName());	
				
				return custVO;
			}
		else {
				throw new Exception("Customer not found...");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
		
	}
	
	@Override
	public String updateCustomerService(CustomerVO customerVO) throws Exception {
		// TODO Auto-generated method stub
		try {
		int updateResult = customerDao.updateCustomerDao(customerVO);
		if(updateResult != 0) {
				return "Data Updated....";
			}
		else {
				throw new Exception("Customer not updated");
			}
		}
		catch (Exception e) {
			// TODO: handle exception
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteCustomerService(Integer customerId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<CustomerPO> optional = customerDao.findById(customerId);
			if(optional.get() != null) {
					customerDao.deleteById(customerId);
					return "Data Deleted...";
			}
			else {
				throw new Exception("Customer not found");
			}
		}
		catch(Exception e) {
			throw new Exception( e.getMessage());
		}
		
	}

	@Override
	public List<CustomerVO> fetchAllCustomerService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<CustomerPO> customerPO	 = customerDao.findAll();
			List<CustomerVO> customerVO = new ArrayList<>();
			for (CustomerPO custPO : customerPO) {
				customerVO.add(new CustomerVO(custPO.getCustomerID(), custPO.getPartyName(), custPO.getAddress(),
						custPO.getMobileNo(), custPO.getGstNo(), custPO.getNameOnPassbook(), custPO.getBankAcNo(),
						custPO.getIfscCode()));
			}
			
			return customerVO;
		}catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
}
