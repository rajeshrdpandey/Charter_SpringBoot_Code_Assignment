
package com.rewards.service.impl;

import com.rewards.exception.CustomerNotFoundException;
import com.rewards.model.CustomerTransaction;
import com.rewards.model.RewardsData;
import com.rewards.service.RewardsService;
import org.springframework.stereotype.Service;
import com.rewards.repository.InMemoryTransactionRepository;
import com.rewards.util.RewardCalculator;
import java.time.YearMonth;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class RewardServiceImpl implements RewardsService {

    private InMemoryTransactionRepository repository;

    public void RewardsServiceImpl(InMemoryTransactionRepository repository) {
        this.repository = repository;
    }

    public RewardServiceImpl(InMemoryTransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Map<String, RewardsData> calculateRewardsForAllCustomers() {
        List<CustomerTransaction> all = repository.findAll();
        if (all.isEmpty()) {
            return Collections.emptyMap();
        }

        Map<String, List<CustomerTransaction>> byCustomer = all.stream()
                .collect(Collectors.groupingBy(CustomerTransaction::getCustomerId));

        return byCustomer.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey,
                        e -> summarize(e.getValue())));
    }

    @Override
    public RewardsData calculateRewardsForCustomer(String customerId) {
        Objects.requireNonNull(customerId, "customerId must not be null");
        List<CustomerTransaction> transactions = repository.findByCustomerId(customerId);
        if (transactions.isEmpty()) {
            throw new CustomerNotFoundException("Customer not found or no transactions: " + customerId);
        }
        return summarize(transactions);
    }

    private RewardsData summarize(List<CustomerTransaction> transactions) {
        Map<String, Long> perMonth = transactions.stream()
                .collect(Collectors.groupingBy(t -> YearMonth.from(t.getDate()).toString(),
                        Collectors.summingLong(tx -> RewardCalculator.pointsForTransaction(tx))));

        long total = perMonth.values().stream().mapToLong(Long::longValue).sum();
        return new RewardsData(perMonth, total);
    }

    /**
     * Calculate points for a single transaction.
     * Rules:
     * - 2 points for every dollar spent over $100
     * - 1 point for every dollar spent between $50 and $100
     *
     * @param t transaction
     * @return reward points
     */
//    private long pointsForTransaction(CustomerTransaction t) {
//        if (t.getAmount() == null) return 0L;
//        long dollars = t.getAmount().longValue(); // treat whole dollar amounts
//        if (dollars < 0) {
//            throw new IllegalArgumentException("Transaction amount cannot be negative: " + dollars);
//        }
//        long points = 0L;
//        if (dollars > 100) {
//            points += (dollars - 100) * 2;
//            points += 50; // for 50..100 -> 50 points (1 per dollar)
//        } else if (dollars > 50) {
//            points += (dollars - 50);
//        }
//        return points;
//    }

//       public Map<String, Object> getRewards(Long customerId) {
//        List<CustomerTransaction> txs = repo.findByCustomerId(customerId);
//
//        Map<String, Integer> monthly = new HashMap<>();
//        int total = 0;
//
//        for (CustomerTransaction tx : txs) {
//            int pts = RewardCalculator.calculate(tx.getAmount());
//            String month = tx.getDate().getMonth().toString();
//
//            monthly.put(month, monthly.getOrDefault(month, 0) + pts);
//            total += pts;
//        }

//        Map<String, Object> res = new HashMap<>();
//        res.put("customerId", customerId);
//        res.put("monthlyPoints", monthly);
//        res.put("totalPoints", total);
//        return res;




}
