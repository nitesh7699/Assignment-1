package org.example;

import java.time.LocalDate;

class Order {
    private LocalDate orderDate;
    private Double amount;
    private CustomerType customerType;

    public Order(LocalDate orderDate, Double amount, CustomerType customerType) {
        this.orderDate = orderDate;
        this.amount = amount;
        this.customerType = customerType;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public Double getAmount() {
        return amount;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }
}
