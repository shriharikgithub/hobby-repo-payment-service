package com.hobby.projpaymentservice.services;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ReconciliationService {

    @Scheduled(cron = "0 * * * * *")
    public void reconcilePayments() {
        System.out.println("Running reconciliation at " + System.currentTimeMillis());
        // Example:
        // 1. Fetch pending payments from DB
        // 2. Call Razorpay API to check status
        // 3. Update your records
    }
}
