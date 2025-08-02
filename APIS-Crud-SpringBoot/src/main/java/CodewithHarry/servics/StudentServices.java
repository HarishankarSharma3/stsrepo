package CodewithHarry.servics;

import java.util.List;

import CodewithHarry.entity.Student;


public interface StudentServices {
	Student createStudent(Student student);

	Student updateStudent(Student student, Integer student_Id);

	Student getStudentById(Integer student_Id);


    List<Student> getAllStudents();

    void deleteStudent(Integer student_Id);
}
