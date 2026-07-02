package com.IMS.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.UserDao;
import com.IMS.Model.UserPO;
import com.IMS.Service.UserService;
import com.IMS.Types.UserVO;

@Service
public class UserServiceImpl implements UserService {

	@Autowired 
	private UserDao userDao;
	
	@Override
	public String addUserService(UserVO userVO) throws Exception {

		try {
			
		Integer insertResult = userDao.addUserDao(userVO);
			if(insertResult != 0) {
				return "Data inserted....";
			}
			else {
				throw new Exception("Data not inserted") ;
			}
		}
		catch (Exception e) {
				// TODO: handle exception
			throw new Exception(e.getMessage()) ;
		}
		
	}

	@Override
	public UserVO fetchUserByIdService(String userId) throws Exception {
		
		try {
			
			Optional<UserPO> optioanal = userDao.findById(userId);
			UserPO userPO = optioanal.get();
			if(userPO != null) {
				UserVO userVO = new UserVO();
				userVO.setSrNo(userPO.getSrNo());
				userVO.setUserId(userPO.getUserId());
				userVO.setPassword(userPO.getPassword());
				userVO.setStatus(userPO.getStatus());
				userVO.setDepartmentId(userPO.getDepartmentId());
				
				return userVO;
			}
			else {
				throw new Exception("Data not Found...");
			}
		}
			catch (Exception e) {
				// TODO: handle exception
				throw new Exception(e.getMessage()) ;
			}
		
	}

	@Override
	public String updateUserService(UserVO userVO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = userDao.updateUserDao(userVO);
			if(updateResult != 0) {
				return "Data Updated.....";
			}
			else {
				throw new Exception("Data not Updated...");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteUserService(String userId) throws Exception {
		// TODO Auto-generated method stub
	try {	
		Optional<UserPO> optional = userDao.findById(userId);
		if(optional.get() != null) {
			userDao.deleteById(userId);
			return "Data deleted";
		}
		else {
			throw new Exception("Data not Found...");
		}
	}
	catch(Exception e) {
		throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<UserVO> fetchAllUserService() throws Exception {
		// TODO Auto-generated method stub
		
		try {
			List<UserPO> userPO = userDao.findAll();
			List<UserVO> userVO = new ArrayList<>();
			
			for(UserPO upo : userPO){
				
				userVO.add(new UserVO(upo.getSrNo(),upo.getUserId(),upo.getPassword(),upo.getStatus(),upo.getDepartmentId()));
			}
			return userVO;
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	
	}

	
}
