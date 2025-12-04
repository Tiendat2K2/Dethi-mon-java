CREATE DATABASE IF NOT EXISTS baithi;
USE baithi;
create database baithi;
CREATE TABLE  user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    exp_in_year INT DEFAULT NULL,
    pro_skill VARCHAR(50) DEFAULT NULL,
    project_id INT DEFAULT NULL,
    role VARCHAR(50)
);

-- Thêm dữ liệu mẫu cho MANAGER
INSERT INTO user (full_name, email, password, exp_in_year, project_id, role)
VALUES
('manager', 'manager@gmail.com', '123456', 5, 101, 'MANAGER');

-- Thêm dữ liệu mẫu cho EMPLOYEE
INSERT INTO user (full_name, email, password, pro_skill, project_id, role)
VALUES
('employe', 'employee@gmail.com', '123456', 'Java', 101, 'EMPLOYEE');
select * from user;

