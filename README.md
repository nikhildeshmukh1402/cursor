# Dealer Management System Database

This MySQL database schema is designed for Mahindra Truck and Bus Dealer Management System, specifically for the Enquiry Creation module shown in the provided interface.

## Database Overview

The database `dealer_management_system` contains all the fields and functionalities required for managing customer enquiries for commercial vehicles including trucks, buses, pickups, and other commercial vehicles.

## Tables Structure

### Core Tables

1. **customers** - Customer master data
2. **users** - System users (sales executives, managers, admins)
3. **microhubs** - Dealer locations/microhubs
4. **vehicle_models** - Master data for vehicle models
5. **enquiries** - Main enquiry information
6. **enquiry_vehicle_details** - Detailed vehicle specifications for each enquiry
7. **lookup_tables** - Dropdown values and reference data

## Key Features

### 1. Enquiry Information Management
- Prospect and Enquiry number generation
- Customer type classification (Individual, Corporate, Government, Fleet Operator)
- Customer category (Retail, Enterprise, Government, Leasing)
- Source of enquiry tracking
- Enquiry stage management (Prospect → Qualified → Proposal → Negotiation → Closed)

### 2. Vehicle Specification Management
All vehicle specifications from the form:
- Model Code and Model Offered
- Vehicle Category (Truck, Bus, Pickup, Trailer, Tipper)
- Platform, Gear box, Cabin type
- Wheelbase, Suspension, Load body type
- HVAC, ABS, Tyre specifications
- Colour, Seating capacity, Sitting layout
- Steering, Speed governor, Emission norms
- GPS, Vehicle length

### 3. Business Logic Features
- Auto-generated enquiry and prospect numbers
- Foreign key relationships maintaining data integrity
- Indexes for optimal query performance
- Views for common business queries
- Sample data for testing

## Installation Instructions

### Prerequisites
- MySQL Server 5.7 or higher
- MySQL Workbench (recommended for GUI)

### Setup Steps

1. **Open MySQL Workbench**
2. **Connect to your MySQL server**
3. **Execute the SQL file:**
   - File → Open SQL Script → Select `dealer_management_system.sql`
   - Execute the script (Ctrl+Shift+Enter)

4. **Verify Installation:**
   ```sql
   USE dealer_management_system;
   SHOW TABLES;
   ```

## Database Schema Details

### Primary Tables Relationships

```
customers (1) ←→ (M) enquiries
users (1) ←→ (M) enquiries
microhubs (1) ←→ (M) enquiries
enquiries (1) ←→ (M) enquiry_vehicle_details
vehicle_models (1) ←→ (M) enquiry_vehicle_details
```

### Key Business Rules

1. **Customer ID**: Alphanumeric identifier (e.g., "CUST001")
2. **Enquiry Numbers**: Auto-generated format "ENQ{YEAR}{SEQUENCE}" (e.g., "ENQ2025001")
3. **Prospect Numbers**: Auto-generated format "PROS{YEAR}{SEQUENCE}" (e.g., "PROS2025001")
4. **Enquiry Stages**: PROSPECT → QUALIFIED → PROPOSAL → NEGOTIATION → CLOSED_WON/CLOSED_LOST
5. **Vehicle Categories**: TRUCK, BUS, PICKUP, TRAILER, TIPPER

## Sample Queries

### 1. Get all enquiries with customer details
```sql
SELECT * FROM enquiry_summary;
```

### 2. Get vehicle specifications for enquiries
```sql
SELECT * FROM vehicle_specifications;
```

### 3. Find enquiries by customer type
```sql
SELECT e.enquiry_no, c.customer_name, e.enquiry_stage
FROM enquiries e
JOIN customers c ON e.customer_id = c.customer_id
WHERE c.customer_type = 'CORPORATE';
```

### 4. Get enquiries by date range
```sql
SELECT enquiry_no, customer_id, enquiry_date, enquiry_stage
FROM enquiries
WHERE enquiry_date BETWEEN '2025-01-01' AND '2025-01-31';
```

### 5. Vehicle category wise enquiry count
```sql
SELECT evd.vehicle_category, COUNT(*) as enquiry_count
FROM enquiry_vehicle_details evd
GROUP BY evd.vehicle_category;
```

## Functions Available

### Auto-Number Generation
```sql
-- Generate new enquiry number
SELECT generate_enquiry_no();

-- Generate new prospect number  
SELECT generate_prospect_no();
```

## Data Dictionary

### Enquiries Table Fields
| Field | Type | Description | Maps to Form Field |
|-------|------|-------------|-------------------|
| enquiry_no | VARCHAR(20) | Unique enquiry number | Enquiry No. |
| prospect_no | VARCHAR(20) | Prospect number | Prospect No. |
| enquiry_date | DATE | Date of enquiry | Enquiry Date |
| prospect_date | DATE | Prospect date | Prospect Date |
| customer_id | VARCHAR(20) | Customer identifier | Customer Id |
| enquiry_stage | ENUM | Current stage | Enquiry Stage |
| source_of_enquiry | ENUM | Source of enquiry | Source of Enquiry |
| segment | ENUM | Business segment | Segment |

### Enquiry Vehicle Details Fields
| Field | Type | Description | Maps to Form Field |
|-------|------|-------------|-------------------|
| model_code | VARCHAR(20) | Model code | Model Code |
| model_offered | VARCHAR(100) | Model offered | Model Offered |
| vehicle_category | ENUM | Category | Vehicle Category |
| platform | VARCHAR(50) | Platform | Platform |
| gear_box | ENUM | Transmission type | Gear box |
| cabin | ENUM | Cabin type | Cabin |
| wheelbase | VARCHAR(20) | Wheelbase | Wheelbase |
| suspension | ENUM | Suspension type | Suspension |
| load_body_type | VARCHAR(50) | Body type | Load Body Type |
| hvac | ENUM | AC/Heater | HVAC |
| abs | ENUM | ABS availability | ABS |
| tyre | VARCHAR(50) | Tyre specifications | Tyre |
| colour | VARCHAR(30) | Vehicle colour | Colour |
| seating_capacity | INT | Seating capacity | Seating Capacity |
| sitting_layout | VARCHAR(50) | Seating layout | Sitting Layout |
| steering | ENUM | Steering type | Steering |
| speed_governor | ENUM | Speed governor | Speed Governor |
| emission_norms | ENUM | Emission standards | Emission Norms |
| gps | ENUM | GPS availability | GPS |
| vehicle_length | DECIMAL(5,2) | Vehicle length | Vehicle Length |

## Maintenance

### Regular Tasks
1. **Backup database regularly**
2. **Monitor index performance**
3. **Archive old enquiries** (consider archiving enquiries older than 2 years)
4. **Update lookup_tables** as new options become available

### Adding New Dropdown Values
```sql
-- Add new customer category
INSERT INTO lookup_tables (category, value, display_order) 
VALUES ('customer_category', 'New Category', 5);

-- Add new vehicle platform
INSERT INTO lookup_tables (category, value, display_order) 
VALUES ('platform', 'New Platform', 6);
```

## Support

For database-related issues:
1. Check MySQL error logs
2. Verify foreign key constraints
3. Ensure proper indexing for performance
4. Use EXPLAIN for query optimization

## Version Information
- Database Version: 1.0
- MySQL Version: 5.7+
- Created: January 2025
- Last Updated: January 2025

---

*This database schema supports the complete Dealer Management System for Mahindra Truck and Bus enquiry management process.*