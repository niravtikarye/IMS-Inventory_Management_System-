package com.IMS.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.StockDao;
import com.IMS.Model.StockPO;
import com.IMS.Service.StockService;
import com.IMS.Types.StockVO;

@Service
public class StockServiceImpl implements StockService {

	@Autowired
	private StockDao stockDao;
	
	@Override
	public String addStock(StockVO stockVO) {
		// TODO Auto-generated method stub
		try {
			StockPO stockPO = new StockPO();
			
			stockPO.setSrNo(stockVO.getSrNo());
			stockPO.setProductId(stockVO.getProductId());
			stockPO.setColorId(stockVO.getColorId());
			stockPO.setQuantity(stockVO.getQuantity());
			stockDao.save(stockPO);
			
			return "Stock Added.....";
			
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updateStock(StockVO stockVO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = stockDao.updateProductDao(stockVO);
			if(updateResult != 0) {
				return "Stock Updated..";
			}
			else {
				throw new Exception("Stock not updated...");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteStock(Integer stockId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<StockPO> optional = stockDao.findById(stockId);
			if(optional.get() != null) {
				stockDao.deleteById(stockId);
				return "Stock Deleted..";
			}
			else {
				throw new Exception("Stock not Found...");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public StockVO fetchStockByIdService(Integer stockId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<StockPO> optional = stockDao.findById(stockId);
			StockPO stockPO = optional.get();
			if(stockPO != null) {
				StockVO stockVO = new StockVO();
				
				stockVO.setSrNo(stockPO.getSrNo());
				stockVO.setProductId(stockPO.getProductId());
				stockVO.setColorId(stockPO.getColorId());
				stockVO.setQuantity(stockPO.getQuantity());
				
				return stockVO;
				}
			else {
				throw new Exception("Stock not Found...");
			}
		}
			catch(Exception e) {
				throw new Exception(e.getMessage());
			}
	}

	@Override
	public List<StockVO> fetchAllStockService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<StockPO> stockPO = stockDao.findAll();
			List<StockVO> stockVO = new ArrayList<>();
			
			for(StockPO stkPO : stockPO) {
				stockVO.add(new StockVO(stkPO.getSrNo(),stkPO.getProductId(),stkPO.getColorId(),stkPO.getQuantity()));
			}
			return stockVO;
		}
		catch(Exception e) {
			throw new Exception (e.getMessage());
		}
	}

}
