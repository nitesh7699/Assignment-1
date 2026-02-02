package org.example;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
                new Order(LocalDate.of(2024, 1, 10), 1000.0, CustomerType.REGULAR),
                new Order(LocalDate.of(2024, 1, 15), 2000.0, CustomerType.PREMIUM),
                new Order(LocalDate.of(2024, 2, 5), -500.0, CustomerType.REGULAR),
                new Order(LocalDate.of(2024, 2, 20), 1500.0, CustomerType.PREMIUM),
                new Order(LocalDate.of(2024, 2, 25), null, CustomerType.REGULAR)
        );

        Map<YearMonth, Double> revenue =
                RevenueCalculator.calculateMonthlyRevenue(orders);

        System.out.println("Monthly Revenue:");
        revenue.forEach((month, amount) ->
                System.out.println(month + " -> " + amount)
        );

    }
}