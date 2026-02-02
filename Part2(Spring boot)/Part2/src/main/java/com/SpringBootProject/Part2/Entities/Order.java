package com.SpringBootProject.Part2.Entities;

import java.time.LocalDate;

public class Order {

    private Long id;
    private LocalDate orderDate;
    private Double amount;
    private String customerType;

    public Order(Long id, LocalDate orderDate, Double amount, String customerType) {
        this.id = id;
        this.orderDate = orderDate;
        this.amount = amount;
        this.customerType = customerType;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public Double getAmount() {
        return amount;
    }

    public String getCustomerType() {
        return customerType;
    }
}
