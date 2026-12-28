package com.example.payment_service.service;

import com.example.payment_service.entity.Payment;
import com.example.payment_service.producer.PaymentProducer;
import com.example.payment_service.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private final PaymentProducer paymentProducer;

    public PaymentService(PaymentRepository paymentRepository, PaymentProducer paymentProducer) {
        this.paymentRepository = paymentRepository;
        this.paymentProducer = paymentProducer;
    }

    public Payment createPayment(Payment payment) {
        //payment.setStatus("SUCCESS");
        Payment createdPayment = paymentRepository.save(payment);
        String message= createdPayment.getPaymentId()+","+createdPayment.getAmount()+","+createdPayment.getStatus();
        paymentProducer.sendPayment(message);
        return createdPayment;
    }

    public List<Payment> findAllPayments() {
        return paymentRepository.findAll();
    }


}
