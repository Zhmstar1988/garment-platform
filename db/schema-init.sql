-- ========================================================================
-- Garment Production Microservice Platform - Schema Init
-- 服装生产管理微服务平台 初始化数据库脚本
-- MySQL 8.0+, UTF8MB4
-- ========================================================================

CREATE DATABASE IF NOT EXISTS `garment_platform` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `garment_platform`;

-- ========================================================================
-- 用户与认证 (auth-service, user-service)
-- ========================================================================

DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` VARCHAR(64) NOT NULL COMMENT '用户名',
  `password` VARCHAR(128) NOT NULL COMMENT '密码(加密)',
  `real_name` VARCHAR(64) DEFAULT NULL COMMENT '真实姓名',
  `phone` VARCHAR(32) DEFAULT NULL COMMENT '手机号',
  `email` VARCHAR(128) DEFAULT NULL COMMENT '邮箱',
  `role` VARCHAR(32) DEFAULT 'USER' COMMENT '角色',
  `status` TINYINT DEFAULT 1 COMMENT '状态:1正常,0禁用',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

DROP TABLE IF EXISTS `token`;
CREATE TABLE `token` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `token` VARCHAR(256) NOT NULL COMMENT 'Token值',
  `role` VARCHAR(32) DEFAULT NULL COMMENT '角色',
  `expire_time` BIGINT DEFAULT NULL COMMENT '过期时间戳',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_token` (`token`(64))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Token表';

-- ========================================================================
-- 订单 (order-service)
-- ========================================================================

