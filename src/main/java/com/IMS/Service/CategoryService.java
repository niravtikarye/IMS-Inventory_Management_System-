package com.IMS.Service;

import java.util.List;

import com.IMS.Types.CategoryVO;

public interface CategoryService {
	
	public String addCategory(CategoryVO categoryVO);
	public String updateCategory(CategoryVO categoryVO) throws Exception;
	public String deleteCategory(Integer categoryId) throws Exception;
	public CategoryVO fetchCategoryByIdService(Integer categoryId) throws Exception;
	public List<CategoryVO> fetchAllCategoryService() throws Exception;

}
