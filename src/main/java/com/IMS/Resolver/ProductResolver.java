package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.ProductService;
import com.IMS.Types.ProductVO;

@Controller
public class ProductResolver {
	@Autowired
	private ProductService productService;
	
	@MutationMapping("addProduct")
	public String addProductResolver(@Argument ProductVO productVO) {
		return productService.addProductService(productVO);
	}
	
	@MutationMapping("updateProduct")
	public String updateProductResolver(@Argument ProductVO productVO) throws Exception {
		try {
			return productService.updateProductService(productVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@MutationMapping("deleteProduct")
	public String deleteProductResolver(@Argument Integer productId) throws Exception{
		try {
			return productService.deleteProductService(productId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchProductById")
	public ProductVO fetchProductByIdResolver(@Argument Integer productId) throws Exception {
		try {
			return productService.fetchProductByIdService(productId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllProduct")
	public List<ProductVO> fetchAllProductResolver() throws Exception{
		return productService.fetchAllProductService();
	}
	
}
