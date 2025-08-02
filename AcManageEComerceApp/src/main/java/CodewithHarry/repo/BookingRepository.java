package CodewithHarry.repo;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import CodewithHarry.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser_Id(Long userId);
}
