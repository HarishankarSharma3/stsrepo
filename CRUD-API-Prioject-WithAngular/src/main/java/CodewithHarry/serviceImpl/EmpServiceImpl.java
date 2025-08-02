package CodewithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.Repo.EmpRepo;

import CodewithHarry.entity.Emp;
import CodewithHarry.exception.ResourceNotFoundException;
import CodewithHarry.services.EmpService;

@Service
public class EmpServiceImpl implements EmpService {

	@Autowired
	private EmpRepo empRepo;
	@Override
	public Emp createEmp(Emp emp) {
		Emp savedEmp = this.empRepo.save(emp);
		return savedEmp;
	}

	@Override
	public Emp updateEmp(Emp emp, Integer empId) {
	Emp e = this.empRepo.findById(empId).orElseThrow(()-> new ResourceNotFoundException("Emp", "empId", empId));
	  e.setName(emp.getName());
	  e.setContactNumber(emp.getContactNumber());
	  e.setEmailId(emp.getEmailId());
	  e.setPassword(emp.getPassword());
	  e.setDepartment(emp.getDepartment());
	  e.setRole(emp.getRole());
	  e.setDescription(emp.getDescription());
	  Emp updateEmp = this.empRepo.save(e);
	
	return updateEmp;
	}

	@Override
	public Emp getEmpById(Integer empId) {
		Emp ee = this.empRepo.findById(empId).orElseThrow(() -> new ResourceNotFoundException("Emp", "eid", empId));
		return ee;

	}

	@Override
	public List<Emp> getAllEmps() {
		
		return this.empRepo.findAll();
	}

	@Override
	public void deleteEmp(Integer empId) {

		Emp eee = this.empRepo.findById(empId)
				.orElseThrow(() -> new ResourceNotFoundException("Emp", "Id", empId));
		this.empRepo.delete(eee);

		
	}

}