DROP TABLE IF EXISTS `dingdan`;
CREATE TABLE `dingdan` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_no` VARCHAR(64) NOT NULL COMMENT '订单编号',
  `customer` VARCHAR(128) DEFAULT NULL COMMENT '客户姓名',
  `contact_phone` VARCHAR(32) DEFAULT NULL COMMENT '联系电话',
  `garment_name` VARCHAR(200) DEFAULT NULL COMMENT '生产物品',
  `quantity` INT DEFAULT 0 COMMENT '生产数量',
  `style_no` VARCHAR(64) DEFAULT NULL COMMENT '款号',
  `unit_price` DECIMAL(12,2) DEFAULT 0 COMMENT '单价',
  `total_amount` DECIMAL(12,2) DEFAULT 0 COMMENT '总金额',
  `delivery_date` DATE DEFAULT NULL COMMENT '交货日期',
  `raw_material` TEXT COMMENT '生产原料',
  `order_time` DATETIME DEFAULT NULL COMMENT '下单时间',
  `status` VARCHAR(32) DEFAULT 'PENDING' COMMENT '状态',
  `progress` VARCHAR(32) DEFAULT '0' COMMENT '生产进度',
  `remark` TEXT,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_customer` (`customer`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ========================================================================
-- 人事排班 (hr-service)
-- ========================================================================

DROP TABLE IF EXISTS `renshianpai`;
CREATE TABLE `renshianpai` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` BIGINT DEFAULT NULL COMMENT '关联用户ID',
  `employee_name` VARCHAR(64) DEFAULT NULL COMMENT '姓名',
  `position` VARCHAR(64) DEFAULT NULL COMMENT '职位',
  `department` VARCHAR(128) DEFAULT NULL COMMENT '部门',
  `photo` VARCHAR(512) DEFAULT NULL COMMENT '照片',
  `schedule_date` DATE DEFAULT NULL COMMENT '排班日期',
  `shift` VARCHAR(32) DEFAULT NULL COMMENT '班次',
  `start_time` TIME DEFAULT NULL COMMENT '上班时间',
  `end_time` TIME DEFAULT NULL COMMENT '下班时间',
  `appoint_time` VARCHAR(32) DEFAULT NULL COMMENT '任职时间',
  `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_schedule_date` (`schedule_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人事排班表';

-- ========================================================================
-- 考勤 (attendance-service)
-- ========================================================================

DROP TABLE IF EXISTS `kaoqin`;
CREATE TABLE `kaoqin` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` BIGINT DEFAULT NULL COMMENT '用户ID',
  `employee_name` VARCHAR(64) DEFAULT NULL COMMENT '姓名',
  `attendance_date` DATE DEFAULT NULL COMMENT '考勤日期',
  `check_in` DATETIME DEFAULT NULL COMMENT '上班打卡时间',
  `check_out` DATETIME DEFAULT NULL COMMENT '下班打卡时间',
  `status` VARCHAR(32) DEFAULT 'NORMAL' COMMENT '状态',
  `attendance_type` VARCHAR(32) DEFAULT NULL COMMENT '考勤类型',
  `longitude` FLOAT DEFAULT NULL COMMENT '经度',
  `latitude` FLOAT DEFAULT NULL COMMENT '纬度',
  `address` VARCHAR(256) DEFAULT NULL COMMENT '地址',
  `work_hours` DOUBLE DEFAULT 0 COMMENT '工时',
  `remark` VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_date` (`user_id`, `attendance_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考勤表';

-- ========================================================================
-- 工资 (payroll-service)
-- ========================================================================

DROP TABLE IF EXISTS `gongzi`;
CREATE TABLE `gongzi` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` BIGINT DEFAULT NULL COMMENT '用户ID',
  `employee_name` VARCHAR(64) DEFAULT NULL COMMENT '姓名',
  `account_no` VARCHAR(64) DEFAULT NULL COMMENT '账号',
  `period` VARCHAR(16) DEFAULT NULL COMMENT '工资年月',
  `base_salary` DECIMAL(12,2) DEFAULT 0 COMMENT '基本工资',
  `overtime_pay` DECIMAL(12,2) DEFAULT 0 COMMENT '加班费',
  `bonus` DECIMAL(12,2) DEFAULT 0 COMMENT '奖金',
  `deduction` DECIMAL(12,2) DEFAULT 0 COMMENT '扣款',
  `total_salary` DECIMAL(12,2) DEFAULT 0 COMMENT '应发工资',
  `settle_date` DATE DEFAULT NULL COMMENT '结算日期',
  `status` VARCHAR(32) DEFAULT 'PENDING' COMMENT '状态',
  `remark` VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_period` (`user_id`, `period`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工资表';

-- ========================================================================
-- 成衣仓库与出库 (warehouse-service)
-- ========================================================================

DROP TABLE IF EXISTS `chengyicangku`;
CREATE TABLE `chengyicangku` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `garment_code` VARCHAR(64) NOT NULL COMMENT '成品编号',
  `garment_name` VARCHAR(200) DEFAULT NULL COMMENT '成品名称',
  `style_no` VARCHAR(64) DEFAULT NULL COMMENT '款号',
  `color` VARCHAR(32) DEFAULT NULL COMMENT '颜色',
  `size` VARCHAR(32) DEFAULT NULL COMMENT '尺码',
  `qualified` VARCHAR(16) DEFAULT NULL COMMENT '是否合格',
  `inspector` VARCHAR(64) DEFAULT NULL COMMENT '检验人',
  `inspect_time` DATETIME DEFAULT NULL COMMENT '检验时间',
  `quantity` INT DEFAULT 0 COMMENT '数量',
  `warehouse_loc` VARCHAR(128) DEFAULT NULL COMMENT '库位',
  `inbound_time` DATETIME DEFAULT NULL COMMENT '入库时间',
  `remark` VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_garment_code` (`garment_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成衣仓库表';

DROP TABLE IF EXISTS `chengyichuku`;
CREATE TABLE `chengyichuku` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `out_no` VARCHAR(64) NOT NULL COMMENT '出库单号',
  `order_id` BIGINT DEFAULT NULL COMMENT '关联订单ID',
  `garment_code` VARCHAR(64) DEFAULT NULL COMMENT '成品编号',
  `garment_name` VARCHAR(200) DEFAULT NULL COMMENT '成品名称',
  `quantity` INT DEFAULT 0 COMMENT '出库数量',
  `out_time` DATETIME DEFAULT NULL COMMENT '出库时间',
  `operator` VARCHAR(64) DEFAULT NULL COMMENT '操作人',
  `destination` VARCHAR(256) DEFAULT NULL COMMENT '出库去向',
  `remark` VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_out_no` (`out_no`),
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成衣出库表';

-- ========================================================================
-- 成品检验 (inspection-service)
-- ========================================================================

DROP TABLE IF EXISTS `chengpinjianyan`;
CREATE TABLE `chengpinjianyan` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `inspection_no` VARCHAR(64) NOT NULL COMMENT '检验单号',
  `order_id` BIGINT DEFAULT NULL COMMENT '关联订单ID',
  `garment_code` VARCHAR(64) DEFAULT NULL COMMENT '成品编号',
  `garment_name` VARCHAR(200) DEFAULT NULL COMMENT '成品名称',
  `style_ok` VARCHAR(16) DEFAULT NULL COMMENT '款式是否符合样衣',
  `size_ok` VARCHAR(16) DEFAULT NULL COMMENT '尺寸规格符合要求',
  `seam_ok` VARCHAR(16) DEFAULT NULL COMMENT '缝合是否规整平服',
  `fabric_ok` VARCHAR(16) DEFAULT NULL COMMENT '面料是否有坏',
  `thread_ok` VARCHAR(16) DEFAULT NULL COMMENT '线头是否修净',
  `result` VARCHAR(16) DEFAULT NULL COMMENT '是否合格',
  `inspect_time` DATETIME DEFAULT NULL COMMENT '检验时间',
  `inspector` VARCHAR(64) DEFAULT NULL COMMENT '检验人',
  `sample_count` INT DEFAULT 0 COMMENT '抽样数量',
  `pass_count` INT DEFAULT 0 COMMENT '合格数量',
  `remark` VARCHAR(500) DEFAULT NULL,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_inspection_no` (`inspection_no`),
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成品检验表';

-- ========================================================================
-- 新闻公告 (notification-service)
-- ========================================================================

DROP TABLE IF EXISTS `news`;
CREATE TABLE `news` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `title` VARCHAR(200) NOT NULL COMMENT '标题',
  `introduction` TEXT COMMENT '简介',
  `picture` VARCHAR(512) DEFAULT NULL COMMENT '图片',
  `content` LONGTEXT NOT NULL COMMENT '内容',
  `author` VARCHAR(64) DEFAULT NULL COMMENT '作者',
  `category` VARCHAR(32) DEFAULT NULL COMMENT '分类',
  `views` INT DEFAULT 0 COMMENT '浏览量',
  `status` TINYINT DEFAULT 1 COMMENT '状态',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `deleted` TINYINT DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='新闻公告表';

-- ========================================================================
-- 系统配置 (ops-service)
-- ========================================================================

DROP TABLE IF EXISTS `config`;
CREATE TABLE `config` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` VARCHAR(100) NOT NULL COMMENT '配置名称',
  `value` VARCHAR(1024) DEFAULT NULL COMMENT '配置值',
  `description` VARCHAR(500) DEFAULT NULL COMMENT '描述',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统配置表';

-- ========================================================================
-- 初始化数据
-- ========================================================================

INSERT INTO `user` (`username`, `password`, `real_name`, `role`, `status`) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '系统管理员', 'ADMIN', 1);

INSERT INTO `config` (`name`, `value`, `description`) VALUES
('picture1', '', '首页图片1'),
('picture2', '', '首页图片2'),
('picture3', '', '首页图片3'),
('homepage', '', '首页配置');
