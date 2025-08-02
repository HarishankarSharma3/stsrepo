package CodewithHarry.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class JobApplication {
    @Id @GeneratedValue
    private Integer id;

    @ManyToOne
    private User applicant;

    @ManyToOne
    private JobPost job;

    private String status; // APPLIED, SELECTED, REJECTED
    private LocalDate appliedDate;
}

