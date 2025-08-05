# CMS Backend

This is the Spring Boot backend for the Content Management System (CMS) application.

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher

### Database Setup

1. **Create MySQL Database:**
   ```sql
   CREATE DATABASE cms;
   USE cms;
   ```

2. **Database Configuration:**
   - The application will automatically create tables using JPA/Hibernate
   - Default database credentials are in `application.properties`
   - Update the credentials if needed:
     ```properties
     spring.datasource.username = your_username
     spring.datasource.password = your_password
     ```

### Running the Application

1. **Navigate to the backend directory:**
   ```bash
   cd CMS/backend
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application:**
   - Backend will run on: http://localhost:3002

### API Endpoints

#### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login user
- `GET /api/auth` - Get all users (admin only)

#### Admin Posts (Requires ADMIN role)
- `GET /api/posts` - Get all posts
- `GET /api/posts/{id}` - Get post by ID
- `GET /api/posts/user/{userId}` - Get posts by user ID
- `POST /api/posts` - Create new post
- `PUT /api/posts/{id}` - Update post
- `PUT /api/posts/{id}/publish` - Publish post
- `DELETE /api/posts/{id}` - Delete post

#### Public Posts (No authentication required)
- `GET /api/public/posts` - Get all published posts
- `GET /api/public/posts/{id}` - Get published post by ID

### Initial Setup

1. **Create Admin User:**
   ```bash
   curl -X POST http://localhost:3002/api/auth/register \
   -H "Content-Type: application/json" \
   -d '{
     "name": "Admin User",
     "email": "admin@cms.com",
     "password": "admin123",
     "userName": "admin",
     "roleNames": ["ADMIN"]
   }'
   ```

2. **Login to get JWT token:**
   ```bash
   curl -X POST http://localhost:3002/api/auth/login \
   -H "Content-Type: application/json" \
   -d '{
     "userName": "admin",
     "password": "admin123"
   }'
   ```

3. **Use the JWT token in subsequent requests:**
   ```bash
   curl -X GET http://localhost:3002/api/posts \
   -H "Authorization: Bearer YOUR_JWT_TOKEN"
   ```

### Database Tables

The following tables will be created automatically:
- `user_details` - User information
- `roles` - User roles
- `user_roles` - User-role mapping
- `post` - Blog posts

### Security

- JWT-based authentication
- Role-based authorization (ADMIN, USER, GUEST)
- Password encryption using BCrypt
- CORS enabled for frontend integration 