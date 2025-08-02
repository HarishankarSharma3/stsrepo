package CodewithHarry.Controller;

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


import CodewithHarry.entity.Student;
import CodewithHarry.servics.StudentServices;

@RestController
@RequestMapping("/apiss/student")
public class StudentController {
	
	@Autowired
	private StudentServices studentServices;
	
	//create Student
	
	@PostMapping("/")
	public ResponseEntity<Student> createStudent(@RequestBody Student student)
	{
		 Student createdStudentt = this.studentServices.createStudent(student);
		return new ResponseEntity<>(createdStudentt,HttpStatus.CREATED);
		
	}
	
	//update Students
	@PutMapping("/{student_Id}")
	public ResponseEntity<Student> updatedStudent(@RequestBody Student student, @PathVariable ("student_Id")Integer student_Id)
	{
		Student updateStudent = this.studentServices.updateStudent(student, student_Id);
		return new ResponseEntity<>(updateStudent,HttpStatus.OK);
		
	}
	//delete Student
	@DeleteMapping("/{student_Id}")
	public ResponseEntity<Student> deleteStudent(@PathVariable Integer student_Id)
	
	{
		this.studentServices.deleteStudent(student_Id);
		return new ResponseEntity<Student>(HttpStatus.OK);
		
	}
	//get single Student
	

	@GetMapping("/{student_Id}")
	public ResponseEntity<Student> getSingleStudent(@PathVariable Integer student_Id)
	{
		
		return new ResponseEntity<Student>((this.studentServices.getStudentById(student_Id)),HttpStatus.OK);
		
	}
	//get all student
	@GetMapping("/")
	public ResponseEntity<List<Student>> getAllStudents()
	{
		
		return new ResponseEntity<List<Student>>((this.studentServices.getAllStudents()),HttpStatus.OK);
		
	}
	

}
