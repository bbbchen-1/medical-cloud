-- Medical Cloud Database Initialization
CREATE DATABASE IF NOT EXISTS medical_cloud DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE medical_cloud;

-- Auth
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL,
    role_code VARCHAR(50) NOT NULL,
    description VARCHAR(255),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    nickname VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(20),
    role_id BIGINT,
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- Patient
CREATE TABLE IF NOT EXISTS patient (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    id_card VARCHAR(20),
    gender VARCHAR(10),
    birth_date DATE,
    phone VARCHAR(20),
    address VARCHAR(255),
    blood_type VARCHAR(10),
    allergy_history TEXT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- Doctor
CREATE TABLE IF NOT EXISTS department (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    code VARCHAR(20),
    description VARCHAR(255),
    location VARCHAR(100),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS doctor (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    department_id BIGINT,
    title VARCHAR(50),
    specialty VARCHAR(100),
    phone VARCHAR(20),
    email VARCHAR(100),
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS schedule (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    doctor_id BIGINT NOT NULL,
    work_date DATE NOT NULL,
    start_time TIME,
    end_time TIME,
    max_appointments INT DEFAULT 20,
    booked_count INT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- Appointment
CREATE TABLE IF NOT EXISTS appointment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    schedule_id BIGINT,
    appointment_time DATETIME,
    status VARCHAR(20) DEFAULT 'PENDING',
    remark VARCHAR(255),
    patient_name VARCHAR(50),
    doctor_name VARCHAR(50),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- Record
CREATE TABLE IF NOT EXISTS medical_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    appointment_id BIGINT,
    visit_time DATETIME,
    chief_complaint TEXT,
    present_illness TEXT,
    patient_name VARCHAR(50),
    doctor_name VARCHAR(50),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS diagnosis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    record_id BIGINT NOT NULL,
    icd_code VARCHAR(20),
    diagnosis_name VARCHAR(100) NOT NULL,
    diagnosis_type VARCHAR(20),
    description TEXT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS prescription (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    record_id BIGINT NOT NULL,
    medicine_id BIGINT,
    medicine_name VARCHAR(100),
    dosage VARCHAR(50),
    frequency VARCHAR(50),
    quantity INT,
    usage_method VARCHAR(100),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- Pharmacy
CREATE TABLE IF NOT EXISTS medicine (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    code VARCHAR(50),
    category VARCHAR(50),
    specification VARCHAR(100),
    unit VARCHAR(20),
    price DECIMAL(10,2),
    manufacturer VARCHAR(100),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS inventory (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    medicine_id BIGINT NOT NULL,
    quantity INT DEFAULT 0,
    min_stock INT DEFAULT 10,
    expiry_date DATE,
    batch_no VARCHAR(50),
    warehouse VARCHAR(50),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- Sample Data
INSERT INTO sys_role (role_name, role_code, description) VALUES
('管理员', 'ADMIN', '系统管理员'),
('普通用户', 'USER', '普通用户');

INSERT INTO sys_user (username, password, nickname, email, phone, role_id, status) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '管理员', 'admin@medical.com', '13800000001', 1, 1),
('doctor1', 'e10adc3949ba59abbe56e057f20f883e', '张医生', 'doctor1@medical.com', '13800000002', 2, 1);

INSERT INTO department (name, code, description, location) VALUES
('内科', 'NK', '内科门诊', '1号楼2层'),
('外科', 'WK', '外科门诊', '1号楼3层'),
('儿科', 'EK', '儿科门诊', '2号楼1层');

INSERT INTO doctor (name, department_id, title, specialty, phone, email, status) VALUES
('张医生', 1, '主任医师', '心血管', '13900000001', 'zhang@medical.com', 1),
('李医生', 2, '副主任医师', '骨科', '13900000002', 'li@medical.com', 1),
('王医生', 3, '主治医师', '儿科', '13900000003', 'wang@medical.com', 1);

INSERT INTO patient (name, id_card, gender, birth_date, phone, address, blood_type) VALUES
('张三', '110101199001011234', '男', '1990-01-01', '13700000001', '北京市朝阳区', 'A'),
('李四', '110101199202021234', '女', '1992-02-02', '13700000002', '北京市海淀区', 'B'),
('王五', '110101198803031234', '男', '1988-03-03', '13700000003', '北京市西城区', 'O');

INSERT INTO schedule (doctor_id, work_date, start_time, end_time, max_appointments, booked_count) VALUES
(1, CURDATE(), '08:00:00', '12:00:00', 20, 0),
(1, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '08:00:00', '12:00:00', 20, 0),
(2, CURDATE(), '14:00:00', '18:00:00', 15, 0);

INSERT INTO medicine (name, code, category, specification, unit, price, manufacturer) VALUES
('阿莫西林', 'M001', '抗生素', '0.25g*24粒', '盒', 15.50, '华北制药'),
('布洛芬', 'M002', '解热镇痛', '0.2g*20片', '盒', 12.00, '中美史克'),
('维生素C', 'M003', '维生素', '0.1g*100片', '瓶', 8.00, '养生堂');

INSERT INTO inventory (medicine_id, quantity, min_stock, expiry_date, batch_no, warehouse) VALUES
(1, 500, 50, '2026-12-31', 'B20240101', '主仓库'),
(2, 300, 30, '2026-06-30', 'B20240201', '主仓库'),
(3, 1000, 100, '2027-01-01', 'B20240301', '主仓库');

INSERT INTO appointment (patient_id, doctor_id, schedule_id, appointment_time, status, patient_name, doctor_name) VALUES
(1, 1, 1, NOW(), 'CONFIRMED', '张三', '张医生');

INSERT INTO medical_record (patient_id, doctor_id, appointment_id, visit_time, chief_complaint, present_illness, patient_name, doctor_name) VALUES
(1, 1, 1, NOW(), '头痛三天', '持续性头痛，无发热', '张三', '张医生');

INSERT INTO diagnosis (record_id, icd_code, diagnosis_name, diagnosis_type, description) VALUES
(1, 'R51', '头痛', '主要诊断', '紧张性头痛');

INSERT INTO prescription (record_id, medicine_id, medicine_name, dosage, frequency, quantity, usage_method) VALUES
(1, 2, '布洛芬', '0.2g', '每日三次', 1, '饭后口服');
