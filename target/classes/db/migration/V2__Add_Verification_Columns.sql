ALTER TABLE users ADD COLUMN verification_code VARCHAR(255);
ALTER TABLE users ADD COLUMN verification_code_expires_at TIMESTAMP;
