package CodewithHarry.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class JobPost {
    @Id
    @GeneratedValue
    private Integer id;
    private String title;
    private String description;
    private String location;
    private String eligibility;
    private Double salary;
    private LocalDate postedDate;

    @ManyToOne
    private User postedBy;
}

