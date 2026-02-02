package com.SpringBootProject.Part2.Services;

import com.SpringBootProject.Part2.DTOs.OrderRequest;
import com.SpringBootProject.Part2.Entities.Order;
import com.SpringBootProject.Part2.Exceptions.OrderNotFoundException;
import com.SpringBootProject.Part2.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order createOrder(OrderRequest request) {
        Order order = new Order(
                null,
                request.getOrderDate(),
                request.getAmount(),
                request.getCustomerType()
        );
        return repository.create(order);
    }

    public Order getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id " + id));
    }

    public List<Order> getOrdersByMonth(YearMonth month) {
        return repository.findByMonth(month);
    }
}
