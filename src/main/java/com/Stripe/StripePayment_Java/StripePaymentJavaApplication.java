package com.Stripe.StripePayment_Java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication //(exclude = { DataSourceAutoConfiguration.class })
@RestController
public class StripePaymentJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(StripePaymentJavaApplication.class, args);
	}

	@GetMapping("/test")
	public String testEndpoint() {
		return "Stripe project is running OK!";
	}

}
