package CodewithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.entitiy.Employee;
import CodewithHarry.repo.EmployeeRepo;
import CodewithHarry.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeRepo employeeRepo;
	@Override
	public Employee createEmployee(Employee employee) {
		return  this.employeeRepo.save(employee);
	}
	@Override
	public Employee updateEmployee(Employee employee, Integer id) {
		Employee emp = this.employeeRepo.findById(id).orElseThrow(()-> new RuntimeException("Employee id not Found"+id));
		emp.setEmpName(employee.getEmpName());
		emp.setEmpDept(employee.getEmpDept());
		emp.setEmpProj(employee.getEmpProj());
		Employee updateddEmployee = this.employeeRepo.save(emp);
		
		return updateddEmployee;
	}

	@Override
	public Employee getSingleEmployee(Integer id) {
		Employee getEmployee = this.employeeRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Employee Id Not Found"+id));
		return getEmployee;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> getAllgetEmployee = this.employeeRepo.findAll();
		return getAllgetEmployee;
	}

	@Override
	public void deleteEmployee(Integer id) {
		Employee deleteEmployee = this.employeeRepo.findById(id).orElseThrow(()-> new RuntimeException("Employee id Not Found"+id));
		this.employeeRepo.delete(deleteEmployee);
	}

}
