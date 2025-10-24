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
- **CORS Configuration**: Proper cross-origin resource sharing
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

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## ⚠️ Security Notice

- Never commit sensitive data (passwords, API keys, database credentials) to version control
- Use environment variables for production configuration
- Regularly update dependencies to address security vulnerabilities
- Use strong, unique secrets and passwords in production environments