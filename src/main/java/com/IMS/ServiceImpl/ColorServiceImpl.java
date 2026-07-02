package com.IMS.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IMS.Dao.ColorDao;
import com.IMS.Model.ColorPO;
import com.IMS.Service.ColorService;
import com.IMS.Types.ColorVO;


@Service
public class ColorServiceImpl implements ColorService {

	@Autowired
	private ColorDao colorDao;
	
	@Override
	public String addColor(ColorVO colorVO) {
		// TODO Auto-generated method stub
		try {
			ColorPO colorPO = new ColorPO();
			
			colorPO.setColorId(colorVO.getColorId());
			colorPO.setColorName(colorVO.getColorName());
			colorDao.save(colorPO);
			
			return "Color Added.....";
			
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}

	@Override
	public String updateColor(ColorVO colorVO)throws Exception {
		// TODO Auto-generated method stub
		try {
			Integer updateResult = colorDao.updateColorDao(colorVO);
			if(updateResult != 0) {
				return "Color Updated....";
			}
			else {
				throw new Exception("Color not updated");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public String deleteColor(Integer colorId) throws Exception {
		// TODO Auto-generated method stub
		try {
			Optional<ColorPO> optional = colorDao.findById(colorId);
			if(optional.get() != null) {
				colorDao.deleteById(colorId);
				return "Color Deleted...";
			}
			else {
				throw new Exception("Color not found");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ColorVO fetchColorByIdService(Integer colorId) throws Exception {
		// TODO Auto-generated method stub
		
		try {
		Optional<ColorPO> optional = colorDao.findById(colorId);
		ColorPO colorPO = optional.get();
		
		if(colorPO != null) {
				ColorVO colorVO = new ColorVO();
				
				colorVO.setColorId(colorPO.getColorId());
				colorVO.setColorName(colorPO.getColorName());
				
				return colorVO;
			}
		else {
				throw new Exception("Color not found");
			}
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public List<ColorVO> fetchAllColorService() throws Exception {
		// TODO Auto-generated method stub
		try {
			List<ColorPO> colorPO = colorDao.findAll();
			List<ColorVO> colorVO = new ArrayList<>();
			
			for(ColorPO catePO : colorPO) {
				colorVO.add(new ColorVO(catePO.getColorId(),catePO.getColorName()));
			}
			return colorVO;
		}
		catch(Exception e) {
			throw new Exception (e.getMessage());
		}
	}

}
