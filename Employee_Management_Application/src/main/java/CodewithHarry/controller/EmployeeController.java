package CodewithHarry.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import CodewithHarry.entities.Employee;
import CodewithHarry.service.EmployeeService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired  // Added missing annotation
	private EmployeeService service;
	
	@GetMapping("/register")
	public String showRegister() {
		return "EmployeeRegister";
	}
	@PostMapping("/save")
	public String saveEmployee(
	    @Valid @ModelAttribute Employee employee,
	    BindingResult result,
	    Model model) {

	    if (result.hasErrors()) {
	        return "EmployeeRegister"; // return with validation errors
	    }

	    // Step 1: Generate UUID-based Registration ID
	    String rid = "RID-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	    employee.setRegistationId(rid);  // Set RID before saving

	    // Step 2: Save employee
	    Employee savedEmployee = service.saveEmployee(employee);

	    // Step 3: Add success message to model
	    model.addAttribute("message", "Employee '" + rid + "' Created Successfully");

	    return "EmployeeRegister";
	}
	
	@GetMapping("/all")
	public String viewAllEmployees(Model model) {
		List<Employee> list = service.getAllEmployees();
		model.addAttribute("list", list);
		return "EmployeeData";
	}
	
	@GetMapping("/delete")
	public String deleteEmployee(@RequestParam Integer id, Model model) {
	    Employee emp = service.getOneEmployee(id);
	    if (emp != null) {
	        service.deleteEmployee(id);
	        model.addAttribute("message", "Employee '" + id + "' Deleted");
	    } else {
	        model.addAttribute("message", "Employee Not Found");
	    }

	    List<Employee> list = service.getAllEmployees();
	    model.addAttribute("list", list);
	    return "EmployeeData";
	}

	
	@GetMapping("/edit")
	public String showEmployeeEdit(
			@RequestParam Integer id,
			Model model) {
		//load object from DB
		Employee employee = service.getOneEmployee(id);
		//send object to UI
		model.addAttribute("employee", employee);
		//return to View page
		return "EmployeeEdit";
	}
	
	@PostMapping("/update")
	public String updateEmployee(
	        @ModelAttribute Employee employee,
	        RedirectAttributes attributes) {
	    service.updateEmployee(employee);
	    attributes.addFlashAttribute("message", "Employee Updated Successfully");
	    return "redirect:all";
	}
}