-- 创建用户表
CREATE TABLE `user` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    `username` VARCHAR(255) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码',
    `email` VARCHAR(255) COMMENT '邮箱'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 创建文件表
CREATE TABLE `file` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '文件ID',
    `file_name` VARCHAR(255) NOT NULL COMMENT '文件名',
    `file_size` BIGINT COMMENT '文件大小（字节）',
    `directory` VARCHAR(255) COMMENT '所在目录',
    `location` VARCHAR(255) COMMENT '存储位置',
    `is_dir` INT DEFAULT 0 COMMENT '是否为目录（0-否，1-是）',
    `owner_id` INT COMMENT '所有者ID，关联用户表',
    FOREIGN KEY (`owner_id`) REFERENCES `user`(`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文件表';
