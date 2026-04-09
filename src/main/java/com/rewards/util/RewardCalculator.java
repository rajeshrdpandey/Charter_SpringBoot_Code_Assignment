package com.rewards.util;

import com.rewards.model.CustomerTransaction;

import java.math.BigDecimal;

public class RewardCalculator {

    public static long pointsForTransaction(CustomerTransaction t) {
        if (t.getAmount() == null) return 0L;
        long dollars = t.getAmount().longValue(); // treat whole dollar amounts
        if (dollars < 0) {
            throw new IllegalArgumentException("Transaction amount cannot be negative: " + dollars);
        }
        long points = 0L;
        if (dollars > 100) {
            points += (dollars - 100) * 2;
            points += 50; // for 50..100 -> 50 points (1 per dollar)
        } else if (dollars > 50) {
            points += (dollars - 50);
        }
        return points;
    }
}
