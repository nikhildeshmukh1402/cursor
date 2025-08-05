-- Dealer Management System Database Schema
-- MySQL Workbench Compatible
-- Created for Mahindra Truck and Bus Dealer Management

-- Create Database
CREATE DATABASE IF NOT EXISTS dealer_management_system;
USE dealer_management_system;

-- Drop tables if they exist (for clean recreation)
DROP TABLE IF EXISTS enquiry_vehicle_details;
DROP TABLE IF EXISTS enquiries;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS vehicle_models;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS microhubs;
DROP TABLE IF EXISTS lookup_tables;

-- Create lookup tables for dropdown values
CREATE TABLE lookup_tables (
    id INT AUTO_INCREMENT PRIMARY KEY,
    category VARCHAR(50) NOT NULL,
    value VARCHAR(100) NOT NULL,
    display_order INT DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_category (category)
);

-- Create Users table
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    role ENUM('DEALER_ADMIN', 'SALES_EXECUTIVE', 'MANAGER', 'SUPERVISOR') NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create Microhubs table
CREATE TABLE microhubs (
    microhub_id INT AUTO_INCREMENT PRIMARY KEY,
    microhub_name VARCHAR(100) NOT NULL,
    location VARCHAR(200),
    region VARCHAR(50),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Customers table
CREATE TABLE customers (
    customer_id VARCHAR(20) PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    customer_type ENUM('INDIVIDUAL', 'CORPORATE', 'GOVERNMENT', 'FLEET_OPERATOR') NOT NULL,
    customer_category ENUM('RETAIL', 'ENTERPRISE', 'GOVERNMENT', 'LEASING') NOT NULL,
    contact_no VARCHAR(15) NOT NULL,
    email_id VARCHAR(100),
    address TEXT,
    city VARCHAR(50),
    state VARCHAR(50),
    pincode VARCHAR(10),
    gstin VARCHAR(15),
    pan_number VARCHAR(10),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_customer_type (customer_type),
    INDEX idx_contact_no (contact_no)
);

-- Create Vehicle Models master table
CREATE TABLE vehicle_models (
    model_id INT AUTO_INCREMENT PRIMARY KEY,
    model_code VARCHAR(20) UNIQUE NOT NULL,
    model_name VARCHAR(100) NOT NULL,
    vehicle_category ENUM('TRUCK', 'BUS', 'PICKUP', 'TRAILER', 'TIPPER') NOT NULL,
    platform VARCHAR(50),
    wheelbase VARCHAR(20),
    gross_vehicle_weight DECIMAL(8,2),
    payload_capacity DECIMAL(8,2),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_model_code (model_code),
    INDEX idx_vehicle_category (vehicle_category)
);

-- Create Enquiries table (main enquiry information)
CREATE TABLE enquiries (
    enquiry_id INT AUTO_INCREMENT PRIMARY KEY,
    enquiry_no VARCHAR(20) UNIQUE NOT NULL,
    prospect_no VARCHAR(20),
    enquiry_date DATE NOT NULL,
    prospect_date DATE,
    customer_id VARCHAR(20) NOT NULL,
    user_id INT NOT NULL,
    microhub_id INT,
    enquiry_stage ENUM('PROSPECT', 'QUALIFIED', 'PROPOSAL', 'NEGOTIATION', 'CLOSED_WON', 'CLOSED_LOST') DEFAULT 'PROSPECT',
    source_of_enquiry ENUM('WALK_IN', 'PHONE_CALL', 'WEBSITE', 'REFERRAL', 'EXHIBITION', 'CAMPAIGN', 'SOCIAL_MEDIA') NOT NULL,
    segment ENUM('SCV', 'ICV', 'MHCV', 'BUS_PASSENGER', 'BUS_SCHOOL') NOT NULL,
    exchange_vehicle_info TEXT,
    multiple_contacts BOOLEAN DEFAULT FALSE,
    priority ENUM('HIGH', 'MEDIUM', 'LOW') DEFAULT 'MEDIUM',
    expected_closure_date DATE,
    remarks TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (microhub_id) REFERENCES microhubs(microhub_id),
    INDEX idx_enquiry_no (enquiry_no),
    INDEX idx_enquiry_date (enquiry_date),
    INDEX idx_enquiry_stage (enquiry_stage),
    INDEX idx_customer_id (customer_id)
);

-- Create Enquiry Vehicle Details table (interested model information)
CREATE TABLE enquiry_vehicle_details (
    detail_id INT AUTO_INCREMENT PRIMARY KEY,
    enquiry_id INT NOT NULL,
    model_code VARCHAR(20),
    model_offered VARCHAR(100),
    vehicle_category ENUM('TRUCK', 'BUS', 'PICKUP', 'TRAILER', 'TIPPER'),
    platform VARCHAR(50),
    gear_box ENUM('MANUAL', 'AMT', 'AUTOMATIC') DEFAULT 'MANUAL',
    cabin ENUM('DAY_CAB', 'SLEEPER_CAB', 'CREW_CAB', 'SINGLE_CAB', 'DOUBLE_CAB'),
    wheelbase VARCHAR(20),
    suspension ENUM('LEAF_SPRING', 'AIR_SUSPENSION', 'PARABOLIC_LEAF') DEFAULT 'LEAF_SPRING',
    load_body_type VARCHAR(50),
    hvac ENUM('AC', 'NON_AC', 'HEATER') DEFAULT 'NON_AC',
    abs ENUM('WITH_ABS', 'WITHOUT_ABS') DEFAULT 'WITHOUT_ABS',
    tyre VARCHAR(50),
    colour VARCHAR(30),
    seating_capacity INT,
    sitting_layout VARCHAR(50),
    steering ENUM('POWER_STEERING', 'MANUAL_STEERING') DEFAULT 'MANUAL_STEERING',
    speed_governor ENUM('YES', 'NO') DEFAULT 'NO',
    emission_norms ENUM('BS6', 'BS4', 'BSVI_PHASE2') DEFAULT 'BS6',
    gps ENUM('YES', 'NO') DEFAULT 'NO',
    vehicle_length DECIMAL(5,2),
    quantity_required INT DEFAULT 1,
    expected_price DECIMAL(12,2),
    delivery_timeline VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (enquiry_id) REFERENCES enquiries(enquiry_id) ON DELETE CASCADE,
    INDEX idx_enquiry_id (enquiry_id),
    INDEX idx_model_code (model_code),
    INDEX idx_vehicle_category (vehicle_category)
);

-- Insert sample data for lookup tables
INSERT INTO lookup_tables (category, value, display_order) VALUES
-- Customer Categories
('customer_category', 'Retail', 1),
('customer_category', 'Enterprise', 2),
('customer_category', 'Government', 3),
('customer_category', 'Leasing', 4),

-- Source of Enquiry
('source_of_enquiry', 'Walk-in', 1),
('source_of_enquiry', 'Phone Call', 2),
('source_of_enquiry', 'Website', 3),
('source_of_enquiry', 'Referral', 4),
('source_of_enquiry', 'Exhibition', 5),
('source_of_enquiry', 'Campaign', 6),
('source_of_enquiry', 'Social Media', 7),

-- Vehicle Categories
('vehicle_category', 'Small Commercial Vehicle', 1),
('vehicle_category', 'Intermediate Commercial Vehicle', 2),
('vehicle_category', 'Medium & Heavy Commercial Vehicle', 3),
('vehicle_category', 'Bus - Passenger', 4),
('vehicle_category', 'Bus - School', 5),

-- Platforms
('platform', 'Bolero Pickup', 1),
('platform', 'Supro', 2),
('platform', 'Furio', 3),
('platform', 'Blazo', 4),
('platform', 'Truck & Bus', 5);

-- Insert sample users
INSERT INTO users (username, full_name, email, role) VALUES
('admin001', 'System Administrator', 'admin@tarawademotors.com', 'DEALER_ADMIN'),
('sales001', 'Rajesh Kumar', 'rajesh.kumar@tarawademotors.com', 'SALES_EXECUTIVE'),
('manager001', 'Priya Sharma', 'priya.sharma@tarawademotors.com', 'MANAGER'),
('exec002', 'Amit Singh', 'amit.singh@tarawademotors.com', 'SALES_EXECUTIVE');

-- Insert sample microhubs
INSERT INTO microhubs (microhub_name, location, region) VALUES
('Tarawade Motors Main', 'Pune, Maharashtra', 'West'),
('Tarawade Motors Branch', 'Mumbai, Maharashtra', 'West'),
('Service Center North', 'Nashik, Maharashtra', 'West');

-- Insert sample customers
INSERT INTO customers (customer_id, customer_name, customer_type, customer_category, contact_no, email_id, city, state) VALUES
('CUST001', 'ABC Transport Pvt Ltd', 'CORPORATE', 'ENTERPRISE', '9876543210', 'contact@abctransport.com', 'Pune', 'Maharashtra'),
('CUST002', 'Rajesh Patil', 'INDIVIDUAL', 'RETAIL', '9876543211', 'rajesh.patil@email.com', 'Mumbai', 'Maharashtra'),
('CUST003', 'State Transport Corporation', 'GOVERNMENT', 'GOVERNMENT', '9876543212', 'info@stc.gov.in', 'Nagpur', 'Maharashtra');

-- Insert sample vehicle models
INSERT INTO vehicle_models (model_code, model_name, vehicle_category, platform, wheelbase) VALUES
('BOLERO_PU', 'Bolero Pickup', 'PICKUP', 'Bolero Pickup', '2680'),
('SUPRO_VAN', 'Supro Van', 'TRUCK', 'Supro', '2400'),
('FURIO_7', 'Furio 7 Truck', 'TRUCK', 'Furio', '3350'),
('BLAZO_25', 'Blazo 25 Truck', 'TRUCK', 'Blazo', '4200'),
('TOURISTER', 'Tourister Bus', 'BUS', 'Truck & Bus', '5600');

-- Insert sample enquiries
INSERT INTO enquiries (enquiry_no, prospect_no, enquiry_date, prospect_date, customer_id, user_id, microhub_id, enquiry_stage, source_of_enquiry, segment) VALUES
('ENQ2025001', 'PROS2025001', '2025-01-15', '2025-01-10', 'CUST001', 2, 1, 'QUALIFIED', 'PHONE_CALL', 'ICV'),
('ENQ2025002', 'PROS2025002', '2025-01-16', '2025-01-12', 'CUST002', 3, 1, 'PROSPECT', 'WALK_IN', 'SCV'),
('ENQ2025003', 'PROS2025003', '2025-01-17', '2025-01-15', 'CUST003', 2, 2, 'PROPOSAL', 'REFERRAL', 'BUS_PASSENGER');

-- Insert sample enquiry vehicle details
INSERT INTO enquiry_vehicle_details (enquiry_id, model_code, model_offered, vehicle_category, gear_box, cabin, suspension, hvac, quantity_required) VALUES
(1, 'FURIO_7', 'Furio 7 - 4x2 Truck', 'TRUCK', 'MANUAL', 'DAY_CAB', 'LEAF_SPRING', 'NON_AC', 2),
(2, 'BOLERO_PU', 'Bolero Pickup - Single Cab', 'PICKUP', 'MANUAL', 'SINGLE_CAB', 'LEAF_SPRING', 'NON_AC', 1),
(3, 'TOURISTER', 'Tourister 41 Seater Bus', 'BUS', 'MANUAL', 'DAY_CAB', 'LEAF_SPRING', 'AC', 1);

-- Create indexes for better performance
CREATE INDEX idx_enquiry_customer_date ON enquiries(customer_id, enquiry_date);
CREATE INDEX idx_vehicle_details_category ON enquiry_vehicle_details(vehicle_category, model_code);
CREATE INDEX idx_customers_type_category ON customers(customer_type, customer_category);

-- Create views for common queries
CREATE VIEW enquiry_summary AS
SELECT 
    e.enquiry_no,
    e.enquiry_date,
    c.customer_name,
    c.customer_type,
    u.full_name as sales_person,
    m.microhub_name,
    e.enquiry_stage,
    e.source_of_enquiry,
    e.segment,
    evd.model_offered,
    evd.quantity_required
FROM enquiries e
JOIN customers c ON e.customer_id = c.customer_id
JOIN users u ON e.user_id = u.user_id
LEFT JOIN microhubs m ON e.microhub_id = m.microhub_id
LEFT JOIN enquiry_vehicle_details evd ON e.enquiry_id = evd.enquiry_id
WHERE e.is_active = TRUE;

-- Create view for vehicle specifications
CREATE VIEW vehicle_specifications AS
SELECT 
    evd.detail_id,
    e.enquiry_no,
    evd.model_code,
    evd.model_offered,
    evd.vehicle_category,
    evd.gear_box,
    evd.cabin,
    evd.suspension,
    evd.hvac,
    evd.abs,
    evd.emission_norms,
    evd.quantity_required,
    evd.expected_price
FROM enquiry_vehicle_details evd
JOIN enquiries e ON evd.enquiry_id = e.enquiry_id
WHERE e.is_active = TRUE;

-- Show table structure
SHOW TABLES;

-- Display sample data
SELECT 'Enquiry Summary' as Info;
SELECT * FROM enquiry_summary LIMIT 5;

SELECT 'Vehicle Specifications' as Info;
SELECT * FROM vehicle_specifications LIMIT 5;

-- Generate auto-increment sequences for enquiry numbers
DELIMITER //
CREATE FUNCTION generate_enquiry_no() 
RETURNS VARCHAR(20)
READS SQL DATA
DETERMINISTIC
BEGIN
    DECLARE next_id INT;
    DECLARE year_part VARCHAR(4);
    DECLARE enquiry_no VARCHAR(20);
    
    SET year_part = YEAR(CURDATE());
    
    SELECT COALESCE(MAX(CAST(SUBSTRING(enquiry_no, 4, 7) AS UNSIGNED)), 0) + 1 
    INTO next_id 
    FROM enquiries 
    WHERE enquiry_no LIKE CONCAT('ENQ', year_part, '%');
    
    SET enquiry_no = CONCAT('ENQ', year_part, LPAD(next_id, 3, '0'));
    
    RETURN enquiry_no;
END//
DELIMITER ;

-- Generate auto-increment sequences for prospect numbers
DELIMITER //
CREATE FUNCTION generate_prospect_no() 
RETURNS VARCHAR(20)
READS SQL DATA
DETERMINISTIC
BEGIN
    DECLARE next_id INT;
    DECLARE year_part VARCHAR(4);
    DECLARE prospect_no VARCHAR(20);
    
    SET year_part = YEAR(CURDATE());
    
    SELECT COALESCE(MAX(CAST(SUBSTRING(prospect_no, 5, 7) AS UNSIGNED)), 0) + 1 
    INTO next_id 
    FROM enquiries 
    WHERE prospect_no LIKE CONCAT('PROS', year_part, '%');
    
    SET prospect_no = CONCAT('PROS', year_part, LPAD(next_id, 3, '0'));
    
    RETURN prospect_no;
END//
DELIMITER ;

COMMIT;