package com.IMS.Resolver;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;


//import org.springframework.web.servlet.ModelAndView;
//import org.springframework.web.bind.annotation.GetMapping;


import com.IMS.Service.CategoryService;
import com.IMS.Types.CategoryVO;

@Controller
public class CategoryResolver {

	@Autowired CategoryService categoryService;

	
	@MutationMapping("addCategory")
	public String addCategoryResolver(@Argument CategoryVO categoryVO) {
		return categoryService.addCategory(categoryVO);
	}
	
	@MutationMapping("updateCategory")
	public String updateCategoryResolver(@Argument CategoryVO categoryVO) throws Exception {
		try{
			return categoryService.updateCategory(categoryVO);
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@MutationMapping("deleteCategory")
	public String deleteCategoryResolver(@Argument Integer categoryId)throws Exception{
		try {
			return categoryService.deleteCategory(categoryId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());	
		}
	}
	@QueryMapping("fetchCategoryById")
	public CategoryVO fetchCategoryByIdResolver(@Argument Integer categoryId) throws Exception {
		try {
			return categoryService.fetchCategoryByIdService(categoryId);
		}
		catch(Exception e) {
			throw new Exception (e.getMessage());
		}
	}
	
	//@GetMapping("/categories")
	@QueryMapping("fetchAllCategory")
	public List<CategoryVO> fetchAllCategory() throws Exception{
		return categoryService.fetchAllCategoryService();
	}
}

//ModelAndView modelAndView = new ModelAndView("categories");
//try {
//  List<CategoryVO> categories = categoryService.fetchAllCategoryService();
//  modelAndView.addObject("categories", categories);
//} catch (Exception e) {
//  modelAndView.addObject("error", e.getMessage());
//}
//return modelAndView;
