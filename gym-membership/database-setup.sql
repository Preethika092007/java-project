-- PostgreSQL Database Setup Script
-- Run this in pgAdmin or psql

-- Create database
CREATE DATABASE gym_db;

-- Connect to gym_db and create table (Spring Boot will auto-create, but this is for reference)
-- The table will be auto-created by Hibernate with the following structure:

/*
CREATE TABLE membership (
    id BIGSERIAL PRIMARY KEY,
    membership_type VARCHAR(31) NOT NULL,
    member_name VARCHAR(255),
    validity_date DATE,
    attendance_count INTEGER DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE
);
*/