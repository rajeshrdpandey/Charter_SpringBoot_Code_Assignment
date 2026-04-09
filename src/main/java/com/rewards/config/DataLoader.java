package com.rewards.config;

import com.rewards.model.CustomerTransaction;
import com.rewards.repository.InMemoryTransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Loads sample data into the in-memory repository at startup.
 */

@Configuration
public class DataLoader {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    @Bean
    public CommandLineRunner loadData(InMemoryTransactionRepository repo) {
        return args -> {

            // =========================
            // Customer: Rajesh Pandey
            // =========================
            repo.save(new CustomerTransaction("RAJESH_PANDEY", LocalDate.of(2024, 1, 5), new BigDecimal("120.00")));
            repo.save(new CustomerTransaction("RAJESH_PANDEY", LocalDate.of(2024, 1, 15), new BigDecimal("75.50")));
            repo.save(new CustomerTransaction("RAJESH_PANDEY", LocalDate.of(2024, 2, 10), new BigDecimal("200.00")));
            repo.save(new CustomerTransaction("RAJESH_PANDEY", LocalDate.of(2024, 2, 18), new BigDecimal("45.00")));
            repo.save(new CustomerTransaction("RAJESH_PANDEY", LocalDate.of(2024, 3, 2), new BigDecimal("300.00")));

            // =========================
            // Customer: Ankit Sharma
            // =========================
            repo.save(new CustomerTransaction("ANKIT_SHARMA", LocalDate.of(2024, 1, 8), new BigDecimal("55.00")));
            repo.save(new CustomerTransaction("ANKIT_SHARMA", LocalDate.of(2024, 1, 20), new BigDecimal("101.00")));
            repo.save(new CustomerTransaction("ANKIT_SHARMA", LocalDate.of(2024, 2, 5), new BigDecimal("220.00")));
            repo.save(new CustomerTransaction("ANKIT_SHARMA", LocalDate.of(2024, 2, 25), new BigDecimal("80.00")));
            repo.save(new CustomerTransaction("ANKIT_SHARMA", LocalDate.of(2024, 3, 10), new BigDecimal("150.00")));

            // =========================
            // Customer: Priya Verma
            // =========================
            repo.save(new CustomerTransaction("PRIYA_VERMA", LocalDate.of(2024, 1, 12), new BigDecimal("500.00")));
            repo.save(new CustomerTransaction("PRIYA_VERMA", LocalDate.of(2024, 2, 14), new BigDecimal("60.00")));
            repo.save(new CustomerTransaction("PRIYA_VERMA", LocalDate.of(2024, 2, 28), new BigDecimal("130.00")));
            repo.save(new CustomerTransaction("PRIYA_VERMA", LocalDate.of(2024, 3, 5), new BigDecimal("90.00")));

            // =========================
            // Customer: Sneha Reddy
            // =========================
            repo.save(new CustomerTransaction("SNEHA_REDDY", LocalDate.of(2024, 1, 3), new BigDecimal("40.00")));
            repo.save(new CustomerTransaction("SNEHA_REDDY", LocalDate.of(2024, 1, 25), new BigDecimal("110.00")));
            repo.save(new CustomerTransaction("SNEHA_REDDY", LocalDate.of(2024, 2, 12), new BigDecimal("75.00")));
            repo.save(new CustomerTransaction("SNEHA_REDDY", LocalDate.of(2024, 3, 18), new BigDecimal("250.00")));

            // =========================
            // Customer: Vikram Singh
            // =========================
            repo.save(new CustomerTransaction("VIKRAM_SINGH", LocalDate.of(2024, 1, 7), new BigDecimal("99.00")));
            repo.save(new CustomerTransaction("VIKRAM_SINGH", LocalDate.of(2024, 2, 9), new BigDecimal("180.00")));
            repo.save(new CustomerTransaction("VIKRAM_SINGH", LocalDate.of(2024, 3, 21), new BigDecimal("220.00")));

            log.info("Sample transaction data loaded successfully!");
        };
    }
}
