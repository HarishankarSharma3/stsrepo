package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entity.Emp;

public interface EmpRepo extends JpaRepository<Emp, Integer> {

}
