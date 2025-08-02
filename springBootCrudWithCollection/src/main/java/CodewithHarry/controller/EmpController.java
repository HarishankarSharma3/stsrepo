package CodewithHarry.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entity.Emp;

@RestController
@RequestMapping("/apis/emps")
public class EmpController {

	private Map<Long, Emp> john = new HashMap<>();
	
	//insert
	@PostMapping("/")
	public boolean createEmp(@RequestBody Emp emp) {
		john.put(emp.getId(), emp);
		return true;
		
		
	}
	//single get
	@GetMapping("id/{fid}")
	public Emp getSingleId(@PathVariable Long fid) {
		return john.get(fid);
		
	}
	//get alll
	
	@GetMapping("/")
	public List<Emp> getall()
	{
		
		return new ArrayList<>(john.values());
		
	}
	
	

}
