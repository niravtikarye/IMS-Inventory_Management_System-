package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.VendorService;
import com.IMS.Types.VendorVO;

@Controller
public class VendorResolver {

	@Autowired
	private VendorService vendorService;

	@MutationMapping("addVendor")
	public String addVendorResolver(@Argument VendorVO vendorVO) {
		return vendorService.addVendorService(vendorVO);
	}
	
	@QueryMapping("fetchVendorById")
	public VendorVO fetchVendorByIdResolver(@Argument Integer vendorId) throws Exception{
		try {
			return vendorService.fetchVendorByIdService(vendorId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage()) ;
		}
	}
	
	@MutationMapping("updateVendor")
	public String updateVendorResolver(@Argument VendorVO vendorVO)throws Exception {
		try {
			return vendorService.updateVendorService(vendorVO);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage()) ;
		}
	}
	
	@MutationMapping("deleteVendor")
	public String deleteVendorResolver(@Argument Integer vendorId)throws Exception {
		try {
			return vendorService.deleteVendorService(vendorId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage()) ;
		}
	}
	
	@QueryMapping("fetchAllVendor")
	public List<VendorVO> fetchAllVendorResolver() throws Exception{
		return vendorService.fetchAllVendorService();
	}
}
