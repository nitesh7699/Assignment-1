package com.SpringBootProject.Part2.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

public class OrderRequest {

    @NotNull
    private LocalDate orderDate;

    @NotNull
    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotBlank(message = "Customer type is required")
    private String customerType;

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
