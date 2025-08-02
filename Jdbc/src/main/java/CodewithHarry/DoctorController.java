package CodewithHarry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping("/add")
    public String addDoctor(
        @RequestParam String name,
        @RequestParam String specialization,
        @RequestParam String photos
    ) {
        service.addDoctor(name, specialization, photos);
        return "Doctor added successfully!";
    }
}
