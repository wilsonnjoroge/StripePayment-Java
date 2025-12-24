
package com.Stripe.StripePayment_Java.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stripe_transactions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StripeTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String checkoutId;          // Mpesa equivalent of CheckoutSessionId / PaymentIntentId
    private String phoneNumber;
    private Long amount;
    private String currency;
    private String status;              // requires_payment_method, succeeded, etc.
    private String description;

    @Column(unique = true)
    private String merchantRequestId;   // we generate this ourselves (same as MPesa)

    private String paymentIntentId;     // actual Stripe PaymentIntent ID
}