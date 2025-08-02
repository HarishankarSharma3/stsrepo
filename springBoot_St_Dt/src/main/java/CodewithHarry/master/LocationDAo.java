package CodewithHarry.master;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import CodewithHarry.bean.RegDTO;
import CodewithHarry.bean.RegInterface;


@Repository
public class LocationDAo {
	@Autowired
	StateInterface StateInterface;
	@Autowired
	Distinterface distinterface;
	@Autowired
	RegInterface regInterface;
	public List<StateDto> getstateList() {
		List<StateDto>list = StateInterface.findAll();
		return list;
	}
	public	List<DistDTO> getdistttList(String dcode) {
		List<DistDTO> list= distinterface.getDistDTOListByStCode(dcode);
		return list;
	}
	public int save ( RegDTO  regDTO) {
		RegDTO	i=regInterface.save(regDTO);
	//RegDTO i = regInterface.save(regDTO);
	if(i.getRid()>0)
		return 1;
		return 0;
		
	}
}
