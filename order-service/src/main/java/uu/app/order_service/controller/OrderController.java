package uu.app.order_service.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uu.app.order_service.entity.OrderEntity;
import uu.app.order_service.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderEntity createOrder(@RequestBody OrderEntity order, HttpServletRequest request) {
        log.info("Create Order {}", order);
        return orderService.createOrder(order, request);
    }

    @GetMapping
    public ResponseEntity<List<OrderEntity>> getAllOrders() {
        log.info("Get All Orders");
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}