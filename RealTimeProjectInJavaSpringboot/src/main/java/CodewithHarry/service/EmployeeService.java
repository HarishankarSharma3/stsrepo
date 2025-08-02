package CodewithHarry.service;

import java.util.List;

import CodewithHarry.entitiy.Employee;

public interface EmployeeService {
	
	//create
	
	Employee createEmployee(Employee employee);
	
	//update 
	
	Employee updateEmployee(Employee employee, Integer id);
	//get
	Employee getSingleEmployee(Integer id);
	
	//get all
	
	List<Employee> getAllEmployee();
	
	//delete
	
	void deleteEmployee(Integer id);

}
