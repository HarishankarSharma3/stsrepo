package CodewithHarry.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entity.Order;
import CodewithHarry.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/by-customer")
    public List<Order> getOrders(@RequestParam String name) {
        return orderService.getOrdersByCustomerName(name);
    }
}
