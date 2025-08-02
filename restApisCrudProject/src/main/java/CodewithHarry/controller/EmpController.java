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

import CodewithHarry.entity.Emp;
import CodewithHarry.services.EmpServices;

@RestController
@RequestMapping("/apis/emps")
public class EmpController {

	@Autowired
	private EmpServices empServices;

	// CREATE Emp
	@PostMapping("/")
	public ResponseEntity<Emp> createEmp(@RequestBody Emp emp) {
		Emp createEmp = this.empServices.createEmp(emp);
		return new ResponseEntity<>(createEmp, HttpStatus.CREATED);
	}

	// UPDATE Emp
	@PutMapping("/{empId}")
	public ResponseEntity<Emp> updateEmp(@RequestBody Emp emp, @PathVariable("empId") Integer eid) {
		Emp updateEmp = this.empServices.updateEmp(emp, eid);
		return new ResponseEntity<>(updateEmp, HttpStatus.OK);
	}

	// DELETE Emp
	@DeleteMapping("/{empId}")
	public ResponseEntity<Emp> deleteEmp(@PathVariable Integer empId) {
		this.empServices.deleteEmp(empId);
		return new ResponseEntity<Emp>(HttpStatus.OK);
	}

// single Emp get
	@GetMapping("/{empId}")
	public ResponseEntity<Emp> getSingleEmp(@PathVariable Integer empId) {
		return new ResponseEntity<Emp>((this.empServices.getEmpById(empId)), HttpStatus.OK);
	}

	// get All Emp
	@GetMapping("/")
	public ResponseEntity<List<Emp>> getAllEmp() {
		return new ResponseEntity<List<Emp>>((this.empServices.getAllEmps()), HttpStatus.OK);
	}
}
