# MyBatis JD Mall Project

> **[中文版本](README.md)**

A JD Mall web application developed based on the MyBatis framework, using a three-layer architecture design, implementing product management and shopping cart functions.

## Project Overview

This is a Java Web application developed using the MyBatis persistence layer framework, simulating the shopping process of JD Mall. The project adopts a standard three-layer architecture (Controller-DAO-Mapper), with the front end using Vue 2 + Element UI to implement a modern user interface, and the back end providing RESTful API interfaces through Spring MVC. The project has been deployed as a WAR package running on the Tomcat server, and also supports console mode for learning purposes.

## Tech Stack

### Backend
- **Java**: JDK 17
- **Web Container**: Apache Tomcat 9.0.118
- **Spring Framework**: Spring 5.3.23 (Spring MVC, Spring JDBC, Spring AOP)
- **Persistence Framework**: MyBatis 3.5.13
- **Spring and MyBatis Integration**: mybatis-spring 2.0.4
- **Database**: MySQL 8.0
- **Database Driver**: MySQL Connector/J 8.0.33
- **Connection Pool**: HikariCP 4.0.3
- **JSON Processing**: Jackson 2.15.2
- **Logging**: Log4j 2.13.3, SLF4J 2.0.0-alpha1
- **Others**: Lombok 1.18.20, PageHelper 5.2.0, JUnit 4.12

### Frontend
- **Vue.js**: 2.7.16 (CDN)
- **Element UI**: Component Library (CDN)
- **Fetch API**: AJAX Requests

## Project Structure

```
day01/
├── src/
│   ├── main/
│   │   ├── java/com/demo/
│   │   │   ├── controller/          # Web Layer (Spring MVC Controllers)
│   │   │   │   ├── ProductController.java      # Product API Interface
│   │   │   │   └── CartController.java         # Cart API Interface
│   │   │   ├── dao/                 # Data Access Layer (DAO Layer)
│   │   │   │   ├── ProductDao.java
│   │   │   │   ├── CartItemDao.java
│   │   │   │   └── impl/
│   │   │   │       ├── ProductDaoImpl.java
│   │   │   │       └── CartItemDaoImpl.java
│   │   │   ├── domain/              # Entity Classes
│   │   │   │   ├── Product.java
│   │   │   │   └── Cart_item.java
│   │   │   ├── mapper/              # MyBatis Mapping Interfaces
│   │   │   │   ├── ProductMapper.java
│   │   │   │   └── Cart_itemMapper.java
│   │   │   └── main.java           # Console Main Program
│   │   ├── resources/
│   │   │   ├── mapper/
│   │   │   │   ├── ProductMapper.xml
│   │   │   │   └── Cart_itemMapper.xml
│   │   │   ├── spring.xml           # Spring Configuration File
│   │   │   ├── spring-mvc.xml       # Spring MVC Configuration File
│   │   │   └── db.properties        # Database Configuration File
│   │   └── webapp/                  # Web Resources Directory
│   │       ├── index.html           # Homepage (Vue + Element UI)
│   │       ├── product/             # Product Pages
│   │       │   ├── list.html        # Product List Page
│   │       │   ├── detail.html      # Product Detail Page
│   │       │   └── add.html         # Add Product Page
│   │       ├── cart/                # Cart Pages
│   │       │   └── list.html        # Cart List Page
│   │       └── WEB-INF/
│   │           └── web.xml          # Web Configuration File
│   └── test/
├── pom.xml
└── README.md
```

## Features

### 1. Homepage
- **Navigation Cards**: Display product management and shopping cart entries
- **Responsive Layout**: Adaptive to different screen sizes

### 2. Product Management
- **Product List**: Display all products in a table with stock status
- **Product Details**: View detailed product information
- **Add Product**: Add new products via form (name, price, color, size, stock)
- **Add to Cart**: Select quantity and add to shopping cart

### 3. Shopping Cart Management
- **View Cart**: Display all products in the shopping cart
- **Auto Calculate**: Automatically calculate subtotals and totals
- **Smart Merge**: Automatically merge quantities for the same product

### 4. API Interfaces

| Method | URL | Function |
|--------|-----|----------|
| GET | `/api/product/list` | Get product list |
| GET | `/api/product/detail?id={id}` | Get product details |
| POST | `/api/product/add` | Add product (params: name, price, color, size, stock) |
| GET | `/api/cart/list` | Get cart list |
| POST | `/api/cart/add` | Add to cart (params: productId, quantity) |

## Database Design

### product Table (Product Table)
| Field Name | Type | Description |
|------------|------|-------------|
| id | INT | Primary key, auto-increment |
| name | VARCHAR(100) | Product name, not null |
| price | DECIMAL(10,2) | Product price, not null |
| color | VARCHAR(50) | Product color |
| size | VARCHAR(20) | Product size |
| stock | INT | Stock quantity, default 0 |

### cart_item Table (Cart Item Table)
| Field Name | Type | Description |
|------------|------|-------------|
| id | INT | Primary key, references product ID |
| name | VARCHAR(100) | Product name, not null |
| price | DECIMAL(10,2) | Unit price, not null |
| amount | INT | Purchase quantity, not null |
| subtotal | DECIMAL(10,2) | Subtotal amount, not null |
| Foreign Key | FOREIGN KEY (id) | References product(id) |

