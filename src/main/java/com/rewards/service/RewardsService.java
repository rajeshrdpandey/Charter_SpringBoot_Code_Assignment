package com.rewards.service;

import com.rewards.model.RewardsData;

import java.util.Map;

/**
 * Service interface for calculating reward points.
 */
public interface RewardsService {


    /**
     * Calculate rewards for all customers.
     * @return map of customerId to RewardsSummary
     */
    Map<String, RewardsData> calculateRewardsForAllCustomers();

    /**
     * Calculate rewards for a single customer.
     * @param customerId id of customer
     * @return rewards summary
     */
    RewardsData calculateRewardsForCustomer(String customerId);
}
