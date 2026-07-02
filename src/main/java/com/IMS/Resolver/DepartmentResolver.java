package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.origin.SystemEnvironmentOrigin;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.servlet.ModelAndView;

import com.IMS.Service.DepartmentService;
import com.IMS.Types.DepartmentVO;

@Controller

public class DepartmentResolver {

	@Autowired
	private DepartmentService departmentService;
	
	
	@MutationMapping("addDepartment")
	public String addDepartmentResolver(@Argument DepartmentVO departmentVO) {
		return departmentService.addDepartmentService(departmentVO);
	}
	
	@MutationMapping("updateDepartment")
	public String updateDepartmentResolver(@Argument DepartmentVO departmentVO) {	
		return departmentService.updateDepartmentService(departmentVO);
	}
	
	@MutationMapping("deleteDepartment")
	public String deleteDepartmentResolver(@Argument DepartmentVO departmentVO) {
		
		return departmentService.deleteDepartmentService(departmentVO);
	}
	
	@QueryMapping("viewAllDepartment")
	public List<DepartmentVO> viewAllDepartment() throws Exception{
		return departmentService.viewDepartmentService();
	}
	
//	@RequestMapping("/")
//	public ModelAndView home() {
//		ModelAndView mvc = new ModelAndView("index");
//		mvc.addObject("add");
//		System.out.println("this is home page");
//		return "index";
//	}
	
}
