package org.example;

public class FivePercentDiscountService implements DiscountService {

    @Override
    public double applyDiscount(double amount) {
        return amount * 0.95;
    }
}
