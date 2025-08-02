package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entites.Employee;

public interface EmployeeRepo extends JpaRepository<Employee , Long>{

}
