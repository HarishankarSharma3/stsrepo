package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entites.Address;

public interface AddressRepo extends JpaRepository<Address, Long> {

}
