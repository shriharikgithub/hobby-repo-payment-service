package com.hobby.projpaymentservice.controllers;

import com.hobby.projpaymentservice.dtos.CreatePaymentLinkRequestDto;
import com.hobby.projpaymentservice.services.PaymentService;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import com.razorpay.Webhook;
import com.stripe.exception.StripeException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private PaymentService paymentService;

    @Autowired
    public PaymentController(@Qualifier("razorPayPaymentService") PaymentService paymentService) {
        this.paymentService = paymentService;
    }



    @PostMapping("/")
    public String createPaymentLink(@RequestBody CreatePaymentLinkRequestDto requestDto) {
        try {
            return paymentService.createPaymentLink(requestDto.getOrderId());
        } catch (StripeException | RazorpayException e) {
            return e.getMessage();
        }
    }

    @PostMapping("/webhook")
    public String handleWebhookEvent(@RequestBody String payload) {
        System.out.println("📩 Webhook received:");
        System.out.println(payload);
        return "ok";
    }
}
