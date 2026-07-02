package com.IMS.ServiceImpl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.SalesDao;
import com.IMS.Model.SalesPO;
import com.IMS.Service.SalesService;
import com.IMS.Types.SalesVO;

@Service
public class SalesServiceImpl implements SalesService {

	@Autowired
	private SalesDao salesDao;
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	@Override
	public String addSalesService(SalesVO salesVO) {
		// TODO Auto-generated method stub
		try {
			SalesPO salesPO = new SalesPO();
			salesPO.setInvoiceNo(salesVO.getInvoiceNo());
			salesPO.setCustomerId(salesVO.getCustomerId());
			LocalDate billDate = LocalDate.parse(salesVO.getBillDate(), formatter);
			salesPO.setBillDate(billDate);
			salesPO.setProductList(salesVO.getProductList());
			salesPO.setGst(salesVO.getGst());
			salesPO.setFreight(salesVO.getFreight());
			salesPO.setDiscount(salesVO.getDiscount());
			salesPO.setNetAmt(salesVO.getNetAmt());
			salesPO.setTotalAmt(salesVO.getTotalAmt());
			salesPO.setPaymentSts(salesVO.getPaymentSts());
			
			salesDao.save(salesPO);
			return "Sales Invoice Added";
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updateSalesService(SalesVO salesVO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = salesDao.updateSalesDao(salesVO);
			if(updateResult != 0) {
				return "Sales Invoice Updated";
			}
			else {
				throw new Exception("Invoice not updated..");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteSalesService(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<SalesPO> optional = salesDao.findById(invoiceNo);
			if(optional.get() != null) {
				salesDao.deleteById(invoiceNo);
				return "Sales Invoice Deleted";
			}
			else {
				throw new Exception("Invoice not Found...");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public SalesVO fetchSalesByIdService(String invoiceNO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<SalesPO> optional =  salesDao.findById(invoiceNO);
			SalesPO salesPO = optional.get();
			if(salesPO != null) {
			SalesVO salesVO = new SalesVO(salesPO.getInvoiceNo(),salesPO.getCustomerId(),salesPO.getBillDate().toString(),
					salesPO.getProductList(),salesPO.getGst(),salesPO.getFreight(),salesPO.getDiscount(),
					salesPO.getNetAmt(),salesPO.getTotalAmt(),salesPO.getPaymentSts());
			
			return salesVO;
			}
			else {
				throw new Exception("Invoice not Found...");
			}
			
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<SalesVO> fetchAllSalesService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<SalesPO> salesPO = salesDao.findAll();
			List<SalesVO> salesVO = new ArrayList<>();
			for(SalesPO sale : salesPO) {
				salesVO.add(new SalesVO(sale.getInvoiceNo(),sale.getCustomerId(),sale.getBillDate().toString(),
						sale.getProductList(),sale.getGst(),sale.getFreight(),sale.getDiscount(),
						sale.getNetAmt(),sale.getTotalAmt(),sale.getPaymentSts()));
			}
			return salesVO;
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

}
