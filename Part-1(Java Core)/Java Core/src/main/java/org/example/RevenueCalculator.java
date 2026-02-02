package org.example;

import java.time.YearMonth;
import java.util.*;
import java.util.stream.*;

public class RevenueCalculator {

    public static Map<YearMonth, Double> calculateMonthlyRevenue(List<Order> orders) {

        return orders.stream()

                .filter(o -> o.getAmount() != null && o.getAmount() > 0) //Ignore null or negative amounts
                .map(o -> {
                    double finalAmount = o.getCustomerType() == CustomerType.PREMIUM //Apply 10% discount for PREMIUM customers
                            ? o.getAmount() * 0.9
                            : o.getAmount();

                    return new AbstractMap.SimpleEntry<>(
                            YearMonth.from(o.getOrderDate()),
                            finalAmount
                    );
                })
                .collect(Collectors.groupingBy( //Group by YearMonth and sum revenue
                        Map.Entry::getKey,
                        Collectors.summingDouble(Map.Entry::getValue)
                ));

    }
}

