package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
