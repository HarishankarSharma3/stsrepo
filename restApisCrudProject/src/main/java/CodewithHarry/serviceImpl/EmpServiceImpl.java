package CodewithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import CodewithHarry.entity.Emp;
import CodewithHarry.exception.ResourceNotFoundException;
import CodewithHarry.repo.EmpRepo;
import CodewithHarry.services.EmpServices;

@Service
public class EmpServiceImpl implements EmpServices {

	@Autowired
	private EmpRepo empRepo;

	@Override
	public Emp createEmp(Emp emp) {
		Emp empSave = this.empRepo.save(emp);
		return empSave;
	}

	@Override
	public Emp updateEmp(Emp emp, Integer empId) {
		Emp em = this.empRepo.findById(empId).orElseThrow(() -> new ResourceNotFoundException("Emp", "EmpId", empId));
		em.setName(emp.getName());
		em.setEmailId(emp.getEmailId());
		em.setPassword(emp.getPassword());
		em.setContactNumber(emp.getContactNumber());
		em.setAddress(emp.getAddress());
		em.setJobTitle(emp.getJobTitle());
		em.setAbout(emp.getAbout());
		Emp updateEmp = this.empRepo.save(em);

		return updateEmp;
	}

	@Override
	public Emp getEmpById(Integer empId) {
		Emp e = this.empRepo.findById(empId).orElseThrow(() -> new ResourceNotFoundException("Emp", "eid", empId));
		return e;
	}

	@Override
	public List<Emp> getAllEmps() {

		return this.empRepo.findAll();
	}

	@Override
	public void deleteEmp(Integer empId) {

		Emp empl = this.empRepo.findById(empId).orElseThrow(() -> new ResourceNotFoundException("Emp", "Id", empId));

		this.empRepo.delete(empl);
	}

}
