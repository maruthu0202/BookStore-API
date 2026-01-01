# 📚 Bookstore Management System - REST API

A complete **RESTful API** for managing a bookstore with JWT authentication, role-based access control, book inventory management, and order processing built with **Spring Boot 3.2.1**, **MySQL**, and **Docker**.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.1-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED)
![License](https://img.shields.io/badge/License-MIT-yellow)

---

## 🚀 Features

✅ **JWT-based Authentication** - Secure token-based authentication  
✅ **Role-Based Access Control** - Admin and Customer roles  
✅ **Book Management** - CRUD operations for books (Admin only)  
✅ **Order Management** - Place and track orders  
✅ **User Registration & Login** - Secure user management  
✅ **Pagination & Search** - Efficient data retrieval  
✅ **Input Validation** - Request validation with error handling  
✅ **MySQL Database** - Dockerized database for easy setup  
✅ **Swagger/OpenAPI Documentation** - Interactive API docs  
✅ **Global Exception Handling** - Consistent error responses  

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 17 | Programming Language |
| **Spring Boot** | 3.2.1 | Backend Framework |
| **Spring Security** | 6.2.1 | Authentication & Authorization |
| **Spring Data JPA** | 3.2.1 | Database ORM |
| **MySQL** | 8.0 | Relational Database |
| **JWT (jjwt)** | 0.12.3 | Token-based Authentication |
| **Swagger/OpenAPI** | 2.2.0 | API Documentation |
| **Lombok** | Latest | Code Generation |
| **Maven** | 3.9+ | Build Tool |
| **Docker** | Latest | Containerization |

---

## 📋 Prerequisites

Before running this project, make sure you have:

- ☑️ **Java 17** or higher
- ☑️ **Maven 3.6+**
- ☑️ **Docker** and **Docker Compose**
- ☑️ **Git** (optional, for cloning)

### Installation Commands (Ubuntu/Debian/Kali Linux):

```bash
# Install Java 17
sudo apt update
sudo apt install openjdk-17-jdk -y

# Install Maven
sudo apt install maven -y

# Install Docker
sudo apt install docker.io docker-compose -y
sudo systemctl start docker
sudo systemctl enable docker
sudo usermod -aG docker $USER
newgrp docker

# Verify installations
java -version
mvn -version
docker --version
```

---

## 🏃 Quick Start

### 1️⃣ Clone or Download Project

```bash
cd ~/bookstore-api
```

### 2️⃣ Start MySQL Database

```bash
# Start MySQL in Docker
docker-compose up -d mysqldb

# Check if MySQL is running
docker-compose ps

# View MySQL logs (wait for "ready for connections")
docker-compose logs -f mysqldb
```

### 3️⃣ Run Spring Boot Application

```bash
# Run with Maven
mvn spring-boot:run

# Or build JAR and run
mvn clean package
java -jar target/bookstore-api-1.0.0.jar
```

### 4️⃣ Access the API

- **API Base URL**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

---

## 📚 API Endpoints

### 🔐 Authentication (Public)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `POST` | `/api/register` | Register a new user | ❌ No |
| `POST` | `/api/login` | Login and get JWT token | ❌ No |

### 📖 Books

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `GET` | `/api/books` | Get all books (paginated) | ❌ No |
| `GET` | `/api/books/{id}` | Get book by ID | ❌ No |
| `GET` | `/api/books/search?title=...` | Search books by title | ❌ No |
| `GET` | `/api/books/search?author=...` | Search books by author | ❌ No |
| `GET` | `/api/books/search?genre=...` | Search books by genre | ❌ No |
| `POST` | `/api/books` | Add new book | ✅ Admin |
| `PUT` | `/api/books/{id}` | Update book | ✅ Admin |
| `DELETE` | `/api/books/{id}` | Delete book | ✅ Admin |

### 🛒 Orders

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `GET` | `/api/orders` | Get all orders | ✅ Admin |
| `GET` | `/api/orders/{id}` | Get order by ID | ✅ Customer/Admin |
| `POST` | `/api/orders` | Place new order | ✅ Customer/Admin |
| `PUT` | `/api/orders/{id}/status` | Update order status | ✅ Admin |

---

## 🧪 API Testing Examples

### 1. Register an Admin User

```bash
curl -X POST http://localhost:8080/api/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Admin User",
    "email": "admin@bookstore.com",
    "password": "admin123",
    "roles": ["ROLE_ADMIN"]
  }'
```

**Response:**
```json
"User registered successfully with ID: 1"
```

---

### 2. Login

```bash
curl -X POST http://localhost:8080/api/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@bookstore.com",
    "password": "admin123"
  }'
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "id": 1,
  "name": "Admin User",
  "email": "admin@bookstore.com",
  "roles": ["ROLE_ADMIN"]
}
```

**Copy the `token` value for next requests!**

---

### 3. Add a Book (Admin Only)

```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "title": "Clean Code",
    "authors": "Robert C. Martin",
    "genre": "Programming",
    "isbn": "978-0132350884",
    "price": 29.99,
    "description": "A Handbook of Agile Software Craftsmanship",
    "stockQuantity": 50,
    "imageUrl": "https://example.com/clean-code.jpg"
  }'
```

**Response:**
```json
{
  "id": 1,
  "title": "Clean Code",
  "authors": "Robert C. Martin",
  "genre": "Programming",
  "isbn": "978-0132350884",
  "price": 29.99,
  "description": "A Handbook of Agile Software Craftsmanship",
  "stockQuantity": 50,
  "imageUrl": "https://example.com/clean-code.jpg",
  "createdAt": "2026-01-01T13:30:00",
  "updatedAt": "2026-01-01T13:30:00"
}
```

---

### 4. Get All Books (Public)

```bash
curl http://localhost:8080/api/books
```

**Response:**
```json
{
  "content": [
    {
      "id": 1,
      "title": "Clean Code",
      "authors": "Robert C. Martin",
      "genre": "Programming",
      "isbn": "978-0132350884",
      "price": 29.99,
      ...
    }
  ],
  "pageable": {...},
  "totalElements": 1,
  "totalPages": 1
}
```

---

### 5. Search Books by Title

```bash
curl "http://localhost:8080/api/books/search?title=clean&page=0&size=10"
```

---

### 6. Register a Customer

```bash
curl -X POST http://localhost:8080/api/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Customer",
    "email": "john@customer.com",
    "password": "customer123"
  }'
```

---

### 7. Place an Order (Customer)

First, login as customer and get the token. Then:

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer CUSTOMER_TOKEN_HERE" \
  -d '{
    "items": [
      {
        "bookId": 1,
        "quantity": 2
      }
    ]
  }'
