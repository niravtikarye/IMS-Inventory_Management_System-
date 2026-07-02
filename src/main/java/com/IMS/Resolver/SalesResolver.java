package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.SalesService;
import com.IMS.Types.SalesVO;

@Controller
public class SalesResolver {

	@Autowired SalesService salesService;
	
	@MutationMapping("addSales")
	public String addSalesResolver(@Argument SalesVO salesVO) {
		return salesService.addSalesService(salesVO);
	}
	
	@MutationMapping("updateSales")
	public String updateSalesResolver(@Argument SalesVO salesVO) throws Exception {
		try {
			return salesService.updateSalesService(salesVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@MutationMapping("deleteSales")
	public String deleteSalesResolver(@Argument String invoiceNo) throws Exception {
		try {
			return salesService.deleteSalesService(invoiceNo);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@QueryMapping("fetchSalesById")
	public SalesVO fetchSalesByIdResolver(@Argument String invoiceNo) throws Exception {
		try {
			return salesService.fetchSalesByIdService(invoiceNo);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllSales")
	public List<SalesVO> fetchAllSalesResolver() throws Exception{
		return salesService.fetchAllSalesService();
	}
}
