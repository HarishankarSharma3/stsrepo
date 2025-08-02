package CodewithHarry.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Order {
    @Id @GeneratedValue
    private Long id;
    private String status;
    private LocalDateTime createdAt;

    @ManyToOne private User user;

    @OneToMany private List<OrderItem> items;
}