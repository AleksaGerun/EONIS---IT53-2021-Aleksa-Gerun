package com.eonis.demo.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eonis.demo.model.StripeTransaction;
import com.eonis.demo.model.UserModel;
import com.eonis.demo.repository.StripeTransactionRepository;
import com.eonis.demo.repository.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.stripe.Stripe;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import com.stripe.param.PaymentIntentCreateParams;

import jakarta.annotation.PostConstruct;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/stripe")
@CrossOrigin(origins = "http://localhost:4200")
public class StripeController {

    @Value("${stripe.secret-key}")
    private String secretKey;

    @Value("${stripe.webhook-secret}")
    private String webhookSecret;

    @Autowired
    private StripeTransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
    }

    @PostMapping("/create-payment-intent")
    public ResponseEntity<?> createPaymentIntent(@RequestBody Map<String, Object> body, Authentication auth) {
        try {
            long amount = Long.parseLong(body.get("amount").toString());
            String username = auth != null ? auth.getName() : "unknown";
            String items = body.containsKey("items") ? body.get("items").toString() : "";

            String email = "";
            UserModel user = userRepository.findByUsername(username);
            if (user != null && user.getEmail() != null) {
                email = user.getEmail();
            }

            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(amount)
                .setCurrency("rsd")
                .setAutomaticPaymentMethods(
                    PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                        .setEnabled(true)
                        .build()
                )
                .putMetadata("username", username)
                .putMetadata("email", email)
                .putMetadata("items", items)
                .build();

            PaymentIntent intent = PaymentIntent.create(params);

            Map<String, String> response = new HashMap<>();
            response.put("clientSecret", intent.getClientSecret());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/webhook")
    public ResponseEntity<String> handleWebhook(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String sigHeader) {

        Event event;
        try {
            event = Webhook.constructEvent(payload, sigHeader, webhookSecret);
        } catch (SignatureVerificationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid signature");
        }

        if ("payment_intent.succeeded".equals(event.getType())) {
            try {
                JsonNode data = new ObjectMapper().readTree(payload)
                    .path("data").path("object");

                String paymentIntentId = data.path("id").asText();
                if (transactionRepository.existsByPaymentIntentId(paymentIntentId)) {
                    return ResponseEntity.ok("OK");
                }

                JsonNode metadata = data.path("metadata");
                StripeTransaction tx = new StripeTransaction();
                tx.setPaymentIntentId(paymentIntentId);
                tx.setAmount(data.path("amount").asLong());
                tx.setCurrency(data.path("currency").asText());
                tx.setStatus(data.path("status").asText());
                tx.setCustomerEmail(metadata.path("email").asText(null));
                tx.setUsername(metadata.path("username").asText(null));
                tx.setOrderSummary(metadata.path("items").asText(null));
                tx.setCreatedAt(LocalDateTime.now());
                transactionRepository.save(tx);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Parse error: " + e.getMessage());
            }
        }

        return ResponseEntity.ok("OK");
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<StripeTransaction>> getTransactions() {
        return ResponseEntity.ok(transactionRepository.findAll());
    }
}
