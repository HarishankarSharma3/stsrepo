package CodewithHarry.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TimeService {

    private final String API_URL = "http://worldtimeapi.org/api/timezone/";

    public Map<String, Object> getTimeByZone(String zone) {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(API_URL + zone, Map.class);
    }
}
