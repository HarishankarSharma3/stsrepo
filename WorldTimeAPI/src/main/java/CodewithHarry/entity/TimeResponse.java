package CodewithHarry.entity;

import lombok.Data;

@Data
public class TimeResponse {
    private String timezone;
    private String datetime;
    private int unixtime;
}
