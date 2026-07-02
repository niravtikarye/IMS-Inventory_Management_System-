package com.IMS.Resolver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.IMS.Service.ColorService;
import com.IMS.Types.ColorVO;

@Controller
public class ColorResolver {

	@Autowired ColorService colorService;
	
	@MutationMapping("addColor")
	public String addColorResolver(@Argument ColorVO colorVO) {
		return colorService.addColor(colorVO);
	}
	
	@MutationMapping("updateColor")
	public String updateColorResolver(@Argument ColorVO colorVO) throws Exception {
		try {
			return colorService.updateColor(colorVO);
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
	@MutationMapping("deleteColor")
	public String deleteColorResolver(@Argument Integer colorId) throws Exception {
		try {
			return colorService.deleteColor(colorId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	@QueryMapping("fetchColorById")
	public ColorVO fetchColorByIdResolver(@Argument Integer colorId) throws Exception {
		try {
			return colorService.fetchColorByIdService(colorId);
		}
		catch(Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	@QueryMapping("fetchAllColor")
	public List<ColorVO> fetchAllColor() throws Exception{
		return colorService.fetchAllColorService();
	}
}
