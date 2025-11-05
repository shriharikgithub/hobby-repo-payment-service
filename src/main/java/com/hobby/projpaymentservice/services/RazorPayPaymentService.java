package com.hobby.projpaymentservice.services;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RazorPayPaymentService implements PaymentService {

    private RazorpayClient razorpayClient;

    @Autowired
    public RazorPayPaymentService(RazorpayClient razorpayClient) {
        this.razorpayClient = razorpayClient;
    }

    @Override
    public String createPaymentLink(String orderId) throws RazorpayException {
        JSONObject paymentLinkRequest = new JSONObject();
        paymentLinkRequest.put("amount",1000); // this is nothing but 10.00 rupees
        paymentLinkRequest.put("currency","INR");
        paymentLinkRequest.put("accept_partial",false);
//        paymentLinkRequest.put("first_min_partial_amount",100);
        paymentLinkRequest.put("expire_by",System.currentTimeMillis() + 15 * 60 * 1000);
        paymentLinkRequest.put("reference_id", orderId);
        paymentLinkRequest.put("description","Payment for Order no #" + orderId);

        // Order order = orderService.getOrderDetails(orderId);
        // String customerName = order.getUser().getName();
        // String contact = order.getUser().getContact();

        JSONObject customer = new JSONObject();
        customer.put("contact","+918310883252");
        customer.put("name","Shrihari Kulkarni");
        customer.put("email", "shriharikulkarni94@gmail.com");
        paymentLinkRequest.put("customer",customer);
        JSONObject notify = new JSONObject();
        notify.put("sms",true);
        notify.put("email",true);
        paymentLinkRequest.put("reminder_enable",true);
        JSONObject notes = new JSONObject();
        notes.put("Items in the order:","Iphone 15 pro max");
        paymentLinkRequest.put("notes",notes);
        paymentLinkRequest.put("callback_url","https://shrihari-kulkarni.me");
        paymentLinkRequest.put("callback_method","get");

        PaymentLink payment = razorpayClient.paymentLink.create(paymentLinkRequest);
        return payment.get("short_url");
    }

    @Override
    public String getPaymentStatus(String paymentId) {
        return "";
    }
}
