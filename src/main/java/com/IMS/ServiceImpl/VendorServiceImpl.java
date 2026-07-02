package com.IMS.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.IMS.Dao.VendorDao;

import com.IMS.Model.VendorPO;
import com.IMS.Service.VendorService;

import com.IMS.Types.VendorVO;

@Service
public class VendorServiceImpl implements VendorService {
	
	@Autowired
	private VendorDao vendorDao;

	@Override
	public String addVendorService(VendorVO vendorVO) {
		// TODO Auto-generated method stub
		try
		{
			VendorPO vendorPO = new VendorPO();
			vendorPO.setVendorId(vendorVO.getVendorId());
			vendorPO.setAddress(vendorVO.getAddress());
			vendorPO.setBankAcNo(vendorVO.getBankAcNo());
			vendorPO.setGstNo(vendorVO.getGstNo());
			vendorPO.setIfscCode(vendorVO.getIfscCode());
			vendorPO.setMobileNo(vendorVO.getMobileNo());
			vendorPO.setNameOnPassbook(vendorVO.getNameOnPassbook());
			vendorPO.setPartyName(vendorVO.getPartyName());
			vendorDao.save(vendorPO);
			
			return "Vendor Added...!";
			
		}
		catch (Exception e) {
			// TODO: handle exception
			return e.toString();
		}
	}

	@Override
	public VendorVO fetchVendorByIdService(Integer vendorId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<VendorPO> optioanal = vendorDao.findById(vendorId);
			VendorPO vendPO = optioanal.get();
				if(vendPO != null) {	
					VendorVO vendVO = new VendorVO();
					vendVO.setVendorId(vendPO.getVendorId());
					vendVO.setAddress(vendPO.getAddress());
					vendVO.setBankAcNo(vendPO.getBankAcNo());
					vendVO.setGstNo(vendPO.getGstNo());
					vendVO.setIfscCode(vendPO.getIfscCode());
					vendVO.setMobileNo(vendPO.getMobileNo());
					vendVO.setNameOnPassbook(vendPO.getNameOnPassbook());
					vendVO.setPartyName(vendPO.getPartyName());	
					
					return vendVO;
				}
				else {
					throw new Exception("Vendor id not found") ;
				}
			}
			catch(Exception e) {
				throw new Exception(e.getMessage());
			}
	}

	@Override
	public String updateVendorService(VendorVO vendorVO) throws Exception {
		// TODO Auto-generated method stub
		try {
			
			Integer updateResult = vendorDao.updateVendorDao(vendorVO);
				if(updateResult != 0) {
					return "Data Updated....";
				}
				else {
					throw new Exception("Vendor not updated....") ;
				}
			}
			catch (Exception e) {
				// TODO: handle exception
				throw new Exception(e.getMessage()) ;
			}
	}

	@Override
	public String deleteVendorService(Integer vendorId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<VendorPO> optional = vendorDao.findById(vendorId);
			if(optional.get() != null) {
				vendorDao.deleteById(vendorId);
				return "Data Deleted...";
			}
			else {
				throw new Exception("Vendor id not found") ;
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage()) ;
		}
	}

	@Override
	public List<VendorVO> fetchAllVendorService() throws Exception {
		// TODO Auto-generated method stub
		
		try {
		
			List<VendorPO> vendorPO = vendorDao.findAll();
			List<VendorVO> vendorVO = new ArrayList<>();
			
			for (VendorPO vendPO : vendorPO) {
				vendorVO.add(new VendorVO(vendPO.getVendorId(), vendPO.getPartyName(), vendPO.getAddress(),
						vendPO.getMobileNo(), vendPO.getGstNo(), vendPO.getNameOnPassbook(), vendPO.getBankAcNo(),
						vendPO.getIfscCode()));
			}
			
			return vendorVO;
		}catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

}