## Environment Requirements

- JDK 17.0.12 or higher
- MySQL 8.0 database
- Apache Tomcat 9.0.118 or higher
- Maven 3.6 or higher
- IntelliJ IDEA (Recommended)

## Installation and Running

### 1. Database Preparation

Create database and tables:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE test;

-- Create product table
CREATE TABLE product (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    color VARCHAR(50),
    size VARCHAR(20),
    stock INT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create cart item table
CREATE TABLE cart_item (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount INT NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id) REFERENCES product(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### 2. Modify Database Configuration

Edit the `src/main/resources/db.properties` file to modify database connection information:

```properties
jdbc.driver=com.mysql.cj.jdbc.Driver
jdbc.url=jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=utf-8&useSSL=false
jdbc.username=your_username
jdbc.password=your_password
```

### 3. Configure Tomcat

In IntelliJ IDEA:
1. Run → Edit Configurations
2. Click + → Tomcat Server → Local
3. Configure Tomcat installation directory (Recommended 9.0.118)
4. Add `day01:war exploded` in Deployment tab
5. Set Application context to `/day01`
6. Set HTTP port to 8080

### 4. Compile and Run

**Method 1: Console Run (Recommended for Learning)**
- Run the `main` method of `com.demo.main` class
- Use console menu for product management and shopping cart operations

**Method 2: Run Web Application in IDEA**
- Click the run button to start Tomcat
- Browser automatically opens `http://localhost:8080/day01/`

**Method 3: Maven Command Line**
```bash
# Compile and package
mvn clean package

# Deploy target/day01.war to Tomcat's webapps directory
# Or use Maven plugin to run
mvn tomcat7:run
```

## Usage Instructions

After starting Tomcat, visit the following addresses:

### Access URLs

| Page | URL | Description |
|------|-----|-------------|
| Homepage | `http://localhost:8080/day01/` | Navigation entry page |
| Product List | `http://localhost:8080/day01/product/list.html` | View all products |
| Product Detail | `http://localhost:8080/day01/product/detail.html?id=1` | View product details |
| Add Product | `http://localhost:8080/day01/product/add.html` | Add new product form |
| Shopping Cart | `http://localhost:8080/day01/cart/list.html` | View shopping cart |

### Operation Flow

1. Visit the homepage, click "Product Management" or "Shopping Cart"
2. Browse products on the product list page, click "Details" to view details
3. Select quantity and click "Add to Cart"
4. Click "View Cart" to view added products

## Three-Layer Architecture

### Controller Layer (Web Layer)
- Use Spring MVC annotations to handle HTTP requests
- Receive frontend request parameters
- Call DAO layer to process business logic
- Return JSON format responses

### DAO Layer (Data Access Layer)
- Encapsulate database operations
- Use MyBatis for ORM mapping
- Provide data persistence services
- Manage SqlSession lifecycle through Spring

### Persistence Layer (MyBatis)
- Use Mapper interfaces and XML mapping files
- Implement SQL mapping for database operations
- Support dynamic SQL and result mapping

## Development Standards

1. **Naming Standards**
   - Class names: PascalCase (e.g., ProductController)
   - Method names: camelCase (e.g., addProduct)
   - Constants: UPPER_SNAKE_CASE (e.g., MAX_COUNT)

2. **Comment Standards**
   - Classes and interfaces must have JavaDoc comments
   - Methods must have function descriptions
   - Complex business logic must have implementation descriptions

3. **Code Layering**
   - Strictly follow three-layer architecture
   - Avoid cross-layer calls
   - Use interfaces for decoupling

## Common Issues

### 1. Database Connection Failed
Check if the database configuration in `db.properties` is correct, ensure MySQL service is running.

### 2. Compilation Error
Ensure JDK version is 17 or higher, Maven dependencies are correctly downloaded. Execute `Reload Maven Project`.

### 3. Port Conflict
If port 8080 is occupied, modify the port number in Tomcat configuration.

### 4. JSON Parse Error
Check if Application context is correctly set to `/day01`.

### 5. Runtime Exception
Check if database tables are created, and table structure matches entity classes.

### 6. Blank Frontend Page
Check browser console for JavaScript errors, confirm Vue and Element UI CDN resources load correctly.

### 7. Add Product Failed
Confirm all required fields (name, price) are filled, and price format is correct.

## Extension Features

Consider adding the following features:
- Product category management
- User login and registration
- Order management
- Payment function
- Product search and filtering
- Pagination display (PageHelper already integrated)
- Product image upload
- Cart item quantity modification and deletion

## License

This project is for learning and reference purposes only.

## Contact Information

If you have any questions or suggestions, please contact us through:
- Submit an Issue to the project repository
- Send an email to the project maintainer

---

**Note**: This is a learning project that demonstrates the basic usage of the MyBatis framework and the design philosophy of three-layer architecture. In a production environment, additional considerations for security, performance optimization, exception handling, etc., are needed.
