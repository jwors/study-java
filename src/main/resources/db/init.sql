-- ========================================
-- 数据库初始化脚本详解
-- ========================================
--
-- 【这是什么？】
-- SQL脚本文件，用于创建数据库和表
--
-- 【运行方式】
-- 方式1：MySQL命令行
--   mysql -u root -p < init.sql
--
-- 方式2：MySQL客户端工具
--   打开init.sql，点击执行
--
-- 方式3：IDEA数据库工具
--   右键 init.sql → Run SQL Script
--
-- ========================================

-- ----------------------------------------
-- 创建数据库
-- ----------------------------------------

-- CREATE DATABASE: 创建数据库语句
-- IF NOT EXISTS: 如果不存在才创建（避免重复创建报错）
-- admin_db: 数据库名称
-- DEFAULT CHARACTER SET utf8mb4: 默认字符集UTF-8（支持中文和emoji）
-- COLLATE utf8mb4_general_ci: 排序规则（ci=大小写不敏感）
--
-- 【运行逻辑】
-- 1. 检查admin_db是否存在
-- 2. 不存在则创建
-- 3. 设置字符集和排序规则
CREATE DATABASE IF NOT EXISTS admin_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- USE: 切换到指定数据库
-- 后续SQL语句都在这个数据库中执行
USE admin_db;

-- ----------------------------------------
-- 创建用户表
-- ----------------------------------------

-- CREATE TABLE: 创建表语句
-- IF NOT EXISTS: 如果不存在才创建
-- sys_user: 表名（sys前缀表示系统表）
CREATE TABLE IF NOT EXISTS sys_user (

    -- ----------------------------------------
    -- 字段定义
    -- ----------------------------------------

    -- id: 主键字段
    -- BIGINT: 大整数类型（8字节，范围很大）
    -- PRIMARY KEY: 主键约束（唯一标识每条记录）
    -- AUTO_INCREMENT: 自增（插入新记录时自动生成ID）
    -- COMMENT 'xxx': 字段注释（说明字段含义）
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',

    -- username: 用户名字段
    -- VARCHAR(50): 可变长度字符串，最多50字符
    -- NOT NULL: 不能为空（必须有值）
    -- UNIQUE: 唯一约束（不能重复，每个用户名只能有一个）
    -- COMMENT: 注释
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',

    -- password: 密码字段
    -- VARCHAR(100): 最多100字符（加密后密码较长）
    -- NOT NULL: 不能为空
    password VARCHAR(100) NOT NULL COMMENT '密码',

    -- nickname: 昵称字段
    -- VARCHAR(50): 最多50字符
    -- 无NOT NULL，可以为空（用户可选填写）
    nickname VARCHAR(50) COMMENT '昵称',

    -- email: 邮箱字段
    email VARCHAR(100) COMMENT '邮箱',

    -- phone: 手机号字段
    phone VARCHAR(20) COMMENT '手机号',

    -- status: 状态字段
    -- INT: 整数类型（4字节）
    -- DEFAULT 1: 默认值为1（插入时不指定则自动填1）
    -- 业务含义：0=禁用，1=正常
    status INT DEFAULT 1 COMMENT '状态: 0-禁用, 1-正常',

    -- create_time: 创建时间字段
    -- DATETIME: 日期时间类型
    -- DEFAULT CURRENT_TIMESTAMP: 默认值为当前时间
    -- 插入记录时，如果不指定，自动填当前时间
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

    -- update_time: 更新时间字段
    -- ON UPDATE CURRENT_TIMESTAMP: 更新记录时自动更新为当前时间
    -- 每次修改记录，这个字段自动变成当前时间
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
-- ENGINE=InnoDB: 存储引擎（支持事务、外键）
-- DEFAULT CHARSET=utf8mb4: 默认字符集
-- COMMENT='用户表': 表注释

-- ----------------------------------------
-- 插入测试数据
-- ----------------------------------------

-- INSERT INTO: 插入数据语句
-- 表名(字段列表) VALUES(值列表)
-- 插入两条测试用户数据
INSERT INTO sys_user (username, password, nickname, email, phone, status) VALUES
('admin', '123456', '管理员', 'admin@example.com', '13800000000', 1),
('test', '123456', '测试用户', 'test@example.com', '13800000001', 1);

-- 注意：id字段没写，因为它是AUTO_INCREMENT自增
-- 插入后，第一条记录id=1，第二条id=2

-- ----------------------------------------
-- 创建角色表（后续扩展）
-- ----------------------------------------

-- RBAC模型：Role-Based Access Control（基于角色的权限控制）
-- 用户 → 角色 → 权限
-- 用户可以有多个角色，角色可以有多个权限

CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称',
    role_code VARCHAR(50) NOT NULL COMMENT '角色编码',
    description VARCHAR(200) COMMENT '描述',
    status INT DEFAULT 1 COMMENT '状态: 0-禁用, 1-正常',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- ----------------------------------------
-- 创建用户角色关联表
-- ----------------------------------------

-- 多对多关系：一个用户可以有多个角色，一个角色可以有多个用户
-- 用中间表（关联表）存储这种关系

CREATE TABLE IF NOT EXISTS sys_user_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',  -- 关联sys_user表的id
    role_id BIGINT NOT NULL COMMENT '角色ID',  -- 关联sys_role表的id
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- ----------------------------------------
-- 插入角色数据
-- ----------------------------------------

INSERT INTO sys_role (role_name, role_code, description) VALUES
('管理员', 'admin', '系统管理员，拥有所有权限'),
('普通用户', 'user', '普通用户，拥有基础权限');

-- ----------------------------------------
-- 关联用户和角色
-- ----------------------------------------

-- admin用户(id=1) 关联 管理员角色(id=1)
-- test用户(id=2) 关联 普通用户角色(id=2)
INSERT INTO sys_user_role (user_id, role_id) VALUES (1, 1), (2, 2);

-- ========================================
-- 脚本结束
-- ========================================