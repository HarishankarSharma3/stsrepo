package CodewithHarry.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import CodewithHarry.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // JPQL Join Example
    @Query("SELECT o FROM Order o JOIN o.customer c WHERE c.name = :name")
    List<Order> findOrdersByCustomerName(@Param("name") String name);
}
