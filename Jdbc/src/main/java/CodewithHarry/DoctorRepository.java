package CodewithHarry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DoctorRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int insertDoctor(String name, String specialization, String photos) {
        String sql = "INSERT INTO doctor (name, specialization, photos) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, name, specialization, photos);
    }
}

