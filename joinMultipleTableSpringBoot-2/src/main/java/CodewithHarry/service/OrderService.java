package CodewithHarry.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.entity.Order;
import CodewithHarry.repo.OrderRepository;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getOrdersByCustomerName(String customerName) {
        return orderRepository.findOrdersByCustomerName(customerName);
    }
}
