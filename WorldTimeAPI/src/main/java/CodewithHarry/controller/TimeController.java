package CodewithHarry.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entity.TimeResponse;
import CodewithHarry.service.TimeService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow frontend to access the API
public class TimeController {

    @Autowired
    private TimeService timeService;

    @GetMapping("/time/{region}/{city}")
    public ResponseEntity<?> getTimeByZone(@PathVariable String region, @PathVariable String city) {
        try {
            String zone = region + "/" + city;
            Map<String, Object> timeData = timeService.getTimeByZone(zone);
            
            if (timeData != null) {
                TimeResponse response = new TimeResponse();
                response.setTimezone(timeData.get("timezone").toString());
                response.setDatetime(timeData.get("datetime").toString());
                response.setUnixtime(((Number) timeData.get("unixtime")).intValue());
                
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body("Invalid timezone: " + zone);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching time data: " + e.getMessage());
        }
    }

    // Alternative endpoint for direct timezone string
    @GetMapping("/time/{timezone}")
    public ResponseEntity<?> getTimeByTimezone(@PathVariable String timezone) {
        try {
            Map<String, Object> timeData = timeService.getTimeByZone(timezone);
            
            if (timeData != null) {
                TimeResponse response = new TimeResponse();
                response.setTimezone(timeData.get("timezone").toString());
                response.setDatetime(timeData.get("datetime").toString());
                response.setUnixtime(((Number) timeData.get("unixtime")).intValue());
                
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body("Invalid timezone: " + timezone);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching time data: " + e.getMessage());
        }
    }

    // Handle empty timezone requests
    @GetMapping("/time/")
    public ResponseEntity<?> getTimeEmpty() {
        return ResponseEntity.badRequest().body("Please provide a timezone. Example: /api/time/Asia/Kolkata");
    }

    // Default endpoint to show available timezones
    @GetMapping("/time")
    public ResponseEntity<?> getTimeInfo() {
        return ResponseEntity.ok("Available endpoints:\n" +
                "- /api/time/Asia/Kolkata\n" +
                "- /api/time/Europe/London\n" +
                "- /api/time/America/New_York\n" +
                "- /api/time/Asia/Tokyo\n" +
                "- /api/time/Australia/Sydney");
    }
}