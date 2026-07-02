package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.StockService;
import com.IMS.Types.StockVO;

@Controller
public class StockResolver {

	@Autowired StockService stockService;
	
	@MutationMapping("addStock")
	public String addStockResolver(@Argument StockVO stockVO) {
		return stockService.addStock(stockVO);
	}
	
	@MutationMapping("updateStock")
	public String updateStockResolver(@Argument StockVO stockVO) throws Exception {
		try {	
			return stockService.updateStock(stockVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@MutationMapping("deleteStock")
	public String deleteStockResolver(@Argument Integer stockId) throws Exception {
		try {
			return stockService.deleteStock(stockId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@QueryMapping("fetchStockById")
	public StockVO fetchStockByIdResolver(@Argument Integer stockId) throws Exception {
		try {	
			return stockService.fetchStockByIdService(stockId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllStock")
	public List<StockVO> fetchAllStock() throws Exception{
		return stockService.fetchAllStockService();
	}
}
