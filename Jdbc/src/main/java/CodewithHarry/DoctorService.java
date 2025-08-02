package CodewithHarry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repository;

    public void addDoctor(String name, String specialization, String photos) {
        repository.insertDoctor(name, specialization, photos);
    }
}
