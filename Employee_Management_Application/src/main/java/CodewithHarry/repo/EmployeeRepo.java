package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entities.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

}
