package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entity.Donor;

public interface DonorRepository extends JpaRepository<Donor, Long> {}
