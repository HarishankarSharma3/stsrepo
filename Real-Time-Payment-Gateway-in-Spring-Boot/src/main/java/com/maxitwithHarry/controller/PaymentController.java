package com.maxitwithHarry.controller;

import com.maxitwithHarry.service.PaymentService;
import com.stripe.exception.StripeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create")
    public Map<String, String> createPayment(@RequestParam Double amount) throws StripeException {
        String paymentUrl = paymentService.createPaymentSession(amount);
        return Map.of("payment_url", paymentUrl);
    }
}
