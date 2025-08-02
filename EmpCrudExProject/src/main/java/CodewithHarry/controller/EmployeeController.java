package CodewithHarry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import CodewithHarry.entities.Employee;
import CodewithHarry.service.EmployeeService;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired
private EmployeeService employeeService;

	/***
	 * If End user enters /register in addressbar
	 * this method is called and loads 
	 * EmployeeRegister.html page from /template folder
	 */
	@GetMapping("/register")
	public String showRegister() {
		return "EmployeeRegister";
	}
	
	/**
	 * On Form Submit (/save+POST), Read data as Object using @ModelAttribute
	 * Call service layer with object, read ID back
	 * Create message as String
	 * use Model memory, send message to UI
	 * Return back to EmployeeRegister.html
	 */
	@PostMapping("/save")
	public String saveEmployee(
			@ModelAttribute Employee employee,
			Model model) 
	{
		System.out.println(model.getClass().getName());
		Integer id = employeeService.saveEmployee(employee);
		String message = "Employee '"+id+"' Created";
		
		model.addAttribute("message", message);
		return "EmployeeRegister";
	}
	/****
	 * Fetch data from DB using service
	 * send data to UI using Model
	 * Return to EmployeeData.html
	 */
	@GetMapping("/all")
	public String viewAllEmployees(Model model) {
		List<Employee> list = employeeService.getAllEmployees();
		model.addAttribute("list", list);
		return "EmployeeData";
	}
	@GetMapping("/delete")
	public String deleteEmployee(
			@RequestParam Integer id,
			Model model) {
		
		
		employeeService.deleteEmployee(id);
		String message = "Employee '"+id+"' Deleted";
		model.addAttribute("message", message);
		
		//get latest data
		List<Employee> list = employeeService.getAllEmployees();
		model.addAttribute("list", list);
		return "EmployeeData";
		
		
	}
	
	@GetMapping("/edit")
	public String showEmployeeEdit(
			@RequestParam Integer id,
			Model model
			) 
	{
		//load object from DB
		Employee employee = employeeService.getOneEmployee(id);
		//send object to UI
		model.addAttribute("employee", employee);
		//return to View page
		return "EmployeeEdit";
	}
	@PostMapping("/update")
	public String updateEmployee(
			@ModelAttribute Employee employee
			) 
	{
		employeeService.updateEmployee(employee);
		return "redirect:all";
	}

}
