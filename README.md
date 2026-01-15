Fitness App - Database Integration
Project Overview
This project is a fitness tracking system that allows users to manage their workout routines. 
In this milestone, the core logic is connected to a PostgreSQL database to persist data.

Features (CRUD Operations)
The application implements full CRUD functionality for workout data:

Create: Automatic table generation and adding new users/workouts to the database.
Read: Fetching and displaying all users and workout logs.
Update: Ability to update existing workout names by their ID.
Delete: Removing specific workout records from the system.

Database Schema
The project uses two interconnected tables in DBMS Postgres:

users: Stores user credentials (id, username, email, password).
workouts: Stores workout details linked to a user via user_id (Foreign Key).

Includes ON DELETE CASCADE to maintain data integrity.

Technologies Used
Java (OOP Principles)
PostgreSQL
JDBC (Java Database Connectivity)

How to Run
Database Setup: Create a database named fitnessdb in your PostgreSQL.
Configuration: Update the ConnectionDB.java file with your Postgres credentials:
URL: jdbc:postgresql://localhost:5432/fitnessdb
USER: postgres
PASS: your_password

Execution: Run the Main.java file.
It will automatically create the necessary tables if they don't exist and perform demonstration operations.