
package com.Stripe.StripePayment_Java.repository;

import com.Stripe.StripePayment_Java.entity.StripeTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StripeTransactionRepository extends JpaRepository<StripeTransaction, Long> {
    Optional<StripeTransaction> findByMerchantRequestId(String merchantRequestId);
    Optional<StripeTransaction> findByPaymentIntentId(String paymentIntentId);
}