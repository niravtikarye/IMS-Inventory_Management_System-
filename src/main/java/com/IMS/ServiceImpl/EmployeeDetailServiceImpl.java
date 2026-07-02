package com.IMS.ServiceImpl;



import java.time.LocalDate;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.EmployeeDetailDao;
import com.IMS.Model.EmployeeDetailPO;
import com.IMS.Service.EmployeeDetailService;
import com.IMS.Types.EmployeeDetailVO;

@Service
public class EmployeeDetailServiceImpl implements EmployeeDetailService {
	
	@Autowired
	private EmployeeDetailDao empDetailDao;
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	@Override
	public String addEmployeeDetails(EmployeeDetailVO empDetailsVO) {
		// TODO Auto-generated method stub
		try {
			
			EmployeeDetailPO empDetailPO = new EmployeeDetailPO();
			empDetailPO.setSrNo(empDetailsVO.getSrNo());
			empDetailPO.setEmpFirstName(empDetailsVO.getEmpFirstName());
			empDetailPO.setEmpLastName(empDetailsVO.getEmpLastName());
			LocalDate birthDate = LocalDate.parse(empDetailsVO.getBirthDate(), formatter);
			 
		
			empDetailPO.setBirthDate(birthDate);
			empDetailPO.setGender(empDetailsVO.getGender());
			empDetailPO.setPhoneNo(empDetailsVO.getPhoneNo());
		
			LocalDate joiningDate = LocalDate.parse(empDetailsVO.getJoiningDate(), formatter);
			empDetailPO.setJoiningDate(joiningDate);
			empDetailPO.setSalary(empDetailsVO.getSalary());
			empDetailPO.setUserId(empDetailsVO.getUserId());
			
			empDetailDao.save(empDetailPO);
			return "Employee Details Added..";
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updateEmployeeDetails(EmployeeDetailVO empDetailsVO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = empDetailDao.updateEmployeeDetailDao(empDetailsVO);
			if(updateResult != 0) {
				return "Employee Detail Updated...";
			}
			else {
				throw new Exception ("Data not updated");
			}
		}
		catch(Exception e) {
			throw new Exception (e.getMessage());
		}
	}

	@Override
	public String deleteEmployeeDetails(Integer srNo) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<EmployeeDetailPO> optional = empDetailDao.findById(srNo);
			if(optional.get() != null) {
				empDetailDao.deleteById(srNo);
				return "Employee Detail Deleted.....";
			}
			else {
				throw new Exception("SR NO. not found ");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
		
	}

	@Override
	public EmployeeDetailVO fetchEmployeeDetailsByIdService(Integer srNo) throws Exception {
		// TODO Auto-generated method stub
		try {	
			Optional<EmployeeDetailPO> optional = empDetailDao.findById(srNo);
			EmployeeDetailPO empDetailPO = optional.get();
			if(empDetailPO != null) {
					EmployeeDetailVO empDetailVO = new EmployeeDetailVO();
					empDetailVO.setSrNo(empDetailPO.getSrNo());
					empDetailVO.setEmpFirstName(empDetailPO.getEmpFirstName());
					empDetailVO.setEmpLastName(empDetailPO.getEmpLastName());
					empDetailVO.setBirthDate(empDetailPO.getBirthDate().toString());
					empDetailVO.setGender(empDetailPO.getGender());
					empDetailVO.setPhoneNo(empDetailPO.getPhoneNo());
					empDetailVO.setJoiningDate(empDetailPO.getJoiningDate().toString());
					empDetailVO.setSalary(empDetailPO.getSalary());
					empDetailVO.setUserId(empDetailPO.getUserId());
					
					return empDetailVO;
			}
			else {
				throw new Exception("SrNO. not found");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<EmployeeDetailVO> fetchAllEmployeeDetailsService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<EmployeeDetailPO> empDetailPO = empDetailDao.findAll();
			List<EmployeeDetailVO> empDetailVO = new ArrayList<>();
			for(EmployeeDetailPO empPO : empDetailPO) {
				empDetailVO.add(new EmployeeDetailVO(empPO.getSrNo(),empPO.getEmpFirstName(),empPO.getEmpLastName(),
						empPO.getBirthDate().toString(),empPO.getGender(),empPO.getPhoneNo(),
						empPO.getJoiningDate().toString(),empPO.getSalary(),empPO.getUserId()));
			}
			return empDetailVO;
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}

	}
	
}
