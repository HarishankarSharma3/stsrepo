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
import CodewithHarry.services.EmpService;




@RestController
@RequestMapping("/apis/emps")
public class EmpController {
	@Autowired
	private EmpService empService;

	// crate User
	@PostMapping("/")
	public ResponseEntity<Emp> createEmp(@RequestBody Emp emp) {
		Emp createdEmp = this.empService.createEmp(emp);
		return new ResponseEntity<>(createdEmp, HttpStatus.CREATED);

	}

	// put -update user

	@PutMapping("/{empId}")
	public ResponseEntity<Emp> updateUser(@RequestBody Emp emp, @PathVariable("empId") Integer eid) {
		Emp updatedEmp = this.empService.updateEmp(emp, eid);
		return new ResponseEntity<>(updatedEmp, HttpStatus.OK);
	}

	// delete user
	@DeleteMapping("/{empId}")
	public ResponseEntity<Emp> deleteEmp(@PathVariable Integer empId) {
		this.empService.deleteEmp(empId);
		return new ResponseEntity<Emp>(HttpStatus.OK);
	}

	// get user
	@GetMapping("/")
	public ResponseEntity<List<Emp>> getAllEmps() {
		return new ResponseEntity<List<Emp>>((this.empService.getAllEmps()), HttpStatus.OK);
	}

	@GetMapping("/{empId}")
	public ResponseEntity<Emp> getSingleEmp(@PathVariable Integer empId) {
		return new ResponseEntity<Emp>((this.empService.getEmpById(empId)), HttpStatus.OK);
	}
}
