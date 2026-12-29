package com.example.payment_service.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentProducer {

    private static final Logger log = LoggerFactory.getLogger(PaymentProducer.class);
    private final JmsTemplate jmsTemplate;

    public PaymentProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendPayment(String message) {

        jmsTemplate.convertAndSend("payment.queue", message);

        log.info("Message sent to payment queue: {}", message);
    }
}
