package CodewithHarry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entitiy.Employee;
import CodewithHarry.service.EmployeeService;

@RestController
@RequestMapping("api/register")
public class EmployeeController {

	@Autowired
	 private EmployeeService employeeService;
	
	//post
	@PostMapping("/")
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
		 Employee createemployee = this.employeeService.createEmployee(employee);
		return new ResponseEntity<Employee>(createemployee,HttpStatus.CREATED);
		
	}
	
	//put
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee,@PathVariable Integer id){
		Employee updateEmployee = this.employeeService.updateEmployee(employee, id);
		
		return new ResponseEntity<Employee>(updateEmployee,HttpStatus.OK);
		
	}
	
	//get single
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable Integer id){
		
		Employee singleEmployee = this.employeeService.getSingleEmployee(id);
		return new ResponseEntity<Employee>(singleEmployee, HttpStatus.OK);
		
	}
	
	//get All Employee
	@GetMapping("/")
	public ResponseEntity<List<Employee>> getAllEmployee(){
		
		List<Employee> allEmployee = this.employeeService.getAllEmployee();
		return new ResponseEntity<List<Employee>>(allEmployee, HttpStatus.OK);
		
		
		
	}
	//Delete Employee
	@DeleteMapping("/{id}")
	public ResponseEntity<Employee> deleteEmployee(@PathVariable Integer id){
		   this.employeeService.deleteEmployee(id);
		
		return new ResponseEntity<Employee>(HttpStatus.OK);
		
	}
	
}
