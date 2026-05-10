package uu.app.order_service.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import uu.app.order_service.dto.UserDTO;
import uu.app.order_service.entity.OrderEntity;
import uu.app.order_service.repository.OrderRepository;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;

    public OrderService(OrderRepository orderRepository, UserClient userClient) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
    }

    public OrderEntity createOrder(OrderEntity order, HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        UserDTO user = userClient.getUser(order.getUserId(), authHeader);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return orderRepository.save(order);
    }

    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }
}