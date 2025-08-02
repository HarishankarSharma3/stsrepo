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
	private EmployeeRepo employeeRepo;
	
	public Integer saveEmployee(Employee employee) {
		employee = employeeRepo.save(employee);
		return employee.getId();
	}
	
	public List<Employee> getAllEmployees() {
		List<Employee> list = employeeRepo.findAll();
		return list;
	}

	@Override
	public void deleteEmployee(Integer id) {
		employeeRepo.deleteById(id);
		
	}

	@Override
	public Employee getOneEmployee(Integer id) {
		Optional<Employee> opt = employeeRepo.findById(id);
		if(opt.isPresent()) {
			Employee e = opt.get();
			return e;
		}
		// TODO : else throw exception Employee not found
		return null;
	}

	@Override
	public void updateEmployee(Employee e) {
		employeeRepo.save(e);
	}
}
