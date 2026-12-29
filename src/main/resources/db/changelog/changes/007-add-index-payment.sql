-- liquid bases
-- changeset yourname:007-add-index-payment
CREATE INDEX idx_payment_status ON payment (status);

-- rollback DROP INDEX idx_payment_status;