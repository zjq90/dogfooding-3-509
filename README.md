# 商城系统 - 前后端分离版本

## 项目结构

```
glm/
├── shop-backend/          # SpringBoot后端项目
│   ├── src/main/java/com/shop/
│   │   ├── ShopApplication.java    # 启动类
│   │   ├── config/                 # 配置类
│   │   ├── controller/             # 控制器层
│   │   ├── service/                # 服务层
│   │   ├── mapper/                 # Mapper层
│   │   ├── entity/                 # 实体类
│   │   ├── dto/                    # 数据传输对象
│   │   ├── common/                 # 通用类
│   │   ├── exception/              # 异常处理
│   │   └── util/                   # 工具类
│   └── src/main/resources/
│       ├── mapper/                 # MyBatis XML文件
│       ├── application.yml         # 配置文件
│       └── db/init.sql             # 数据库初始化脚本
│
└── shop-frontend/         # Vue前端项目
    ├── src/
    │   ├── api/           # API接口
    │   ├── stores/        # Pinia状态管理
    │   ├── router/        # 路由配置
    │   ├── layouts/       # 布局组件
    │   ├── views/         # 页面组件
    │   │   ├── front/     # 前台页面
    │   │   └── admin/     # 后台管理页面
    │   └── styles/        # 样式文件
    └── vite.config.js     # Vite配置
```

## 技术栈

### 后端
- Spring Boot 2.7.18
- MyBatis Plus 3.5.3
- MySQL 8.0
- Druid 连接池

### 前端
- Vue 3
- Vue Router 4
- Pinia
- Element Plus
- Vite

## 快速开始

### 1. 数据库配置

```sql
-- 创建数据库
CREATE DATABASE myshop DEFAULT CHARACTER SET utf8mb4;

-- 执行初始化脚本
USE myshop;
SOURCE shop-backend/src/main/resources/db/init.sql;
```

### 2. 启动后端

```bash
cd shop-backend
mvn spring-boot:run
```

后端服务将运行在 http://localhost:8080

### 3. 启动前端

```bash
cd shop-frontend
npm install
npm run dev
```

前端服务将运行在 http://localhost:3000

## 功能说明

### 前台功能
- 用户注册/登录
- 商品浏览（热门商品、最新商品、分页列表）
- 商品搜索
- 商品详情
- 购物车管理
- 订单提交

### 后台功能
- 管理员登录
- 控制台数据统计
- 商品管理（增删改查）
- 订单管理（查看、发货、删除）

## 默认账号

- 管理员：admin / admin
- 用户：自行注册

## API接口

### 用户接口
- POST /api/user/login - 用户登录
- POST /api/user/register - 用户注册
- GET /api/user/logout - 用户退出
- GET /api/user/info - 获取用户信息

### 商品接口
- GET /api/product/list - 获取商品列表
- GET /api/product/page - 分页获取商品
- GET /api/product/{id} - 获取商品详情
- GET /api/product/search - 搜索商品
- GET /api/product/new - 获取最新商品
- GET /api/product/hot - 获取热门商品

### 订单接口
- GET /api/order/list - 获取订单列表
- POST /api/order/create - 创建订单
- PUT /api/order/status/{id} - 更新订单状态

### 管理员接口
- POST /api/admin/login - 管理员登录
- GET /api/admin/logout - 管理员退出
