package com.eonis.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eonis.demo.model.StripeTransaction;

public interface StripeTransactionRepository extends JpaRepository<StripeTransaction, Integer> {
    boolean existsByPaymentIntentId(String paymentIntentId);
}
