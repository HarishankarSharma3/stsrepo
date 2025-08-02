package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{

}
