-- =====================================
-- Sample Data for Gym Management System
-- =====================================

-- 1. Trainers
INSERT INTO trainers (
    full_name, age, contact, email, address, emergency_contact, gender,
    date_of_birth, specializations, certifications, languages, awards,
    experience, past_gym, working_hours, working_days, preferred_location,
    personal_training, online_coaching, salary_type, salary,
    bank_account, ifsc, date_joined
) VALUES
('Amit Sharma', 32, '9876543210', 'amit.sharma@gmail.com', 'Delhi',
 '9876500000', 'Male', '1992-03-15', 'Weight Training, Cardio',
 'ACE Certified', 'English, Hindi', 'Best Trainer 2022',
 8, 'Gold Gym', '6AM-2PM', 'Mon-Sat', 'Delhi',
 TRUE, TRUE, 'Monthly', 35000.00, '123456789012', 'SBIN0001234', '2023-01-10'),

('Neha Verma', 28, '9123456780', 'neha.verma@gmail.com', 'Mumbai',
 '9123400000', 'Female', '1996-07-21', 'Yoga, Zumba',
 'Yoga Alliance', 'English, Hindi', NULL,
 5, 'Cult Fit', '2PM-10PM', 'Mon-Fri', 'Mumbai',
 TRUE, FALSE, 'Monthly', 30000.00, '987654321098', 'HDFC0005678', '2023-06-05');

-- 2. Membership Plans
INSERT INTO membership_plans (
    plan_name, duration_months, cost, description, benefits
) VALUES
('Basic', 1, 1500.00, 'Basic gym access', 'Gym access, Locker'),
('Standard', 3, 4000.00, 'Standard plan', 'Gym + Cardio + Group classes'),
('Premium', 6, 7000.00, 'All inclusive plan', 'All access + Personal Trainer');

-- 3. Members
INSERT INTO members (
    name, contact, age, email, address, emergency_contact, plan,
    height, weight, health_conditions, trainer, workout_time,
    diet, goal, notes, joining_date
) VALUES
('Rahul Singh', '9000011111', 24, 'rahul@gmail.com', 'Noida',
 '9000099999', 'Standard', 175.5, 72.3, 'None', 'Amit Sharma',
 'Morning', 'High Protein', 'Muscle Gain', 'Regular member', '2024-02-01'),

('Pooja Mehta', '9000022222', 27, 'pooja@gmail.com', 'Pune',
 '9000088888', 'Premium', 162.0, 60.0, 'Asthma', 'Neha Verma',
 'Evening', 'Low Carb', 'Weight Loss', NULL, '2024-03-10');

-- 4. Payments
INSERT INTO payments (
    member_name, plan, amount, payment_date, due_date,
    transaction_id, payment_method, status
) VALUES
('Rahul Singh', 'Standard', 4000.00, '2024-02-01', '2024-05-01',
 'TXN10001', 'UPI', 'Paid'),

('Pooja Mehta', 'Premium', 7000.00, '2024-03-10', '2024-09-10',
 'TXN10002', 'Card', 'Pending');

-- 5. Attendance
INSERT INTO attendance (
    member_name, attendance_date, check_in_time,
    check_out_time, status, notes
) VALUES
('Rahul Singh', '2024-06-20', '06:10:00', '07:30:00', 'Present', NULL),
('Pooja Mehta', '2024-06-20', '18:05:00', '19:10:00', 'Present', 'Good session');

-- 6. Equipment
INSERT INTO equipment (
    name, brand, model, serial_number, cost, category,
    status, `condition`, location, purchase_date,
    last_maintenance, next_maintenance, supplier,
    warranty, usage_instructions, notes
) VALUES
('Treadmill', 'PowerMax', 'TM-200', 'SN-TM-001', 85000.00, 'Cardio',
 'Active', 'Good', 'Floor 1', '2023-01-15',
 '2024-01-10', '2025-01-10', 'Fitness India',
 '2 Years', 'Do not exceed speed limits', NULL),

('Dumbbell Set', 'Kore', 'DB-50', 'SN-DB-050', 12000.00, 'Strength',
 'Active', 'Excellent', 'Floor 2', '2023-03-20',
 NULL, NULL, 'Gym Store',
 '1 Year', 'Handle with care', 'New set');