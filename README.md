# MyBatis 京东商城项目

> **[English Version](README_EN.md)**

基于 MyBatis 框架开发的京东商城 Web 应用程序，采用三层架构设计，实现了商品管理和购物车功能。

## 项目概述

这是一个使用 MyBatis 持久层框架开发的 Java Web 应用，模拟京东商城的购物流程。项目采用标准的三层架构（Servlet-Service-DAO），前端使用 Vue 2 + Element UI 实现现代化的用户界面，后端通过 Servlet 提供 RESTful API 接口。项目已部署为 WAR 包形式运行在 Tomcat 服务器上。

## 技术栈

### 后端
- **Java**: JDK 17
- **Web容器**: Apache Tomcat 9.0.118
- **Servlet API**: 4.0.1
- **持久层框架**: MyBatis 3.5.2
- **数据库**: MySQL 8.0
- **数据库驱动**: MySQL Connector/J 8.0.33
- **连接池**: HikariCP 4.0.3
- **JSON处理**: Jackson 2.15.2
- **日志**: Log4j 1.2.17, SLF4J 2.0.0-alpha1
- **其他**: Lombok 1.18.20, PageHelper 5.2.0, JUnit 4.12

### 前端
- **Vue.js**: 2.7.16 (CDN引入)
- **Element UI**: 组件库 (CDN引入)
- **Fetch API**: AJAX请求

## 项目结构

```
day01/
├── src/
│   ├── main/
│   │   ├── java/com/demo/
│   │   │   ├── servlet/             # Web层（Servlet控制器）
│   │   │   │   ├── ProductServlet.java      # 商品API接口
│   │   │   │   └── CartServlet.java         # 购物车API接口
│   │   │   ├── controller/          # 原控制台控制器（保留）
│   │   │   │   ├── ProductController.java
│   │   │   │   └── CartController.java
│   │   │   ├── service/             # 业务逻辑层（Service层）
│   │   │   │   ├── ProductService.java       # 商品服务接口
│   │   │   │   ├── CartService.java          # 购物车服务接口
│   │   │   │   └── impl/
│   │   │   │       ├── ProductServiceImpl.java
│   │   │   │       └── CartServiceImpl.java
│   │   │   ├── dao/                 # 数据访问层（DAO层）
│   │   │   │   ├── ProductDao.java
│   │   │   │   ├── CartItemDao.java
│   │   │   │   └── impl/
│   │   │   │       ├── ProductDaoImpl.java
│   │   │   │       └── CartItemDaoImpl.java
│   │   │   ├── domain/              # 实体类
│   │   │   │   ├── Product.java
│   │   │   │   └── Cart_item.java
│   │   │   ├── mapper/              # MyBatis映射接口
│   │   │   │   ├── ProductMapper.java
│   │   │   │   └── Cart_itemMapper.java
│   │   │   └── utils/
│   │   │       └── SqlSessionUtil.java
│   │   ├── resources/
│   │   │   ├── mapper/
│   │   │   │   ├── ProductMapper.xml
│   │   │   │   └── Cart_itemMapper.xml
│   │   │   ├── mybatis.xml
│   │   │   ├── db.properties
│   │   │   └── log4j.properties
│   │   └── webapp/                  # Web资源目录
│   │       ├── index.html           # 首页（Vue + Element UI）
│   │       ├── product/             # 商品页面
│   │       │   ├── list.html        # 商品列表页
│   │       │   ├── detail.html      # 商品详情页
│   │       │   └── add.html         # 添加商品页
│   │       ├── cart/                # 购物车页面
│   │       │   └── list.html        # 购物车列表页
│   │       └── WEB-INF/
│   │           └── web.xml          # Web配置文件
│   └── test/
├── pom.xml
└── README.md
```

## 功能特性

### 1. 商品管理
- **商品列表**: 分页显示所有商品
- **商品详情**: 查看商品详细信息
- **添加商品**: 通过表单添加新商品
- **加入购物车**: 选择数量添加到购物车

### 2. 购物车管理
- **查看购物车**: 显示购物车中所有商品
- **自动计算**: 自动计算小计和总计
- **智能合并**: 相同商品自动合并数量

### 3. API接口

| 方法 | URL | 功能 |
|------|-----|------|
| GET | `/api/product/list` | 获取商品列表 |
| GET | `/api/product/detail?id={id}` | 获取商品详情 |
| POST | `/api/product/add` | 添加商品 |
| GET | `/api/cart/list` | 获取购物车列表 |
| POST | `/api/cart/add` | 添加到购物车 |

## 数据库设计

### product 表（商品表）
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | INT | 主键，自增 |
| name | VARCHAR | 商品名称 |
| price | DECIMAL | 商品价格 |
| color | VARCHAR | 商品颜色 |
| size | VARCHAR | 商品尺码 |
| stock | INT | 库存数量 |

### cart_item 表（购物车商品表）
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | INT | 主键（商品ID） |
| name | VARCHAR | 商品名称 |
| price | DECIMAL | 商品单价 |
| amount | INT | 购买数量 |
| subtotal | DECIMAL | 小计金额 |

