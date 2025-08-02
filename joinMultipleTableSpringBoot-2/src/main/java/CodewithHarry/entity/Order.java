package CodewithHarry.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

//Order.java
@Entity
public class Order {
 @Id
 @GeneratedValue(strategy = GenerationType.AUTO)
 private Long id;
 private String product;

 @ManyToOne
 @JoinColumn(name = "customer_id")
 private Customer customer;
}

