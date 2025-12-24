package com.Stripe.StripePayment_Java.controller;

import com.Stripe.StripePayment_Java.dto.StripePaymentRequestDto;
import com.Stripe.StripePayment_Java.service.StripeService;
import com.stripe.model.PaymentIntent;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stripe")
@CrossOrigin(origins = "*")
public class StripeController {

    private final StripeService stripeService;

    public StripeController(StripeService stripeService) {
        this.stripeService = stripeService;
    }

    @PostMapping("/pay")
public ResponseEntity<?> pay(@RequestBody StripePaymentRequestDto dto) {
    PaymentIntent intent = stripeService.createPaymentIntent(
        dto.phoneNumber(),    
        dto.amount(),
        dto.currency(),
        dto.description()
    );

    // Full card payment URL
    String baseUrl = "http://localhost:8500";
    String cardPageUrl = baseUrl + "/pay-with-card.html?secret=" + intent.getClientSecret();

    return ResponseEntity.ok(new PaymentResponse(
        intent.getClientSecret(),
        intent.getId(),
        "INITIATED",
        cardPageUrl
    ));
}
}

record PaymentResponse(String clientSecret, String paymentIntentId, String resultCode, String url) {}