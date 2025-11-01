# Gym Membership Management System

## OOP Principles Implementation

### 1. Encapsulation
- Private fields in `Membership` class (id, memberName, validityDate, attendanceCount, isActive)
- Public getter/setter methods for controlled access
- Protected constructors to prevent direct instantiation

### 2. Abstraction
- Abstract `Membership` class with abstract methods:
  - `register()`
  - `renew()`
  - `getMembershipType()`
- Common `trackAttendance()` method implementation

### 3. Inheritance
- `MonthlyMembership` extends `Membership`
- `AnnualMembership` extends `Membership`
- Both inherit common properties and methods

### 4. Polymorphism
- Override `renew()` method in each subclass:
  - MonthlyMembership: 5% renewal discount
  - AnnualMembership: 15% renewal discount
- Different behavior based on membership type

## Setup Instructions

### Prerequisites
1. Java 17+
2. PostgreSQL
3. Spring Tool Suite (STS)

### Database Setup
1. Install PostgreSQL and pgAdmin
2. Create database: `gym_db`
3. Update credentials in `application.properties`

### Running the Application
1. Import project in STS
2. Run as Spring Boot Application
3. Access: http://localhost:8080

### Features
- Register new members (Monthly/Annual)
- Track attendance
- Renew memberships with discounts
- View all members and their status