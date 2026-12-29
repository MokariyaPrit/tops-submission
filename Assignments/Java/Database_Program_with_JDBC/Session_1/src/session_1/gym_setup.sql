-- Gym: FitZone Fitness Club
-- Database setup script: gym_setup.sql

CREATE DATABASE IF NOT EXISTS gym_db;
USE gym_db;

DROP TABLE IF EXISTS members;

CREATE TABLE members (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(60),
    city VARCHAR(30),
    `plan` VARCHAR(10),
    monthly_fee DECIMAL(8,2),
    `status` VARCHAR(10) DEFAULT 'ACTIVE'
);

INSERT INTO members (full_name, city, `plan`, monthly_fee, `status`) VALUES
('Aarav Patel', 'Ahmedabad', 'MONTHLY', 1200.00, 'ACTIVE'),
('Diya Shah', 'Surat', 'QUARTERLY', 1800.00, 'ACTIVE'),
('Rohan Mehta', 'Vadodara', 'ANNUAL', 2500.00, 'ACTIVE'),
('Ananya Desai', 'Rajkot', 'MONTHLY', 900.00, 'ACTIVE'),
('Vivaan Joshi', 'Ahmedabad', 'QUARTERLY', 1500.00, 'ACTIVE'),
('Kavya Nair', 'Mumbai', 'ANNUAL', 2200.00, 'ACTIVE'),
('Ishaan Rao', 'Pune', 'MONTHLY', 800.00, 'ACTIVE'),
('Mira Iyer', 'Surat', 'QUARTERLY', 2000.00, 'ACTIVE'),
('Aditya Kulkarni', 'Vadodara', 'ANNUAL', 2400.00, 'ACTIVE'),
('Saanvi Shah', 'Rajkot', 'MONTHLY', 1100.00, 'ACTIVE');

SELECT * FROM members;
