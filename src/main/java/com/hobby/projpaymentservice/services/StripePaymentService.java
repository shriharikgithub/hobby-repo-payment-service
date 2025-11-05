package com.hobby.projpaymentservice.services;

import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.param.PaymentLinkCreateParams;
import org.springframework.stereotype.Service;

@Service
public class StripePaymentService implements PaymentService {
    @Override
    public String createPaymentLink(String orderId) throws StripeException {
        return "";
    }

    @Override
    public String getPaymentStatus(String paymentId) {
        return "";
    }
}
