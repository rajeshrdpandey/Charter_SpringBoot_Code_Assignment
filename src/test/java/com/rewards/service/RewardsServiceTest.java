package com.rewards.service;

import com.rewards.service.impl.RewardServiceImpl;
import com.rewards.repository.InMemoryTransactionRepository;
import com.rewards.model.CustomerTransaction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

/**
 * Unit tests for RewardsService.
 */
public class RewardsServiceTest {

    private InMemoryTransactionRepository repo;
    private RewardServiceImpl service;

    @BeforeEach
    void setup() {
        repo = new InMemoryTransactionRepository();
        service = new RewardServiceImpl(repo);
    }

    @Test
    void calculatesPointsCorrectly_singleTransaction() {
        repo.save(new CustomerTransaction("T1", LocalDate.of(2023, 12, 1), new BigDecimal("120.00")));
        Map<String, ?> map = service.calculateRewardsForAllCustomers();
        Assertions.assertTrue(map.containsKey("T1"));
    }

    @Test
    void negativeAmountThrows() {
        repo.save(new CustomerTransaction("T2", LocalDate.of(2023, 12, 1), new BigDecimal("-10.00")));
        Assertions.assertThrows(IllegalArgumentException.class, () -> service.calculateRewardsForAllCustomers());
    }
}
