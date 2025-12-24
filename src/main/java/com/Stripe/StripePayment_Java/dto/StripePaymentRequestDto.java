
package com.Stripe.StripePayment_Java.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record StripePaymentRequestDto(
        @NotBlank String phoneNumber,
        @NotBlank String currency,
        @Min(1) Long amount,              
        String description
) {}