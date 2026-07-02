package com.IMS.Service;

import java.util.List;

import com.IMS.Types.StockVO;

public interface StockService {
	
	public String addStock(StockVO stockVO);
	public String updateStock(StockVO stockVO) throws Exception;
	public String deleteStock(Integer StockId) throws Exception;
	public StockVO fetchStockByIdService(Integer stockId) throws Exception;
	public List<StockVO> fetchAllStockService() throws Exception;

}
