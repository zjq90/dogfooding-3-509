-- H2 Database Schema for MyShop

SET REFERENTIAL_INTEGRITY FALSE;

-- Table structure for zk_admin
DROP TABLE IF EXISTS zk_admin;
CREATE TABLE zk_admin (
  aid INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(255),
  password VARCHAR(255)
);

-- Records of zk_admin
INSERT INTO zk_admin VALUES (1, 'admin', 'admin');

-- Table structure for zk_user
DROP TABLE IF EXISTS zk_user;
CREATE TABLE zk_user (
  uid INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(255),
  password VARCHAR(255),
  realname VARCHAR(255),
  email VARCHAR(255),
  phone VARCHAR(255),
  addr VARCHAR(255)
);

-- Records of zk_user
INSERT INTO zk_user VALUES (1, 'user', 'user', NULL, NULL, NULL, NULL);
INSERT INTO zk_user VALUES (4, 's', 's', 'sdsf', 'sdfsd@sdf.com', '', '');

-- Table structure for zk_product
DROP TABLE IF EXISTS zk_product;
CREATE TABLE zk_product (
  pid INT AUTO_INCREMENT PRIMARY KEY,
  pname VARCHAR(255),
  sprice DECIMAL(10, 0),
  cprice DECIMAL(10, 0),
  pic VARCHAR(255),
  pdesc VARCHAR(255),
  is_hot TINYINT,
  pdate TIMESTAMP,
  number INT
);

-- Records of zk_product
INSERT INTO zk_product VALUES (20, '1', 1000, 1, '20161022162609359.png', '1', 1, NULL, 100);
INSERT INTO zk_product VALUES (21, '2', 2, 2, '20161022162622619.png', '2', 1, NULL, 100);

-- Table structure for zk_forder
DROP TABLE IF EXISTS zk_forder;
CREATE TABLE zk_forder (
  fid INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(20),
  phone VARCHAR(20),
  remark VARCHAR(20),
  date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  total DECIMAL(8, 2),
  post VARCHAR(20),
  address VARCHAR(20),
  status INT DEFAULT 0,
  uid INT
);

-- Records of zk_forder
INSERT INTO zk_forder VALUES (201407013, 'bb', '123', '备注', '2016-10-23 15:12:24', 200.30, '1000', '广州天河区', 0, 1);

-- Table structure for zk_sorder
DROP TABLE IF EXISTS zk_sorder;
CREATE TABLE zk_sorder (
  sid INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(20),
  price DECIMAL(10, 2),
  number INT,
  fid INT,
  pid INT
);

-- Records of zk_sorder
INSERT INTO zk_sorder VALUES (1, '空调', 200.00, 1, 201407013, 15);
INSERT INTO zk_sorder VALUES (2, '电视', 0.30, 1, 201407013, 16);

SET REFERENTIAL_INTEGRITY TRUE;
