package com.SpringBootProject.Part2.Controllers;

import com.SpringBootProject.Part2.DTOs.OrderRequest;
import com.SpringBootProject.Part2.Entities.Order;
import com.SpringBootProject.Part2.Services.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody OrderRequest request) {
        Order createdOrder = service.createOrder(request);
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderById(id));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getOrdersByMonth(
            @RequestParam String month) {

        YearMonth yearMonth = YearMonth.parse(month);
        return ResponseEntity.ok(service.getOrdersByMonth(yearMonth));
    }
}