```

**Response:**
```json
{
  "id": 1,
  "userId": 2,
  "customerName": "John Customer",
  "customerEmail": "john@customer.com",
  "items": [
    {
      "bookId": 1,
      "bookTitle": "Clean Code",
      "quantity": 2,
      "price": 29.99,
      "subtotal": 59.98
    }
  ],
  "totalAmount": 59.98,
  "orderStatus": "PENDING",
  "paymentStatus": "PENDING",
  "createdAt": "2026-01-01T13:45:00"
}
```

---

### 8. Get All Orders (Admin Only)

```bash
curl http://localhost:8080/api/orders \
  -H "Authorization: Bearer ADMIN_TOKEN_HERE"
```

---

### 9. Update Order Status (Admin Only)

```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer ADMIN_TOKEN_HERE" \
  -d '{
    "orderStatus": "SHIPPED"
  }'
```

---

## 🗄️ Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE user_roles (
    user_id BIGINT,
    role ENUM('ROLE_CUSTOMER', 'ROLE_ADMIN')
);
```

### Books Table
```sql
CREATE TABLE books (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    authors TEXT,
    genre VARCHAR(255),
    isbn VARCHAR(255) UNIQUE,
    price DOUBLE NOT NULL,
    description TEXT,
    stock_quantity INT NOT NULL,
    image_url VARCHAR(255),
    created_at DATETIME,
    updated_at DATETIME
);
```

### Orders Table
```sql
CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    customer_name VARCHAR(255) NOT NULL,
    customer_email VARCHAR(255) NOT NULL,
    total_amount DOUBLE NOT NULL,
    order_status ENUM('PENDING', 'PROCESSING', 'SHIPPED', 'DELIVERED', 'CANCELLED'),
    payment_status ENUM('PENDING', 'PAID', 'FAILED', 'REFUNDED'),
    created_at DATETIME
);

CREATE TABLE order_items (
    order_id BIGINT,
    book_id BIGINT,
    book_title VARCHAR(255),
    quantity INT,
    price DOUBLE,
    subtotal DOUBLE
);
```

---

## 🐳 Docker Commands

### Start MySQL
```bash
docker-compose up -d mysqldb
```

### Stop MySQL
```bash
docker-compose down
```

### View MySQL Logs
```bash
docker-compose logs -f mysqldb
```

### Connect to MySQL
```bash
docker exec -it bookstore-mysql mysql -u bookstore_user -pbookstore_pass bookstore_db
```

### MySQL Queries
```sql
-- View all books
SELECT * FROM books;

-- View all users
SELECT * FROM users;

-- View all orders
SELECT * FROM orders;

-- View order items
SELECT * FROM order_items;
```

