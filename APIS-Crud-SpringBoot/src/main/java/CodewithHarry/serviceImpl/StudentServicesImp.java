package CodewithHarry.serviceImpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.exception.ResourceNotFoundException;

import CodewithHarry.entity.Student;
import CodewithHarry.repo.StudentRepo;
import CodewithHarry.servics.StudentServices;

@Service
public class StudentServicesImp implements StudentServices {

    @Autowired
    private StudentRepo studentRepo;
    @Override
    public Student createStudent(Student student) {
        
        return this.studentRepo.save(student);
    }

    @Override
    public Student updateStudent(Student student, Integer student_Id) {
        Student studt = this.studentRepo.findById(student_Id)
        .orElseThrow(() -> new ResourceNotFoundException
        ("Student", "studentId", student_Id));
        studt.setStudent_Name(student.getStudent_Name());
        studt.setStudent_Roll_No(student.getStudent_Roll_No());
        studt.setStudent_Class(student.getStudent_Class());
        studt.setStudent_Phone(student.getStudent_Phone());
        studt.setStudent_Email_id(student.getStudent_Email_id());
        studt.setStudent_Password(student.getStudent_Password());
        studt.setStudent_City(student.getStudent_City());
        studt.setStudent_Des(student.getStudent_Des());
        Student updatedStudents = this.studentRepo.save(studt);
        return updatedStudents;
    }

    @Override
    public Student getStudentById(Integer student_Id) {
        Student gettStudent = this.studentRepo.findById(student_Id).orElseThrow(()-> new ResourceNotFoundException("Student", "stId", student_Id));
        return gettStudent;
    }

    @Override
    public List<Student> getAllStudents() {
         
        return this.studentRepo.findAll();
    }

    @Override
    public void deleteStudent(Integer student_Id) {
        Student stttt = this.studentRepo.findById(student_Id).orElseThrow(()-> new ResourceNotFoundException("Student", "student_Id", student_Id));
        this.studentRepo.delete(stttt);
    }
}