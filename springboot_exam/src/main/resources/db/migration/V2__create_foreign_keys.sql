-- V2__create_foreign_keys.sql
-- Add foreign key constraints for referential integrity

-- Foreign key: credit_applications -> affiliates
ALTER TABLE credit_applications
ADD CONSTRAINT fk_credit_application_affiliate
FOREIGN KEY (affiliate_id) REFERENCES affiliates(id)
ON DELETE RESTRICT
ON UPDATE CASCADE;

-- Foreign key: risk_evaluations -> credit_applications
ALTER TABLE risk_evaluations
ADD CONSTRAINT fk_risk_evaluation_application
FOREIGN KEY (credit_application_id) REFERENCES credit_applications(id)
ON DELETE CASCADE
ON UPDATE CASCADE;

-- Foreign key: users -> affiliates (optional relationship)
ALTER TABLE users
ADD CONSTRAINT fk_user_affiliate
FOREIGN KEY (affiliate_id) REFERENCES affiliates(id)
ON DELETE SET NULL
ON UPDATE CASCADE;

-- Foreign key: user_roles -> users
ALTER TABLE user_roles
ADD CONSTRAINT fk_user_roles_user
FOREIGN KEY (user_id) REFERENCES users(id)
ON DELETE CASCADE
ON UPDATE CASCADE;

