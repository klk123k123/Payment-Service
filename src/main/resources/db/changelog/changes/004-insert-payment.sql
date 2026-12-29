-- liquibase formatted sql
--changeset yourname:004-insert-payment
INSERT INTO payment (payment_id, amount, status, Currency) VALUES ('PAY1001', 100.00, 'COMPLETED', 'USD');
INSERT INTO payment (payment_id,amount,status,Currency) VALUES ('PAY1002', 200.00, 'PENDING', 'EUR');
INSERT INTO payment (payment_id,amount,status,Currency) VALUES ('PAY1003', 150.00, 'FAILED', 'GBP');
INSERT INTO payment (payment_id,amount,status,Currency) VALUES ('PAY1004', 300.00, 'PENDING', 'INR');

---rollback DELETE FROM payment WHERE payment_id IN ('PAY1001', 'PAY1002', 'PAY1003', 'PAY1004');