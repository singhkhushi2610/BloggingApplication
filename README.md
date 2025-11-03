# Blogging Application - REST API

A comprehensive Spring Boot REST API for a blogging platform with JWT authentication, MongoDB database, and Swagger documentation.

## 🚀 Features

- **User Authentication & Authorization** with JWT tokens
- **Blog Post Management** (CRUD operations)
- **Category Management** for organizing posts
- **Comment System** for user interactions
- **File Upload** for post images
- **Role-based Access Control** (Admin/User)
- **API Documentation** with Swagger/OpenAPI
- **MongoDB Integration** for data persistence
- **Email Notifications** via Spring Mail — sends alerts when a new comment is added to a post  
- **Comprehensive Unit Tests** using JUnit & Mockito with 85% code coverage  

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.3.5
- **Database**: MongoDB
- **Security**: Spring Security + JWT
- **Documentation**: Swagger/OpenAPI 3
- **Build Tool**: Maven
- **Java Version**: 17

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB instance (local or cloud)

## ⚙️ Configuration

### Environment Variables

Create environment variables for sensitive configuration:

```bash
# MongoDB Configuration
MONGO_URI=mongodb://localhost:27017

# JWT Configuration
JWT_SECRET=your-strong-jwt-secret-key-here
JWT_EXPIRATION=3600000

# Admin Configuration
ADMIN_EMAIL=admin@yourdomain.com
ADMIN_PASSWORD=your-secure-admin-password
```

### Application Properties

The application uses Spring profiles:
- `dev` - Development configuration (default)
- `prod` - Production configuration

## 🚀 Getting Started

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd BloggingApplication
   ```

2. **Set up development configuration**
   
   **Option A: Create local configuration file**
   ```bash
   # Copy the template and customize it
   cp application-dev.properties.template application-dev.properties
   # Edit application-dev.properties with your MongoDB connection details
   ```
   
   **Option B: Use environment variables**
   
   **Windows (PowerShell):**
   ```powershell
   $env:MONGO_URI="mongodb://localhost:27017"  # For local MongoDB
   # OR use your MongoDB Atlas URI:
   # $env:MONGO_URI="mongodb+srv://username:password@cluster.mongodb.net/database"
   $env:JWT_SECRET="your-strong-jwt-secret"
   $env:ADMIN_EMAIL="admin@yourdomain.com"
   $env:ADMIN_PASSWORD="your-secure-password"
   ```
   
   **Linux/Mac:**
   ```bash
   export MONGO_URI="mongodb://localhost:27017"  # For local MongoDB
   # OR use your MongoDB Atlas URI:
   # export MONGO_URI="mongodb+srv://username:password@cluster.mongodb.net/database"
   export JWT_SECRET="your-strong-jwt-secret"
   export ADMIN_EMAIL="admin@yourdomain.com"
   export ADMIN_PASSWORD="your-secure-password"
   ```
   
   **Note**: The `application-dev.properties` file is gitignored for security. Use the template file to create your local configuration.

3. **Build and run the application**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Access the application**
   - API Base URL: `http://localhost:9090`
   - Swagger UI: `http://localhost:9090/swagger-ui.html`

## 📚 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Posts
- `GET /api/posts` - Get all posts (public)
- `GET /api/posts/{id}` - Get post by ID (public)
- `POST /api/posts` - Create new post (authenticated)
- `PUT /api/posts/{id}` - Update post (authenticated)
- `DELETE /api/posts/{id}` - Delete post (authenticated)

### Categories
- `GET /api/categories` - Get all categories (public)
- `POST /api/categories` - Create category (admin only)
- `PUT /api/categories/{id}` - Update category (admin only)
- `DELETE /api/categories/{id}` - Delete category (admin only)

### Users
- `GET /api/users` - Get all users (admin only)
- `GET /api/users/{id}` - Get user by ID (authenticated)
- `PUT /api/users/{id}` - Update user (authenticated)
- `DELETE /api/users/{id}` - Delete user (admin only)

## 🔐 Security

- **JWT Authentication**: Secure token-based authentication
- **Role-based Authorization**: Admin and User roles
- **Password Encryption**: BCrypt password hashing
- **Input Validation**: Request validation using Bean Validation

## 📝 Database Schema

### Collections
- **users**: User accounts and profiles
- **posts**: Blog posts with content and metadata
- **categories**: Post categorization
- **comments**: User comments on posts
- **roles**: User roles and permissions

## 🧪 Testing

Run tests using Maven:
```bash
mvn test
```

## 📦 Building for Production

```bash
mvn clean package -Pprod
java -jar target/blog-app-apis-0.0.1-SNAPSHOT.jar
```

## 📧 Email Notifications on New Comments

This feature enhances user engagement by sending **automated email notifications** whenever a new comment is added to a blog post.

### ✨ Overview
- When a user comments on a post, the **post author** immediately receives an email notification.
- Helps post owners stay updated on interactions and respond quickly.
- Built using **Spring Boot Starter Mail** for seamless SMTP integration.

### ⚙️ Configuration

Add the following properties to your `application.properties`:

```properties
# SMTP Configuration for Email Notifications
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password

# Enable authentication and TLS
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true

# Optional: Connection timeout settings
spring.mail.properties.mail.smtp.connectiontimeout=5000
spring.mail.properties.mail.smtp.timeout=5000
spring.mail.properties.mail.smtp.writetimeout=5000
```

