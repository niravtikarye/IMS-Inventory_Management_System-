package com.IMS.Service;

import java.util.List;

import com.IMS.Types.ProductVO;

public interface ProductService {

	public String addProductService(ProductVO productVO);
	public String updateProductService(ProductVO productVO) throws Exception;
	public String deleteProductService(Integer productId) throws Exception;
	public ProductVO fetchProductByIdService(Integer productId) throws Exception;
	public List<ProductVO> fetchAllProductService() throws Exception;
}
