# 商城系统 - 前后端分离重构版

## 项目概述

本项目是对原有Spring MVC商城系统的重构，采用前后端分离架构：
- **后端**: Spring Boot 2.7 + MyBatis + MySQL
- **前端**: Vue 3 + Element Plus + Vuex + Vue Router

## 项目结构

```
shop-restructured/
├── backend/          # Spring Boot后端
│   ├── src/main/java/com/shop/
│   │   ├── controller/    # REST API控制器
│   │   ├── service/       # 业务逻辑层
│   │   ├── mapper/        # MyBatis数据访问层
│   │   ├── entity/        # 实体类
│   │   ├── config/        # 配置类
│   │   └── utils/         # 工具类
│   └── src/main/resources/
│       ├── mapper/        # MyBatis XML映射文件
│       └── shop.sql       # 数据库初始化脚本
│
└── frontend/         # Vue前端
    ├── src/
    │   ├── views/         # 页面组件
    │   ├── router/        # 路由配置
    │   ├── store/         # Vuex状态管理
    │   └── utils/         # 工具函数
    └── package.json
```

## 功能特性

### 用户端
- 用户注册/登录
- 商品浏览（首页、分类、搜索）
- 购物车管理
- 订单提交与查看
- 个人中心

### 管理端
- 管理员登录
- 商品管理（增删改查）
- 订单管理（处理、发货）
- 数据统计看板

## 数据库设计优化

### 表结构规范
- 使用下划线命名法（snake_case）
- 添加表注释和字段注释
- 合理使用索引优化查询

### 主要表
1. **product** - 商品表（原zk_product）
2. **user** - 用户表（原zk_user）
3. **admin** - 管理员表（原zk_admin）
4. **order** - 订单表（原zk_forder）
5. **order_item** - 订单明细表（原zk_sorder）

## API设计

### 商品接口
- `GET /api/product/list` - 获取所有商品
- `GET /api/product/page` - 分页获取商品
- `GET /api/product/{id}` - 获取商品详情
- `POST /api/product` - 添加商品
- `PUT /api/product/{id}` - 更新商品
- `DELETE /api/product/{id}` - 删除商品
- `GET /api/product/search` - 搜索商品
- `GET /api/product/hot` - 获取热门商品
- `GET /api/product/new` - 获取新品

### 用户接口
- `POST /api/user/login` - 用户登录
- `POST /api/user/logout` - 用户退出
- `POST /api/user/register` - 用户注册

### 购物车接口
- `GET /api/cart` - 获取购物车
- `POST /api/cart/add` - 添加商品到购物车
- `POST /api/cart/remove` - 从购物车移除
- `POST /api/cart/update` - 更新数量
- `POST /api/cart/clear` - 清空购物车

### 订单接口
- `POST /api/order` - 创建订单
- `GET /api/order/my` - 获取我的订单
- `GET /api/order/page` - 分页获取订单（管理员）
- `PUT /api/order/{id}/status` - 更新订单状态

### 管理员接口
- `POST /api/admin/login` - 管理员登录
- `POST /api/admin/logout` - 管理员退出

## 运行项目

### 1. 数据库准备
```sql
-- 创建数据库
CREATE DATABASE shop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 执行初始化脚本
source backend/src/main/resources/shop.sql
```

### 2. 启动后端
```bash
cd backend
# 使用Maven
mvn spring-boot:run

# 或者打包后运行
mvn clean package
java -jar target/shop-backend-1.0.0.jar
```

后端服务将在 http://localhost:8080 启动

### 3. 启动前端
```bash
cd frontend
npm install
npm run serve
```

前端服务将在 http://localhost:3000 启动

## 默认账号

### 管理员
- 用户名: admin
- 密码: admin

### 用户
- 用户名: user
- 密码: user

## 技术改进点

### 后端优化
1. **架构升级**: Spring MVC → Spring Boot
2. **配置简化**: 使用application.yml替代XML配置
3. **数据库连接池**: C3P0 → Druid
4. **SQL优化**: 添加索引、优化查询语句
5. **代码规范**: 使用Lombok简化实体类，统一命名规范
6. **异常处理**: 全局异常处理器
7. **数据校验**: 使用Validation注解

### 前端优化
1. **框架升级**: 传统JSP → Vue 3
2. **UI组件**: Element Plus美观组件
3. **响应式设计**: 适配不同屏幕尺寸
4. **状态管理**: Vuex统一管理状态
5. **路由管理**: Vue Router实现SPA

## 浏览器访问

- 用户端: http://localhost:3000
- 管理端: http://localhost:3000/admin/login
- 后端API: http://localhost:8080/api
