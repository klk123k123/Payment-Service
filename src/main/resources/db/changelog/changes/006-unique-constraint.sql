-- liquibase formatted SQL change set for adding currency table
--changeset yourname:006-add-unique-constraint
ALTER TABLE payment ADD CONSTRAINT unique_payment_id UNIQUE (payment_id);

--rollback ALTER TABLE payment DROP CONSTRAINT unique_payment_id;