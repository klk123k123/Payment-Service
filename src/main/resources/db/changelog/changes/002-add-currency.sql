-- liquibase formatted sql
--changeset yourname:002-add-currency
ALTER TABLE payment ADD Currency varchar(10);

---rollback ALTER TABLE payment DROP COLUMN Currency;