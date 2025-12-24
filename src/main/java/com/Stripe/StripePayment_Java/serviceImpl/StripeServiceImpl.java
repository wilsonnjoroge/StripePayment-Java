package com.Stripe.StripePayment_Java.serviceImpl;

import com.Stripe.StripePayment_Java.entity.StripeTransaction;
import com.Stripe.StripePayment_Java.repository.StripeTransactionRepository;
import com.Stripe.StripePayment_Java.service.StripeService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class StripeServiceImpl implements StripeService {

    private final StripeTransactionRepository repo;

    @Value("${stripe.keys.secret}")
    private String secretKey;

    public StripeServiceImpl(StripeTransactionRepository repo) {
        this.repo = repo;
    }

    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
    }

    @Override
    public PaymentIntent createPaymentIntent(String phoneNumber, Long amount, String currency, String description) {
        try {
            String merchantRequestId = "CARD-" + UUID.randomUUID().toString().substring(0, 12);

            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(amount)                          // e.g. 10000 = KSh 100.00
                .setCurrency(currency.toLowerCase())
                .setDescription(description)
                .putMetadata("phone", phoneNumber)
                .setAutomaticPaymentMethods(
                    PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                        .setEnabled(true)
                        .build()
                )
                .build();

            PaymentIntent intent = PaymentIntent.create(params);

            // Save exactly like MPesa
            StripeTransaction tx = StripeTransaction.builder()
                .merchantRequestId(merchantRequestId)
                .phoneNumber(phoneNumber)
                .amount(amount)
                .currency(currency.toUpperCase())
                .description(description)
                .paymentIntentId(intent.getId())
                .checkoutId(intent.getId())           // same field you used for CheckoutRequestID
                .status("requires_payment_method")
                .build();

            repo.save(tx);

            return intent;

        } catch (StripeException e) {
            throw new RuntimeException("Stripe error: " + e.getMessage());
        }
    }

    // Optional: call this from webhook or from a /confirm endpoint
    @Override
    public void confirmPaymentAndUpdateDb(String paymentIntentId) {
        try {
            PaymentIntent intent = PaymentIntent.retrieve(paymentIntentId);
            repo.findByPaymentIntentId(paymentIntentId).ifPresent(tx -> {
                tx.setStatus(intent.getStatus());  // succeeded, requires_action, etc.
                repo.save(tx);
            });
        } catch (Exception ignored) {}
    }
}