package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.PurchaseService;
import com.IMS.Types.PurchaseVO;

@Controller
public class PurchaseResolver {

	@Autowired PurchaseService purchaseService;
	
	@MutationMapping("addPurchase")
	public String addPurchaseResolver(@Argument PurchaseVO purchaseVO) {
		return purchaseService.addPurchaseService(purchaseVO);
	}
	
	@MutationMapping("updatePurchase")
	public String updatePurchaseResolver(@Argument PurchaseVO purchaseVO) throws Exception {
		try {
			return purchaseService.updatePurchaseService(purchaseVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@MutationMapping("deletePurchase")
	public String deletePurchaseResolver(@Argument String invoiceNo) throws Exception {
		try {
			return purchaseService.deletePurchaseService(invoiceNo);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@QueryMapping("fetchPurchaseById")
	public PurchaseVO fetchPurchaseByIdResolver(@Argument String invoiceNo) throws Exception {
		try {
			return purchaseService.fetchPurchaseByIdService(invoiceNo);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllPurchase")
	public List<PurchaseVO> fetchAllPurchaseResolver() throws Exception{
		return purchaseService.fetchAllPurchaseService();
	}
}
