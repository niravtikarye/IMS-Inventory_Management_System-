package com.IMS.ServiceImpl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.PurchaseDao;
import com.IMS.Model.PurchasePO;
import com.IMS.Service.PurchaseService;
import com.IMS.Types.PurchaseVO;

@Service
public class PurchaseServiceImpl implements PurchaseService {

	@Autowired
	private PurchaseDao purchaseDao;
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	@Override
	public String addPurchaseService(PurchaseVO PurchaseVO) {
		// TODO Auto-generated method stub
		try {
			PurchasePO purchasePO = new PurchasePO();
			purchasePO.setInvoiceNo(PurchaseVO.getInvoiceNo());
			purchasePO.setVendorId(PurchaseVO.getVendorId());
			LocalDate billDate = LocalDate.parse(PurchaseVO.getBillDate(), formatter);
			purchasePO.setBillDate(billDate);
			purchasePO.setProductList(PurchaseVO.getProductList());
			purchasePO.setGst(PurchaseVO.getGst());
			purchasePO.setFreight(PurchaseVO.getFreight());
			purchasePO.setDiscount(PurchaseVO.getDiscount());
			purchasePO.setNetAmt(PurchaseVO.getNetAmt());
			purchasePO.setTotalAmt(PurchaseVO.getTotalAmt());
			purchasePO.setPaymentSts(PurchaseVO.getPaymentSts());
			
			purchaseDao.save(purchasePO);
			return "Purchase Invoice Added";
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updatePurchaseService(PurchaseVO purchaseVO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = purchaseDao.updatePurchaseDao(purchaseVO);
			if(updateResult != 0) {
				return "Purchase Invoice Updated";
			}
			else {
				throw new Exception("Purchase not updated..");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deletePurchaseService(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<PurchasePO> optional = purchaseDao.findById(invoiceNo);
			if(optional.get() != null) {
				purchaseDao.deleteById(invoiceNo);
				return "Purchase Invoice Deleted";
			}
			else {
				throw new Exception("Invoice not found");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public PurchaseVO fetchPurchaseByIdService(String invoiceNO) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<PurchasePO> optional =  purchaseDao.findById(invoiceNO);
			PurchasePO purchasePO = optional.get();
			if(purchasePO != null) {
				PurchaseVO purchaseVO = new PurchaseVO(purchasePO.getInvoiceNo(),purchasePO.getVendorId(),purchasePO.getBillDate().toString(),
						purchasePO.getProductList(),purchasePO.getGst(),purchasePO.getFreight(),purchasePO.getDiscount(),
						purchasePO.getNetAmt(),purchasePO.getTotalAmt(),purchasePO.getPaymentSts());
				return purchaseVO;
			}
			else {
				throw new Exception("Invoice not found");
			}
			
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<PurchaseVO> fetchAllPurchaseService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<PurchasePO> purchasePO = purchaseDao.findAll();
			List<PurchaseVO> purchaseVO = new ArrayList<>();
			for(PurchasePO purchase : purchasePO) {
				purchaseVO.add(new PurchaseVO(purchase.getInvoiceNo(),purchase.getVendorId(),purchase.getBillDate().toString(),
						purchase.getProductList(),purchase.getGst(),purchase.getFreight(),purchase.getDiscount(),
						purchase.getNetAmt(),purchase.getTotalAmt(),purchase.getPaymentSts()));
			}
			return purchaseVO;
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

}
