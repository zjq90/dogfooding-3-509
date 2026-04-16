CREATE DATABASE IF NOT EXISTS shop DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE shop;

SET FOREIGN_KEY_CHECKS=0;

DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
  `aid` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`aid`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4;

INSERT INTO `admin` VALUES ('1', 'admin', 'admin');

DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `uid` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `realname` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `addr` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`uid`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4;

INSERT INTO `user` VALUES ('1', 'user', 'user', '测试用户', 'user@shop.com', '13800138000', '北京市朝阳区');

DROP TABLE IF EXISTS `product`;
CREATE TABLE `product` (
  `pid` int(11) NOT NULL AUTO_INCREMENT,
  `pname` varchar(255) DEFAULT NULL,
  `sprice` double(10,2) DEFAULT NULL,
  `cprice` double(10,2) DEFAULT NULL,
  `pic` varchar(255) DEFAULT NULL,
  `pdesc` varchar(500) DEFAULT NULL,
  `is_hot` tinyint(1) DEFAULT 0,
  `pdate` datetime DEFAULT NULL,
  `number` int(11) DEFAULT 0,
  PRIMARY KEY (`pid`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4;

INSERT INTO `product` VALUES 
(1, 'Apple iPhone 15 Pro Max', 9999.00, 8999.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=Apple%20iPhone%2015%20Pro%20Max%20smartphone%20product%20photo%20professional%20studio%20lighting&image_size=square_hd', '新款A17 Pro芯片，钛金属设计，4800万像素主摄', 1, NOW(), 100),
(2, 'MacBook Pro 16英寸', 19999.00, 18999.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=MacBook%20Pro%2016%20inch%20laptop%20product%20photo%20professional%20studio&image_size=square_hd', 'M3 Max芯片，36GB内存，1TB固态硬盘', 1, NOW(), 50),
(3, 'Sony WH-1000XM5 降噪耳机', 2999.00, 2599.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=Sony%20WH-1000XM5%20noise%20cancelling%20headphones%20product%20photo&image_size=square_hd', '业界顶级降噪，30小时续航，舒适佩戴', 1, NOW(), 200),
(4, 'iPad Pro 12.9英寸', 8999.00, 8499.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=iPad%20Pro%2012.9%20inch%20tablet%20product%20photo%20professional&image_size=square_hd', 'M2芯片，Liquid Retina XDR显示屏，支持Apple Pencil', 1, NOW(), 80),
(5, '戴森V15 Detect吸尘器', 4990.00, 4490.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=Dyson%20V15%20Detect%20vacuum%20cleaner%20product%20photo&image_size=square_hd', '激光探测灰尘，智能感应吸力，60分钟续航', 0, NOW(), 60),
(6, 'Nintendo Switch OLED', 2599.00, 2299.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=Nintendo%20Switch%20OLED%20gaming%20console%20product%20photo&image_size=square_hd', '7英寸OLED屏幕，随时随地畅玩游戏', 1, NOW(), 150),
(7, '索尼A7M4全画幅相机', 16999.00, 15999.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=Sony%20A7M4%20full%20frame%20camera%20product%20photo%20professional&image_size=square_hd', '3300万像素，4K视频录制，5轴防抖', 0, NOW(), 30),
(8, '小米扫地机器人2 Pro', 2999.00, 2499.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=Xiaomi%20robot%20vacuum%20cleaner%20product%20photo%20white%20background&image_size=square_hd', '智能规划路线，自动集尘，拖地功能', 0, NOW(), 120),
(9, 'AirPods Pro 2', 1899.00, 1699.00, 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=Apple%20AirPods%20Pro%202%20wireless%20earbuds%20product%20photo&image_size=square_hd', '主动降噪，空间音频，MagSafe充电', 1, NOW(), 300);

DROP TABLE IF EXISTS `forder`;
CREATE TABLE `forder` (
  `fid` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `remark` varchar(200) DEFAULT NULL,
  `date` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `total` double(10,2) DEFAULT NULL,
  `post` varchar(50) DEFAULT NULL,
  `address` varchar(200) DEFAULT NULL,
  `status` int(11) DEFAULT '0',
  `uid` int(11) DEFAULT NULL,
  PRIMARY KEY (`fid`)
) ENGINE=InnoDB AUTO_INCREMENT=1001 DEFAULT CHARSET=utf8mb4;

INSERT INTO `forder` VALUES 
(1001, '张三', '13800138001', '请尽快发货', NOW(), 12998.00, '顺丰快递', '北京市海淀区中关村大街1号', 1, 1);

DROP TABLE IF EXISTS `sorder`;
CREATE TABLE `sorder` (
  `sid` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL,
  `price` double(10,2) DEFAULT NULL,
  `number` int(11) DEFAULT NULL,
  `fid` int(11) DEFAULT NULL,
  `pid` int(11) DEFAULT NULL,
  PRIMARY KEY (`sid`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4;

INSERT INTO `sorder` VALUES 
(1, 'Apple iPhone 15 Pro Max', 9999.00, 1, 1001, 1),
(2, 'AirPods Pro 2', 1899.00, 1, 1001, 9);

SET FOREIGN_KEY_CHECKS=1;
