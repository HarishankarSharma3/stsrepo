package com.maxitwithHarry.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

@Service
public class PaymentService {

	@Value("${stripe.secret.key}")
	private String stripeSecretKey;

	public String createPaymentSession(Double amount) throws StripeException {
		Stripe.apiKey = stripeSecretKey;

		SessionCreateParams params = SessionCreateParams.builder()
				.setPaymentMethodTypes(SessionCreateParams.PaymentMethodType.CARD)
				.setMode(SessionCreateParams.Mode.PAYMENT).setSuccessUrl("http://localhost:8086/payment/success")
				.setCancelUrl("http://localhost:8086/payment/cancel")
				.addLineItem(
						SessionCreateParams.LineItem.builder()
								.setPriceData(SessionCreateParams.LineItem.PriceData.builder().setCurrency("usd")
										.setUnitAmount((long) (amount * 100)) // Convert to cents
										.setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
												.setName("Product Purchase").build())
										.build())
								.setQuantity(1L).build())
				.build();

		Session session = Session.create(params);
		return session.getUrl(); // Returns Stripe Checkout URL
	}
}
