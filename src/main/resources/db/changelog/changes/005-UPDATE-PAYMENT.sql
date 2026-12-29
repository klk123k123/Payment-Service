--liquibase formatted sql
--changeset yourname:005-update-payment
UPDATE payment SET status = 'APPROVED' WHERE payment_id = 'PAY1002';

--rollback UPDATE payment SET status = 'PENDING' WHERE payment_id = 'PAY1002';