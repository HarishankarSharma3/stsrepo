package CodewithHarry.bean;



import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import CodewithHarry.master.LocationDAo;



@Controller
public class RegController {
	@Autowired
	regBean RegBean;
	@Autowired
	LocationDAo locationDAo;
	@Autowired
	RegDTO  regDTO ;
	@RequestMapping(value="save", method = RequestMethod.POST)
public String getRegDetail(@ModelAttribute("k")regBean RegBean) 
	{
		BeanUtils.copyProperties(RegBean, regDTO);
		if( locationDAo.save(regDTO)>0) {
			return "s";
		}
		else {
			return "F";
		}
	
}
}
