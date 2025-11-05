package com.hobby.projpaymentservice.services;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

public interface PaymentService {
    String createPaymentLink(String orderId) throws StripeException, RazorpayException;
    String getPaymentStatus(String paymentId);
}
