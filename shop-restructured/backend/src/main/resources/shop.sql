-- 商城数据库初始化脚本

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 管理员表
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
  `admin_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
  `username` varchar(255) DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) DEFAULT NULL COMMENT '密码',
  PRIMARY KEY (`admin_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

INSERT INTO `admin` VALUES (1, 'admin', 'admin');

-- ----------------------------
-- 用户表
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `user_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(255) DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) DEFAULT NULL COMMENT '密码',
  `real_name` varchar(255) DEFAULT NULL COMMENT '真实姓名',
  `email` varchar(255) DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(255) DEFAULT NULL COMMENT '电话',
  `address` varchar(255) DEFAULT NULL COMMENT '地址',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `idx_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

INSERT INTO `user` VALUES (1, 'user', 'user', '张三', 'user@example.com', '13800138000', '北京市朝阳区');

-- ----------------------------
-- 商品表
-- ----------------------------
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product` (
  `product_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `product_name` varchar(255) DEFAULT NULL COMMENT '商品名称',
  `sale_price` decimal(10,2) DEFAULT NULL COMMENT '售价',
  `cost_price` decimal(10,2) DEFAULT NULL COMMENT '成本价',
  `picture` varchar(255) DEFAULT NULL COMMENT '图片',
  `description` varchar(255) DEFAULT NULL COMMENT '描述',
  `is_hot` tinyint(1) DEFAULT 0 COMMENT '是否热门',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `stock_quantity` int(11) DEFAULT 0 COMMENT '库存数量',
  PRIMARY KEY (`product_id`),
  KEY `idx_hot` (`is_hot`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

INSERT INTO `product` VALUES 
(1, 'iPhone 15 Pro', 8999.00, 7999.00, 'iphone15.jpg', '苹果最新旗舰手机', 1, NOW(), 100),
(2, 'MacBook Pro', 14999.00, 12999.00, 'macbook.jpg', '专业级笔记本电脑', 1, NOW(), 50),
(3, 'AirPods Pro', 1999.00, 1499.00, 'airpods.jpg', '主动降噪耳机', 1, NOW(), 200),
(4, 'iPad Air', 4799.00, 3999.00, 'ipad.jpg', '轻薄平板电脑', 0, NOW(), 80),
(5, 'Apple Watch', 2999.00, 2499.00, 'watch.jpg', '智能手表', 1, NOW(), 150),
(6, '小米14', 3999.00, 3299.00, 'mi14.jpg', '小米旗舰手机', 1, NOW(), 120),
(7, '华为Mate60', 5999.00, 4999.00, 'mate60.jpg', '华为旗舰手机', 1, NOW(), 80),
(8, '索尼WH-1000XM5', 2499.00, 1999.00, 'sony.jpg', '高端降噪耳机', 0, NOW(), 60),
(9, '戴森吹风机', 2999.00, 2499.00, 'dyson.jpg', '高端吹风机', 1, NOW(), 40),
(10, 'Switch游戏机', 2099.00, 1799.00, 'switch.jpg', '任天堂游戏机', 1, NOW(), 90);

-- ----------------------------
-- 订单表
-- ----------------------------
DROP TABLE IF EXISTS `order`;
CREATE TABLE `order` (
  `order_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `receiver_name` varchar(20) DEFAULT NULL COMMENT '收货人姓名',
  `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `remark` varchar(20) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `total_amount` decimal(10,2) DEFAULT NULL COMMENT '订单总金额',
  `postal_code` varchar(20) DEFAULT NULL COMMENT '邮编',
  `address` varchar(20) DEFAULT NULL COMMENT '收货地址',
  `status` int(11) DEFAULT 0 COMMENT '订单状态：0-待处理 1-已处理 2-已发货 3-已完成',
  `user_id` int(11) DEFAULT NULL COMMENT '用户ID',
  PRIMARY KEY (`order_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ----------------------------
-- 订单明细表
-- ----------------------------
DROP TABLE IF EXISTS `order_item`;
CREATE TABLE `order_item` (
  `item_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `product_name` varchar(20) DEFAULT NULL COMMENT '商品名称',
  `price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `quantity` int(11) DEFAULT NULL COMMENT '数量',
  `order_id` int(11) DEFAULT NULL COMMENT '订单ID',
  `product_id` int(11) DEFAULT NULL COMMENT '商品ID',
  PRIMARY KEY (`item_id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

SET FOREIGN_KEY_CHECKS = 1;
