-- =============================================
-- СОЗДАНИЕ БАЗЫ ДАННЫХ ДЛЯ MYSQL
-- =============================================

-- Создание базы данных (если не существует)
CREATE DATABASE IF NOT EXISTS student_group_db 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

-- Использовать базу данных
USE student_group_db;

-- =============================================
-- УДАЛЕНИЕ СУЩЕСТВУЮЩИХ ТАБЛИЦ
-- =============================================
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS groups_table;
DROP TABLE IF EXISTS specialities;
DROP TABLE IF EXISTS qualifications;
DROP TABLE IF EXISTS form_educations;

SET FOREIGN_KEY_CHECKS = 1;

-- =============================================
-- СОЗДАНИЕ ТАБЛИЦ
-- =============================================

-- Таблица квалификаций
CREATE TABLE qualifications (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name_qualification VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица форм обучения
CREATE TABLE form_educations (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name_form VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица направлений подготовки
CREATE TABLE specialities (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name_speciality VARCHAR(200) NOT NULL,
    profile VARCHAR(200) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица групп
CREATE TABLE groups_table (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    id_speciality BIGINT NOT NULL,
    id_qualification BIGINT NOT NULL,
    id_form_education BIGINT NOT NULL,
    faculty VARCHAR(200) NOT NULL,
    name VARCHAR(50) NOT NULL UNIQUE,
    course INT NOT NULL,
    count_student INT NOT NULL,
    count_subgroup INT NOT NULL,
    FOREIGN KEY (id_speciality) REFERENCES specialities(id) ON DELETE RESTRICT,
    FOREIGN KEY (id_qualification) REFERENCES qualifications(id) ON DELETE RESTRICT,
    FOREIGN KEY (id_form_education) REFERENCES form_educations(id) ON DELETE RESTRICT,
    INDEX idx_speciality (id_speciality),
    INDEX idx_qualification (id_qualification),
    INDEX idx_form_education (id_form_education),
    INDEX idx_course (course)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;