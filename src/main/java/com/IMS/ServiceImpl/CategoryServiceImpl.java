package com.IMS.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.CategoryDao;
import com.IMS.Model.CategoryPO;
import com.IMS.Service.CategoryService;
import com.IMS.Types.CategoryVO;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	private CategoryDao categoryDao;
	
	@Override
	public String addCategory(CategoryVO categoryVO) {
		// TODO Auto-generated method stub
		try {
			CategoryPO categoryPO = new CategoryPO();
			
			categoryPO.setCategoryId(categoryVO.getCategoryId());
			categoryPO.setCategoryName(categoryVO.getCategoryName());
			categoryDao.save(categoryPO);
			
			return "Category Added.....";
			
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updateCategory(CategoryVO categoryVO)throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = categoryDao.updateCategoryDao(categoryVO);
			if(updateResult != 0) {
				return "Category Updated....";
			}
			else {
				throw new Exception("Category no updated");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteCategory(Integer categoryId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<CategoryPO> optional = categoryDao.findById(categoryId);
			if(optional.get() != null) {
				categoryDao.deleteById(categoryId);
				return "Category Deleted...";
			}else {
				throw new Exception("Category not found");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public CategoryVO fetchCategoryByIdService(Integer categoryId) throws Exception {
		// TODO Auto-generated method stub
		
		try {
		Optional<CategoryPO> optional = categoryDao.findById(categoryId);
			CategoryPO categoryPO = optional.get();
			if(categoryPO != null) {
				CategoryVO categoryVO = new CategoryVO();
				
				categoryVO.setCategoryId(categoryPO.getCategoryId());
				categoryVO.setCategoryName(categoryPO.getCategoryName());
				
				return categoryVO;
			}else {
				throw new Exception("Category not found");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<CategoryVO> fetchAllCategoryService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<CategoryPO> categoryPO = categoryDao.findAll();
			List<CategoryVO> categoryVO = new ArrayList<>();
			
			for(CategoryPO catePO : categoryPO) {
				categoryVO.add(new CategoryVO(catePO.getCategoryId(),catePO.getCategoryName()));
			}
			return categoryVO;
		}
		catch(Exception e) {
			throw new Exception (e.getMessage());
		}
	}

}
