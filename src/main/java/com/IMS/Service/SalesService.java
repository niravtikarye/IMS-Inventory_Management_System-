package com.IMS.Service;

import java.util.List;

import com.IMS.Types.SalesVO;

public interface SalesService {
	
	public String addSalesService(SalesVO salesVO);
	public String updateSalesService(SalesVO salesVO) throws Exception;
	public String deleteSalesService(String invoiceNo)throws Exception;
	public SalesVO fetchSalesByIdService(String invoiceNo) throws Exception;
	public List<SalesVO> fetchAllSalesService() throws Exception;

}
