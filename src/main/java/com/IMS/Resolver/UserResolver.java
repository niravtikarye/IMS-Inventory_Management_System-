package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.UserService;
import com.IMS.Types.UserVO;

@Controller
public class UserResolver {

	@Autowired UserService userService;
	
	@MutationMapping("addUser")
	public String addUserResolver(@Argument UserVO userVO) throws Exception {
		try {
			return userService.addUserService(userVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage()) ;
		}
	}
	
	@QueryMapping("fetchUserById")
	public UserVO fetchUserByIdResolver(@Argument String userId) throws Exception {
		try {
			return userService.fetchUserByIdService(userId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@MutationMapping("updateUser")
	public String updateUserResolver(@Argument UserVO userVO ) throws Exception {
		try {
			return userService.updateUserService(userVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@MutationMapping("deleteUser")
	public String deleteUserResolver(@Argument String userId) throws Exception
	{	try {
			return userService.deleteUserService(userId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("viewAllUser")
	public List<UserVO> viewAllUserResolver() throws Exception
	{
		return userService.fetchAllUserService();
	}	
}
