CREATE DATABASE gymDB;
use gymDB;
-- ===============================
-- Gym Management Database Tables
-- ===============================

-- 1. Trainers Table
CREATE TABLE trainers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100),
    age INT,
    contact VARCHAR(20),
    email VARCHAR(100),
    address TEXT,
    emergency_contact VARCHAR(20),
    gender VARCHAR(10),
    date_of_birth DATE,
    specializations TEXT,
    certifications TEXT,
    languages VARCHAR(100),
    awards TEXT,
    experience INT,
    past_gym VARCHAR(100),
    working_hours VARCHAR(50),
    working_days VARCHAR(50),
    preferred_location VARCHAR(100),
    personal_training BOOLEAN DEFAULT FALSE,
    online_coaching BOOLEAN DEFAULT FALSE,
    salary_type VARCHAR(20),
    salary DECIMAL(10,2),
    bank_account VARCHAR(30),
    ifsc VARCHAR(20),
    date_joined DATE
);

-- 2. Payments Table
CREATE TABLE payments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_name VARCHAR(100),
    plan VARCHAR(50),
    amount DECIMAL(10,2),
    payment_date DATE,
    due_date DATE,
    transaction_id VARCHAR(100),
    payment_method VARCHAR(50),
    status VARCHAR(20)
);

-- 3. Membership Plans Table
CREATE TABLE membership_plans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    plan_name VARCHAR(100),
    duration_months INT,
    cost DECIMAL(10,2),
    description TEXT,
    benefits TEXT
);

-- 4. Members Table
CREATE TABLE members (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    contact VARCHAR(20),
    age INT,
    email VARCHAR(100),
    address TEXT,
    emergency_contact VARCHAR(20),
    plan VARCHAR(50),
    height DECIMAL(5,2),
    weight DECIMAL(5,2),
    health_conditions TEXT,
    trainer VARCHAR(100),
    workout_time VARCHAR(50),
    diet TEXT,
    goal TEXT,
    notes TEXT,
    joining_date DATE
);

-- 5. Attendance Table
CREATE TABLE attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_name VARCHAR(100),
    attendance_date DATE,
    check_in_time TIME,
    check_out_time TIME,
    status VARCHAR(20),
    notes TEXT
);

-- 6. Equipment Table
CREATE TABLE equipment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    brand VARCHAR(100),
    model VARCHAR(100),
    serial_number VARCHAR(100),
    cost DECIMAL(10,2),
    category VARCHAR(50),
    status VARCHAR(50),
    `condition` VARCHAR(50),
    location VARCHAR(100),
    purchase_date DATE,
    last_maintenance DATE,
    next_maintenance DATE,
    supplier VARCHAR(100),
    warranty VARCHAR(50),
    usage_instructions TEXT,
    notes TEXT
);  