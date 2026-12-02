CREATE DATABASE mining_system;
USE mining_system;
-- USERS
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50),
    role VARCHAR(20)
);

-- MACHINES
CREATE TABLE machines (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    location VARCHAR(100),
    status VARCHAR(50)
);

-- TASKS
CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    machine_id INT,
    description TEXT,
    assigned_to VARCHAR(50),
    status VARCHAR(50)
);

-- REPORTS
CREATE TABLE reports (
    id INT AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    technician VARCHAR(50),
    report TEXT,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);