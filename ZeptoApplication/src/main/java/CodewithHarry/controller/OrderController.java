package CodewithHarry.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entity.Order;

@RestController
@RequestMapping("/api/user/orders")
public class OrderController {

    @Autowired private OrderRepository orderRepo;

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(@RequestBody Order order) {
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("PLACED");
        orderRepo.save(order);
        return ResponseEntity.ok("Order placed");
    }

    @GetMapping
    public List<Order> getUserOrders() {
        return orderRepo.findAll(); // Later filter by user
    }
}
