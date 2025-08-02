package CodewithHarry.master;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Distinterface extends JpaRepository<DistDTO, String> {
	List<DistDTO>getDistDTOListByStCode(String stcode);
}
