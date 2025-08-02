package CodewithHarry.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.entities.Employee;
import CodewithHarry.repo.EmployeeRepo;
import CodewithHarry.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepo repo;

	@Override
	public Employee saveEmployee(Employee employee) {
		employee = repo.save(employee);
		String rid="RID"+String.format("%06d", employee.getId());
		employee.setRegistationId(rid);
		
		return repo.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> list = repo.findAll();
		return list;
	}

	@Override
	public void deleteEmployee(Integer id) {
		repo.deleteById(id);
	}

	@Override
	public Employee getOneEmployee(Integer id) {
		Optional<Employee> opt = repo.findById(id);
		if (opt.isPresent()) {
			Employee e = opt.get();
			return e;
		}
		return null;

	}

	@Override
	public void updateEmployee(Employee e) {
		repo.save(e);

	}

}
