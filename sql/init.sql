-- ============================================
-- 学生管理系统 - 数据库初始化脚本
-- 可重复执行：已存在的库/表会自动跳过，不会报错
-- 执行方式：mysql -u root -p < sql/init.sql
-- ============================================

-- 0. 统一客户端字符集（避免中文乱码）
SET NAMES utf8mb4;

-- 1. 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS studentmanagesystem
    DEFAULT CHARACTER SET utf8mb4;

-- 2. 使用该数据库
USE studentmanagesystem;

-- 3. 公共登录表：三种角色共有的账号信息
CREATE TABLE IF NOT EXISTS t_user (
    id       INT AUTO_INCREMENT PRIMARY KEY,     -- 账号编号，自增主键
    username VARCHAR(50)  NOT NULL UNIQUE,       -- 登录名，全局唯一
    password VARCHAR(100) NOT NULL,              -- 登录密码
    role     ENUM('STUDENT', 'TEACHER', 'ADMIN') NOT NULL  -- 角色
);

-- 4. 学生明细表：学生特有的资料，通过 user_id 关联登录账号
CREATE TABLE IF NOT EXISTS student (
    id      VARCHAR(20) PRIMARY KEY,             -- 学号
    user_id INT NOT NULL UNIQUE,                 -- 外键，指向 t_user.id
    name    VARCHAR(50) NOT NULL,                -- 姓名
    age     INT,                                 -- 年龄
    gender  VARCHAR(10),                         -- 性别
    major   VARCHAR(50),                         -- 专业
    FOREIGN KEY (user_id) REFERENCES t_user(id)
);

-- 5. 初始数据：默认管理员
-- INSERT IGNORE：如果 admin 已存在则跳过，不会重复插入
INSERT IGNORE INTO t_user (username, password, role)
VALUES ('ba4rnr', '114514', 'ADMIN');
