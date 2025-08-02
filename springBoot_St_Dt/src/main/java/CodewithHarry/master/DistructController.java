package CodewithHarry.master;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DistructController {
	@Autowired
	LocationDAo locationDAo;
	
	@RequestMapping(value = "distList" ,method = RequestMethod.GET)
	
	public List<DistDTO>  getdistrictList(@ModelAttribute("stCode")String stcode) {
		List<DistDTO> list = locationDAo.getdistttList(stcode);
		
		return list;
	//http://localhost:1001/
		
	}
	@RequestMapping(value="k",method = RequestMethod.POST)
	public List<DistDTO> getData(@ModelAttribute("stCode")String stcode) {
		List<DistDTO> list = locationDAo.getdistttList(stcode);
		return list;

	}
	}

 
