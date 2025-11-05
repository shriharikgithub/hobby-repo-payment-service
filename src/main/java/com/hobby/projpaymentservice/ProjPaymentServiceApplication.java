package com.hobby.projpaymentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ProjPaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjPaymentServiceApplication.class, args);
    }

}
