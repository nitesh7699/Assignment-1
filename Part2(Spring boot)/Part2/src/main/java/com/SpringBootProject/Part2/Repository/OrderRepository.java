package com.SpringBootProject.Part2.Repository;

import com.SpringBootProject.Part2.Entities.Order;
import org.springframework.stereotype.Repository;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class OrderRepository {

    private final Map<Long, Order> store = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Order save(Order order) {
        store.put(order.getId(), order);
        return order;
    }

    public Order create(Order order) {
        Long id = idGenerator.getAndIncrement();
        Order newOrder = new Order(
                id,
                order.getOrderDate(),
                order.getAmount(),
                order.getCustomerType()
        );
        store.put(id, newOrder);
        return newOrder;
    }

    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Order> findByMonth(YearMonth month) {
        return store.values().stream()
                .filter(o -> YearMonth.from(o.getOrderDate()).equals(month))
                .collect(Collectors.toList());
    }
}
