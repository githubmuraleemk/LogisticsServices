CREATE TABLE invoice (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    invoice_number VARCHAR(30) NOT NULL UNIQUE,

    booking_date DATETIME,
    invoice_date DATETIME,

    parcel_id BIGINT NOT NULL,

    tracking_number VARCHAR(50),

    regional_office_id BIGINT,
    branch_office_id BIGINT,

    sender_name VARCHAR(150),
    sender_mobile VARCHAR(20),

    receiver_name VARCHAR(150),
    receiver_mobile VARCHAR(20),

    from_branch VARCHAR(100),
    to_branch VARCHAR(100),

    actual_weight DECIMAL(10,2),
    charged_weight DECIMAL(10,2),

    freight_charge DECIMAL(10,2),
    packing_charge DECIMAL(10,2),
    insurance_charge DECIMAL(10,2),
    gst_amount DECIMAL(10,2),

    total_amount DECIMAL(10,2),

    payment_mode VARCHAR(30),

    status VARCHAR(20),

    created_by BIGINT,
    created_at DATETIME,

    updated_at DATETIME
);

ALTER TABLE invoice
ADD COLUMN regional_office_name VARCHAR(100),

ADD COLUMN branch_office_name VARCHAR(100),

ADD COLUMN destination_region_name VARCHAR(100),

ADD COLUMN destination_branch_name VARCHAR(100),

ADD COLUMN customer_name VARCHAR(255),

ADD COLUMN customer_mobile VARCHAR(50),

ADD COLUMN article_name VARCHAR(255);

desc invoice;

ALTER TABLE invoice
ADD CONSTRAINT uk_invoice_parcel UNIQUE(parcel_id);

ALTER TABLE invoice
ADD COLUMN destination_address VARCHAR(255),
ADD COLUMN destination_contact VARCHAR(50);

ALTER TABLE invoice
MODIFY COLUMN invoice_number VARCHAR(30) NULL;

UPDATE invoice
SET
    from_branch = branch_office_name,
    to_branch = destination_branch_name
WHERE from_branch IS NULL;