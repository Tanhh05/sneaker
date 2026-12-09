-- =============================================================================
-- 09_unique_customer_email.sql (PostgreSQL 16)
-- Đảm bảo mỗi khách hàng (active) chỉ có 1 địa chỉ email duy nhất (không phân biệt hoa/thường)
-- =============================================================================

-- Chuẩn hóa email rỗng -> NULL và trim + lowercase
UPDATE customers
SET email = NULL
WHERE email IS NOT NULL AND TRIM(email) = '';

UPDATE customers
SET email = LOWER(TRIM(email))
WHERE email IS NOT NULL AND email <> LOWER(TRIM(email));

UPDATE users
SET email = NULL
WHERE email IS NOT NULL AND TRIM(email) = '';

UPDATE users
SET email = LOWER(TRIM(email))
WHERE email IS NOT NULL AND email <> LOWER(TRIM(email));

-- Unique partial index trên bảng CUSTOMERS (chỉ áp dụng cho khách hàng chưa xóa và có email)
CREATE UNIQUE INDEX IF NOT EXISTS uk_customers_email_active
    ON customers (LOWER(TRIM(email)))
    WHERE email IS NOT NULL AND TRIM(email) <> '' AND is_deleted = false;

-- Unique partial index không phân biệt hoa/thường trên bảng USERS
CREATE UNIQUE INDEX IF NOT EXISTS uk_users_email_active
    ON users (LOWER(TRIM(email)))
    WHERE email IS NOT NULL AND TRIM(email) <> '' AND is_deleted = false;
