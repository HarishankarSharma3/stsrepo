package com.maxitwithHarry.controller;

import java.io.BufferedReader;
import java.io.IOException;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.net.Webhook;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private static final String ENDPOINT_SECRET = "whsec_xxxxxxxx"; // Get from Stripe Dashboard

    @PostMapping("/stripe")
    public String handleStripeWebhook(HttpServletRequest request) throws IOException {
        String payload = "";
        BufferedReader reader = request.getReader();
        String line;

        while ((line = reader.readLine()) != null) {
            payload += line;
        }

        Event event = null;
		try {
			event = Webhook.constructEvent(payload, request.getHeader("Stripe-Signature"), ENDPOINT_SECRET);
		} catch (SignatureVerificationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        if ("checkout.session.completed".equals(event.getType())) {
            System.out.println("✅ Payment Successful: " + event.toJson());
        }

        return "Webhook received";
    }
}
