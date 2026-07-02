package com.IMS.Service;

import java.util.List;

import com.IMS.Types.UserVO;

public interface UserService {

	public String addUserService(UserVO UserVO) throws Exception;
	public UserVO fetchUserByIdService(String username) throws Exception;
	public String updateUserService(UserVO userVO)throws Exception;
	public String deleteUserService(String userId) throws Exception;
	public List<UserVO> fetchAllUserService() throws Exception;
}
