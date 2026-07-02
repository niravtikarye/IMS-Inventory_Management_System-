package com.IMS.ServiceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.DepartmentDao;
import com.IMS.Model.DepartmentPO;
import com.IMS.Service.DepartmentService;
import com.IMS.Types.DepartmentVO;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	@Autowired
	DepartmentDao departmentDao;
	
	@Override
	public String addDepartmentService(DepartmentVO departmentVO) {
		// TODO Auto-generated method stub
		try {
			DepartmentPO departmentPO = new DepartmentPO();
			departmentPO.setDepartmentId(departmentVO.getDepartmentId());
			departmentPO.setDepartmentName(departmentVO.getDepartmentName());
			
			String message = departmentDao.addDepartment(departmentPO);
			
			return message;
		}
		catch (Exception e) {
			// TODO: handle exception
			return e.getMessage();
		}
		 
	}

	@Override
	public String updateDepartmentService(DepartmentVO departmentVO) {
		// TODO Auto-generated method stub
		try {
			DepartmentPO departmentPO = new DepartmentPO();
			departmentPO.setDepartmentId(Integer.valueOf(departmentVO.getDepartmentId()));
			departmentPO.setDepartmentName(departmentVO.getDepartmentName());
			
			String message = departmentDao.updateDepartment(departmentPO);
			
			return message;
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String deleteDepartmentService(DepartmentVO departmentVO) {
		// TODO Auto-generated method stub
		try {
			DepartmentPO departmentPO = new DepartmentPO();
			departmentPO.setDepartmentId(Integer.valueOf(departmentVO.getDepartmentId()));
			
			String message = departmentDao.deleteDepartment(departmentPO);
			
			return message;
		}
		catch(Exception e) {
			return e.getMessage();		
			}
		
	}

	@Override
	public List<DepartmentVO> viewDepartmentService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<DepartmentPO> list = departmentDao.viewDepartment();
			List<DepartmentVO> departmentVOList= new ArrayList<>();
			
			for(DepartmentPO po : list) {
				DepartmentVO departmentVO = new DepartmentVO();
				departmentVO.setDepartmentId(po.getDepartmentId());
				departmentVO.setDepartmentName(po.getDepartmentName());
				
				departmentVOList.add(departmentVO);
			}
			
			return departmentVOList;
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
		
	}
	
	

}
