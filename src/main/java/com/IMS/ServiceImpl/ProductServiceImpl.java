package com.IMS.ServiceImpl;


//import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;

import com.IMS.Dao.ProductDao;
import com.IMS.Model.ProductPO;
import com.IMS.Service.ProductService;
import com.IMS.Types.ProductVO;
//import com.IMS.Utils.ProductImageUitls;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductDao productDao;
	
//	public String uploadImage(MultipartFile imageFile) throws IOException {
//        ProductPO productImage = new ProductPO();        
//        productImage.setImage(ProductImageUitls.compressImage(imageFile.getBytes()));
//
//        //imageRepository.save(imageToSave);
//        return "file uploaded successfully : " + imageFile.getOriginalFilename();
//    }
	
	@Override
	public String addProductService(ProductVO productVO) {
		// TODO Auto-generated method stub
		try {
		ProductPO productPO = new ProductPO();
		productPO.setProductId(productVO.getProductId());
		productPO.setProductName(productVO.getProductName());
		productPO.setSalesPrice(productVO.getSalesPrice());
		productPO.setPurchasePrice(productVO.getPurchasePrice());
		productPO.setCategoryId(productVO.getCategoryId());
		productPO.setHsnCode(productVO.getHsnCode());
		productPO.setImage(productVO.getImage());
		
		productDao.save(productPO);
		return "Product Added....";
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updateProductService(ProductVO productVO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = productDao.updateProductDao(productVO);
			
			if(updateResult != 0) {
				return "Product Updated......";
			}
			else {
				throw new Exception("Product not updated..");
			}
		}
		
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteProductService(Integer productId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<ProductPO> optional = productDao.findById(productId);
			if(optional.get() != null) {
				productDao.deleteById(productId);
				return "Product Deleted....";
			}
			else {
				throw new Exception("Product Id not found..");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ProductVO fetchProductByIdService(Integer productId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<ProductPO> optional = productDao.findById(productId);
			ProductPO productPO = optional.get();
			if(productPO != null) {
				ProductVO productVO = new ProductVO();
			
				productVO.setProductId(productPO.getProductId());
				productVO.setProductName(productPO.getProductName());
				productVO.setSalesPrice(productPO.getSalesPrice());
				productVO.setPurchasePrice(productPO.getPurchasePrice());
				productVO.setCategoryId(productPO.getCategoryId());
				productVO.setHsnCode(productPO.getHsnCode());
				productVO.setImage(productPO.getImage());
				
				return productVO;
			}
			else {
				throw new Exception("Product Id not found");
			}
			
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<ProductVO> fetchAllProductService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<ProductPO> productPO = productDao.findAll();
			List<ProductVO> productVO = new ArrayList<>();
			for(ProductPO prodPO : productPO) {
				productVO.add(new ProductVO(prodPO.getProductId(),prodPO.getProductName(),prodPO.getSalesPrice(),
						prodPO.getPurchasePrice(),prodPO.getCategoryId(),prodPO.getHsnCode(),prodPO.getImage()));
			}
			
			return productVO;
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

}