### Remove Everything (including data)
```bash
docker-compose down -v
```

---

## 📁 Project Structure

```
bookstore-api/
├── src/
│   ├── main/
│   │   ├── java/com/bookstore/
│   │   │   ├── BookstoreApplication.java
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   ├── JwtAuthenticationFilter.java
│   │   │   │   └── SwaggerConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── BookController.java
│   │   │   │   └── OrderController.java
│   │   │   ├── dto/
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   ├── JwtResponse.java
│   │   │   │   ├── OrderRequest.java
│   │   │   │   ├── OrderItemRequest.java
│   │   │   │   └── OrderStatusRequest.java
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   └── ErrorResponse.java
│   │   │   ├── model/
│   │   │   │   ├── Book.java
│   │   │   │   ├── User.java
│   │   │   │   ├── Order.java
│   │   │   │   ├── OrderItem.java
│   │   │   │   ├── Role.java
│   │   │   │   ├── OrderStatus.java
│   │   │   │   └── PaymentStatus.java
│   │   │   ├── repository/
│   │   │   │   ├── BookRepository.java
│   │   │   │   ├── UserRepository.java
│   │   │   │   └── OrderRepository.java
│   │   │   └── service/
│   │   │       ├── BookService.java
│   │   │       ├── UserService.java
│   │   │       ├── OrderService.java
│   │   │       └── JwtService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/bookstore/
│           └── BookstoreApplicationTests.java
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```

---

## ⚙️ Configuration

### application.properties

```properties
# Application
spring.application.name=bookstore-api
server.port=8080

# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db
spring.datasource.username=bookstore_user
spring.datasource.password=bookstore_pass
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT Configuration
jwt.secret=5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437
jwt.expiration=86400000

# Swagger Configuration
springdoc.swagger-ui.path=/swagger-ui.html
```

---

## 🔒 Security

### JWT Token
- Tokens expire after **24 hours** (86400000 ms)
- Secret key is stored in `application.properties`
- Tokens must be sent in `Authorization: Bearer <token>` header

### Password Encryption
- All passwords are encrypted using **BCrypt**
- Stored securely in the database

### Role-Based Access
- **Admin**: Can manage books, view all orders, update order status
- **Customer**: Can browse books, place orders, view own orders

---

## 🧪 Testing

### Using Swagger UI (Recommended)
1. Start the application
2. Open http://localhost:8080/swagger-ui.html
3. Click "Authorize" button
4. Enter: `Bearer YOUR_TOKEN_HERE`
5. Test all endpoints interactively!

### Using Postman
1. Import API endpoints from Swagger
2. Set Authorization header: `Bearer YOUR_TOKEN`
3. Test requests

### Unit Tests
```bash
mvn test
```

---

## 🚀 Deployment

### Build JAR File
```bash
mvn clean package
```

JAR file will be created at: `target/bookstore-api-1.0.0.jar`

### Run JAR
```bash
java -jar target/bookstore-api-1.0.0.jar
```

### Docker Deployment (Full Stack)
```bash
docker-compose up --build
```

---

## 🐛 Troubleshooting

### Port 8080 already in use
```bash
# Kill process on port 8080
sudo kill -9 $(sudo lsof -t -i:8080)
```

### MySQL connection failed
```bash
# Restart MySQL container
docker-compose restart mysqldb

# Check MySQL logs
docker-compose logs mysqldb
```

### Circular dependency error
Already fixed with `@Lazy` annotation in SecurityConfig

---

## 📄 License

This project is licensed under the **MIT License**.

---

## 👨‍💻 Author

**Maruthu**  
📧 Email: maruthu2456@gmail.com 
🌐 GitHub: https://github.com/maruthu0202


---

## 🙏 Acknowledgments

- Spring Boot Documentation
- JWT.io
- Docker Documentation
- Stack Overflow Community

---

## 📞 Support

If you encounter any issues or have questions:

1. Check the [Troubleshooting](#-troubleshooting) section
2. Review API documentation at http://localhost:8080/swagger-ui.html
3. Check application logs
4. Open an issue on GitHub

---

## 🎯 Future Enhancements

- [ ] Payment Gateway Integration (Stripe/PayPal)
- [ ] Book Reviews and Ratings
- [ ] Email Notifications
- [ ] Admin Dashboard (Frontend)
- [ ] Real-time Order Tracking
- [ ] Wishlist Feature
- [ ] Discount Coupons
- [ ] Inventory Alerts
- [ ] Export Reports (PDF/Excel)

---

**⭐ If you find this project helpful, please give it a star!**

---

Made with ❤️ by Maruthu
