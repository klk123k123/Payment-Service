package com.example.payment_service.service;

import com.example.payment_service.entity.Payment;
import com.example.payment_service.producer.PaymentProducer;
import com.example.payment_service.repository.PaymentRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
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
        payment.setStatus("SUCCESS");
        Payment createdPayment = paymentRepository.save(payment);
        String message= createdPayment.getPaymentId()+","+createdPayment.getAmount()+","+createdPayment.getStatus()+","+createdPayment.getCurrency();
        paymentProducer.sendPayment(message);
        return createdPayment;
    }

    public List<Payment> findAllPayments() {
        return paymentRepository.findAll();
    }


    @Cacheable(value = "payments", key = "#id")
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

    }

    @CachePut(value="payments", key = "#id")
    public Payment updatePayment(Long id,Payment payment) {
        Payment existingPayment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        existingPayment.setPaymentId(payment.getPaymentId());
        existingPayment.setAmount(payment.getAmount());
        existingPayment.setStatus(payment.getStatus());
        return paymentRepository.save(existingPayment);
    }

    @CacheEvict(value = "payments", key = "#id")
    public void deletePaymentById(Long id) {
        Payment existingPayment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        paymentRepository.delete(existingPayment);
    }

    public List<Payment> findByPaymentStatus() {

        return paymentRepository.findByStatus("PENDING");
    }
}

