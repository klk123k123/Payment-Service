package com.example.payment_service.service;

import com.example.payment_service.entity.Payment;
import com.example.payment_service.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PaymentScheduler {

    private static final Logger log = LoggerFactory.getLogger(PaymentScheduler.class);

    private final PaymentService paymentService;

    public PaymentScheduler( PaymentService paymentService) {
        this.paymentService = paymentService;

    }

    //@Scheduled(fixedRate = 60000)
    @Scheduled(cron = "0 0/1 * * * ?")
    public void checkPendingPayments() {
        log.info("Checking for pending payments...");
        // Logic to check for pending payments and process them
List<Payment> payments= paymentService.findByPaymentStatus();
log.info("pending payment count :{}",payments.size());
for(Payment payment:payments){
    log.info("pending payment ID :{},amount:{}" ,payment.getPaymentId(),payment.getAmount());
}
        log.info("scheduled job completed");
    }
}