## 运行环境要求

- JDK 17.0.12 或更高版本
- MySQL 8.0 数据库
- Apache Tomcat 9.0.118 或更高版本
- Maven 3.6 或更高版本
- IntelliJ IDEA（推荐）

## 安装和运行

### 1. 数据库准备

创建数据库和表：

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE test;

-- 创建商品表
CREATE TABLE product (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    color VARCHAR(50),
    size VARCHAR(20),
    stock INT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 创建购物车商品表
CREATE TABLE cart_item (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount INT NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id) REFERENCES product(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### 2. 修改数据库配置

编辑 `src/main/resources/db.properties` 文件，修改数据库连接信息：

```properties
jdbc.driver=com.mysql.cj.jdbc.Driver
jdbc.url=jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8&useSSL=false
jdbc.username=your_username
jdbc.password=your_password
```

### 3. 配置 Tomcat

在 IntelliJ IDEA 中：
1. Run → Edit Configurations
2. 点击 + 号 → Tomcat Server → Local
3. 配置 Tomcat 安装目录（推荐 9.0.118）
4. 在 Deployment 选项卡添加 `day01:war exploded`
5. 设置 Application context 为 `/day01`
6. 设置 HTTP 端口为 8080

### 4. 编译并运行

**方式一：IDEA 运行**
- 点击运行按钮启动 Tomcat
- 浏览器自动打开 `http://localhost:8080/day01/`

**方式二：Maven 命令行**
```bash
# 编译打包
mvn clean package

# 将 target/day01.war 部署到 Tomcat 的 webapps 目录
# 或使用 Maven 插件运行
mvn tomcat7:run
```

## 使用说明

启动 Tomcat 后，访问以下地址：

### 访问地址

| 页面 | URL | 说明 |
|------|-----|------|
| 首页 | `http://localhost:8080/day01/` | 导航入口页面 |
| 商品列表 | `http://localhost:8080/day01/product/list.html` | 查看所有商品 |
| 商品详情 | `http://localhost:8080/day01/product/detail.html?id=1` | 查看商品详情 |
| 添加商品 | `http://localhost:8080/day01/product/add.html` | 添加新商品表单 |
| 购物车 | `http://localhost:8080/day01/cart/list.html` | 查看购物车 |

### 操作流程

1. 访问首页，点击「商品管理」或「购物车」
2. 在商品列表页面浏览商品，可点击「详情」查看详情
3. 选择数量后点击「加入购物车」
4. 点击「查看购物车」查看已添加的商品

## 三层架构说明

### Servlet层（Web层）
- 接收HTTP请求
- 调用Service层处理业务逻辑
- 返回JSON格式响应

### Service层（业务逻辑层）
- 实现核心业务逻辑
- 数据验证和业务规则处理
- 调用DAO层进行数据操作

### DAO层（数据访问层）
- 封装数据库操作
- 使用MyBatis进行ORM映射
- 提供数据持久化服务
- SqlSession生命周期管理

## 开发规范

1. **命名规范**
   - 类名：大驼峰命名法（如：ProductController）
   - 方法名：小驼峰命名法（如：addProduct）
   - 常量：全大写下划线分隔（如：MAX_COUNT）

2. **注释规范**
   - 类和接口必须添加JavaDoc注释
   - 方法必须添加功能说明
   - 复杂业务逻辑添加实现说明

3. **代码分层**
   - 严格遵循三层架构
   - 避免跨层调用
   - 使用接口进行解耦

## 常见问题

### 1. 数据库连接失败
检查 `db.properties` 中的数据库配置是否正确，确保MySQL服务已启动。

### 2. 编译错误
确保JDK版本为17或更高，Maven依赖已正确下载。执行 `Reload Maven Project`。

### 3. 端口冲突
如果8080端口被占用，可在Tomcat配置中修改端口号。

### 4. JSON解析错误
检查Application context是否正确设置为 `/day01`。

### 5. 运行时异常
检查数据库表是否已创建，表结构是否与实体类匹配。

### 6. 前端页面空白
检查浏览器控制台是否有JavaScript错误，确认Vue和Element UI CDN资源加载正常。

### 7. 添加商品失败
确认所有必填字段（name, price）已填写，价格格式正确。

## 扩展功能

可以考虑添加以下功能：
- 商品分类管理
- 用户登录注册
- 订单管理
- 支付功能
- 商品搜索和筛选
- 分页显示（已集成PageHelper）
- 商品图片上传
- 购物车商品数量修改和删除

## 许可证

本项目仅供学习和参考使用。

## 联系方式

如有问题或建议，请通过以下方式联系：
- 提交Issue到项目仓库
- 发送邮件至项目维护者

---

**注意**: 这是一个学习项目，展示了MyBatis框架的基本使用和三层架构的设计思想。在实际生产环境中，还需要考虑安全性、性能优化、异常处理等方面。
