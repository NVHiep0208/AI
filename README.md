# eCommerce Full-Stack Application

A complete eCommerce web application built with React frontend and Spring Boot backend.

## 🚨 **IMPORTANT: Prerequisites Required**

**Before running this application, you MUST install these development tools:**

- **Java 17+** (for Spring Boot backend)
- **Maven 3.6+** (for building Java projects)  
- **Node.js 16+** (for React frontend)

**📖 [See Installation Guide](INSTALLATION-GUIDE.md) for detailed setup instructions**

## Features

- **Frontend (React + Tailwind CSS)**:
  - Login page with username/password authentication
  - Product catalog with search and category filtering
  - Shopping cart functionality
  - Responsive design with modern UI

- **Backend (Spring Boot)**:
  - JWT-based authentication
  - RESTful API endpoints
  - Spring Security integration
  - PostgreSQL database with JPA

## Prerequisites

Before running the application, make sure you have:

1. **Java 17** or higher
2. **Maven 3.6+**
3. **Node.js 16+** and npm
4. **PostgreSQL 12+** (optional - app works with mock data)

## Quick Start

### Option 1: Use start.bat (Windows)
1. **Install prerequisites first** (see [Installation Guide](INSTALLATION-GUIDE.md))
2. **Double-click `start.bat`** to run both frontend and backend simultaneously

### Option 2: Manual Start
```bash
# Start Backend
cd backend
mvn spring-boot:run

# Start Frontend (new terminal)
cd frontend
npm start
```

## API Endpoints

- `POST /api/auth/login` - User authentication
- `GET /api/products` - Get all products (requires authentication)

## Default Users

The application comes with pre-loaded users:
- **Admin**: username: `admin`, password: `password123`
- **User**: username: `user`, password: `password123`

## Access URLs

- **Frontend**: http://localhost:3000
- **Backend**: http://localhost:8080

## Project Structure

```
ecommerce-app/
├── frontend/          # React application
│   ├── src/
│   │   ├── components/
│   │   │   ├── Login.jsx
│   │   │   └── Product.jsx
│   │   └── App.js
│   └── package.json
├── backend/           # Spring Boot application
│   ├── src/main/java/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── entity/
│   │   └── security/
│   └── pom.xml
├── start.bat         # Quick start script
├── start.ps1         # PowerShell alternative
├── install-prerequisites.ps1  # Prerequisites installer
└── INSTALLATION-GUIDE.md     # Detailed setup guide
```

## Technologies Used

- **Frontend**: React 18, Tailwind CSS, Axios
- **Backend**: Spring Boot 3.1, Spring Security, JWT, JPA
- **Database**: PostgreSQL
- **Build Tools**: Maven, npm

## Troubleshooting

1. **Port conflicts**: Make sure ports 3000 and 8080 are available
2. **Database connection**: Verify PostgreSQL is running and credentials are correct
3. **Dependencies**: Run `npm install` in frontend and `mvn clean install` in backend if needed
4. **Prerequisites missing**: See [Installation Guide](INSTALLATION-GUIDE.md) for help

## Getting Started

1. **📖 Read the [Installation Guide](INSTALLATION-GUIDE.md)**
2. **🔧 Install all prerequisites**
3. **🚀 Run `start.bat`**
4. **🌐 Open http://localhost:3000 in your browser**
5. **🔐 Login with admin/password123**
