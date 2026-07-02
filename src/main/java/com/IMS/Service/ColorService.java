package com.IMS.Service;

import java.util.List;

import com.IMS.Types.ColorVO;

public interface ColorService {
	
	public String addColor(ColorVO colorVO);
	public String updateColor(ColorVO colorVO) throws Exception;
	public String deleteColor(Integer colorId) throws Exception;
	public ColorVO fetchColorByIdService(Integer colorId) throws Exception;
	public List<ColorVO> fetchAllColorService() throws Exception;

}
