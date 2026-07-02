package com.IMS.Service;

import java.util.List;

import com.IMS.Types.VendorVO;

public interface VendorService {

	public String addVendorService(VendorVO vendorVO);
	public VendorVO fetchVendorByIdService(Integer vendorId) throws Exception;
	public String updateVendorService(VendorVO vendorVO)throws Exception;
	public String deleteVendorService(Integer vendorId) throws Exception;
	public List<VendorVO> fetchAllVendorService() throws Exception;

}
