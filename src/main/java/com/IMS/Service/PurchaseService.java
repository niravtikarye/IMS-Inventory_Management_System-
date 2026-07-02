package com.IMS.Service;

import java.util.List;

import com.IMS.Types.PurchaseVO;

public interface PurchaseService {
	
	public String addPurchaseService(PurchaseVO purchaseVO);
	public String updatePurchaseService(PurchaseVO purchaseVO) throws Exception;
	public String deletePurchaseService(String purchaseId) throws Exception;
	public PurchaseVO fetchPurchaseByIdService(String invoiceNo) throws Exception;
	public List<PurchaseVO> fetchAllPurchaseService() throws Exception;

}
