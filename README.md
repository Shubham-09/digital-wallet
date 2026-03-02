# 💼 Digital Wallet - Spring Boot Application

A full-stack digital wallet management system built with **Spring Boot 4.0.3**, **JPA/Hibernate**, and **H2 Database**. This application demonstrates one-to-one entity relationships, RESTful API design, and modern web development practices.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-green)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![H2 Database](https://img.shields.io/badge/Database-H2-blue)

---

## 📋 Table of Contents

- [Features](#-features)
- [Architecture](#-architecture)
- [Technologies Used](#-technologies-used)
- [Prerequisites](#-prerequisites)
- [Installation & Setup](#-installation--setup)
- [Running the Application](#-running-the-application)
- [API Endpoints](#-api-endpoints)
- [Database Configuration](#-database-configuration)
- [Project Structure](#-project-structure)
- [Usage Examples](#-usage-examples)
- [Troubleshooting](#-troubleshooting)
- [Contributing](#-contributing)

---

## ✨ Features

- 🔐 **User Registration** - Create new users with auto-generated crypto-style wallet addresses
- 💰 **Wallet Management** - One-to-one mapping between users and wallets
- 💵 **Add Funds** - Transactional money deposits with BigDecimal precision
- 🗑️ **Account Deletion** - Cascade delete users and their wallets
- 📊 **View All Wallets** - List all registered users with wallet details
- 🌐 **Modern Web UI** - Responsive glassmorphism design with neon accents
- 💾 **In-Memory Database** - H2 database with console access for debugging

---

## 🏗️ Architecture

This application follows a **3-tier architecture**:

```
┌─────────────────┐
│   Frontend UI   │  → Responsive HTML/CSS/JavaScript
│  (index.html)   │
└────────┬────────┘
         │ HTTP/REST
┌────────▼────────┐
│   Controller    │  → WalletController (@RestController)
│     Layer       │     Handles HTTP requests/responses
└────────┬────────┘
         │
┌────────▼────────┐
│   Service       │  → WalletService (@Service)
│     Layer       │     Business logic & transactions
└────────┬────────┘
         │
┌────────▼────────┐
│  Repository     │  → UserRepository (JpaRepository)
│     Layer       │     Database operations
└────────┬────────┘
         │
┌────────▼────────┐
│   Database      │  → H2 In-Memory Database
│  (app_users,    │
│    wallet)      │
└─────────────────┘
```

### Entity Relationship

```
AppUser (1) ←──→ (1) Wallet
   ├─ id (PK)          ├─ id (PK)
   ├─ username         ├─ walletAddress (unique)
   ├─ email            └─ balance (BigDecimal)
   └─ wallet_id (FK)
```

---

## 🛠️ Technologies Used

### Backend
- **Spring Boot 4.0.3** - Application framework
- **Spring Data JPA** - ORM and database abstraction
- **Hibernate** - JPA implementation
- **H2 Database** - In-memory database
- **Lombok** - Code generation (getters/setters)
- **Maven** - Dependency management

### Frontend
- **HTML5** - Structure
- **CSS3** - Glassmorphism UI design
- **JavaScript (ES6+)** - Fetch API for REST calls

### Java Version
- **Java 21** (LTS)

---

## 📦 Prerequisites

Before running this application, ensure you have:

- ☕ **Java Development Kit (JDK) 21** or higher
- 📦 **Maven 3.8+** (or use included Maven wrapper)
- 🌐 **Web Browser** (Chrome, Firefox, Safari, Edge)
- 📝 **IDE** (IntelliJ IDEA, Eclipse, VS Code - optional)

---

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd digital-wallet
```

### 2. Verify Java Version

```bash
java -version
# Should show Java 21 or higher
```

### 3. Build the Project

Using Maven wrapper (recommended):

```bash
./mvnw clean install
```

Or using system Maven:

```bash
mvn clean install
```

---

## ▶️ Running the Application

### Option 1: Using Maven (Recommended)

```bash
./mvnw spring-boot:run
```

### Option 2: Using Java JAR

```bash
./mvnw clean package
java -jar target/digital-wallet-0.0.1-SNAPSHOT.jar
```

### Option 3: From IDE

Run the main class: `com.novus.digitalwallet.DigitalWalletApplication`

---

## 🌐 Accessing the Application

Once the application starts successfully:

- **Web UI**: http://localhost:8080/index.html
- **H2 Console**: http://localhost:8080/h2-console
- **API Base URL**: http://localhost:8080/api

### H2 Database Console Credentials
- **JDBC URL**: `jdbc:h2:mem:walletdb`
- **Username**: `sa`
- **Password**: _(leave empty)_

---

## 📡 API Endpoints

### Base URL: `/api`

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| POST | `/api/register` | Register a new user with auto-generated wallet | `{ "username": "string", "email": "string" }` | User object with wallet |
| GET | `/api/users` | Get all registered users | None | Array of users |
| PUT | `/api/add-money/{userId}?amount={amount}` | Add funds to user's wallet | Query param: `amount` | Success message |
| DELETE | `/api/delete/{id}` | Delete user and wallet | None | Confirmation message |

---

## 📝 Usage Examples

### 1. Register a New User

**Request:**
```bash
curl -X POST http://localhost:8080/api/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "satoshi_nakamoto",
    "email": "satoshi@bitcoin.org"
  }'
```

**Response:**
```json
{
  "id": 1,
  "username": "satoshi_nakamoto",
  "email": "satoshi@bitcoin.org",
  "wallet": {
    "id": 1,
    "walletAddress": "0xA3B4C5D6",
    "balance": 0.00
  }
}
```

### 2. Add Funds

**Request:**
```bash
curl -X PUT "http://localhost:8080/api/add-money/1?amount=100.50"
```

**Response:**
```
Success! Added $100.50. New Balance: $100.50
```

### 3. Get All Users

**Request:**
```bash
curl http://localhost:8080/api/users
```

**Response:**
```json
[
  {
    "id": 1,
    "username": "satoshi_nakamoto",
    "email": "satoshi@bitcoin.org",
    "wallet": {
      "id": 1,
      "walletAddress": "0xA3B4C5D6",
      "balance": 100.50
    }
  }
]
```

### 4. Delete User

**Request:**
```bash
curl -X DELETE http://localhost:8080/api/delete/1
```

**Response:**
```
User and Wallet deleted successfully.
```

---

## 💾 Database Configuration

### Current Setup (Development)

The application uses **H2 in-memory database** which is perfect for development and testing.

**Configuration** (`src/main/resources/application.properties`):
```properties
spring.datasource.url=jdbc:h2:mem:walletdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

### Schema

Tables are auto-created from JPA entities:

**app_users**
```sql
CREATE TABLE app_users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255),
    email VARCHAR(255),
    wallet_id BIGINT UNIQUE,
    FOREIGN KEY (wallet_id) REFERENCES wallet(id)
);
```

**wallet**
```sql
CREATE TABLE wallet (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    wallet_address VARCHAR(255) UNIQUE NOT NULL,
    balance DECIMAL(19,2)
);
```

---

## 📂 Project Structure

```
digital-wallet/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── FrontendLauncher.java           # Standalone HTTP server (port 3000)
│   │   │   └── com/novus/digitalwallet/
│   │   │       ├── DigitalWalletApplication.java  # Main Spring Boot app
│   │   │       ├── controller/
│   │   │       │   └── WalletController.java      # REST API endpoints
│   │   │       ├── entity/
│   │   │       │   ├── AppUser.java               # User entity (JPA)
│   │   │       │   └── Wallet.java                # Wallet entity (JPA)
│   │   │       ├── repository/
│   │   │       │   └── UserRepository.java        # JPA Repository
│   │   │       └── service/
│   │   │           └── WalletService.java         # Business logic
│   │   └── resources/
│   │       ├── application.properties             # App configuration
│   │       └── static/
│   │           └── index.html                     # Frontend UI
│   └── test/
│       └── java/
│           └── com/novus/digitalwallet/
│               └── DigitalWalletApplicationTests.java
├── pom.xml                                      # Maven dependencies
├── mvnw                                         # Maven wrapper (Unix)
├── mvnw.cmd                                     # Maven wrapper (Windows)
├── HELP.md
└── README.md
```

---

## 🎨 Frontend Features

The web UI (`index.html`) includes:

- **Glassmorphism Design** - Modern frosted glass effect
- **Neon Accents** - Cyberpunk-inspired cyan highlights
- **Responsive Layout** - Mobile-first design with breakpoints
- **Real-time Updates** - Auto-refresh after operations
- **Form Validation** - Client-side input validation
- **Action Cards** - Individual wallet management per user

---

## 🐛 Troubleshooting

### Port Already in Use

If port 8080 is occupied, change it in `application.properties`:
```properties
server.port=9090
```

### H2 Console Not Accessible

Ensure these properties are set:
```properties
spring.h2.console.enabled=true
spring.h2.console.settings.web-allow-others=true
```

### CORS Issues

If running frontend separately, add CORS configuration:
```java
@CrossOrigin(origins = "http://localhost:3000")
```

### Database Schema Not Created

Check Hibernate DDL setting:
```properties
spring.jpa.hibernate.ddl-auto=create-drop
```

### Maven Build Fails

Clear Maven cache and rebuild:
```bash
./mvnw clean install -U
```

---

## 📤 GitHub Upload Guide

Want to upload this project to GitHub? Follow our comprehensive guide:

👉 **[See GITHUB_UPLOAD_GUIDE.md](GITHUB_UPLOAD_GUIDE.md)** for detailed step-by-step instructions.

### Quick Start

```bash
# 1. Initialize git repository
git init

# 2. Add all files
git add .

# 3. Create initial commit
git commit -m "Initial commit: Digital Wallet Spring Boot Application"

# 4. Add remote repository (replace YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/digital-wallet.git

# 5. Push to GitHub
git branch -M main
git push -u origin main
```

**Note**: You'll need to create the repository on GitHub first at https://github.com/new

---

## 🔄 Development Workflow

### Recommended Setup for Development

**Use Spring Boot only** (serves both frontend and backend):

1. Start the application: `./mvnw spring-boot:run`
2. Access UI at: `http://localhost:8080/index.html`
3. API calls use relative paths (`/api/*`)
4. No CORS issues (same origin)

### Alternative: Separate Frontend Server

If you prefer to run frontend separately (port 3000):

1. Add CORS to `WalletController.java`
2. Update `index.html` API base URL to `http://localhost:8080/api`
3. Run backend: `./mvnw spring-boot:run`
4. Run frontend: `java FrontendLauncher`

---

## 🧪 Testing

Run unit tests:
```bash
./mvnw test
```

Run with coverage:
```bash
./mvnw clean test jacoco:report
```

---

## 📈 Future Enhancements

- [ ] Add user authentication (Spring Security)
- [ ] Implement transfer between wallets
- [ ] Add transaction history
- [ ] Support multiple currencies
- [ ] Add email notifications
- [ ] Implement wallet export/import
- [ ] Add rate limiting
- [ ] Switch to PostgreSQL for production
- [ ] Add Docker support
- [ ] Implement CI/CD pipeline

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is created for educational purposes as part of a Dev Weekend workshop.

---

## 👨‍💻 Author

**Novus Digital Wallet Team**

---

## 🙏 Acknowledgments

- Spring Boot Team for the excellent framework
- H2 Database for the lightweight in-memory database
- Lombok Project for reducing boilerplate code

---

## 📞 Support

If you encounter any issues or have questions:

1. Check the [Troubleshooting](#-troubleshooting) section
2. Review the [API documentation](#-api-endpoints)
3. Open an issue on GitHub

---

**Made with ❤️ using Spring Boot**

