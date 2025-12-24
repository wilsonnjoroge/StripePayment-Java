package com.Stripe.StripePayment_Java.service;

import com.stripe.model.PaymentIntent;

public interface StripeService {
    PaymentIntent createPaymentIntent(String phoneNumber, Long amount, String currency, String description);
    void confirmPaymentAndUpdateDb(String paymentIntentId);  // optional: poll or webhook
}