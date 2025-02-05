# Spring Boot Learning Projects

A collection of progressive Spring Boot projects demonstrating core concepts from basic setup to advanced web development with database integration and templating.

## 📚 Project Overview

This repository contains four Spring Boot projects that build upon each other, providing a comprehensive learning path for Spring Boot development:

1. **spring-boot-basics** - Introduction to Spring Boot fundamentals
2. **spring-boot-di** - Dependency Injection concepts and implementation
3. **spring-boot-web** - Full-stack web application with REST APIs and database integration
4. **thymeleaf_basics** - Server-side templating with Thymeleaf for dynamic web pages

## 🚀 Projects

### 1. Spring Boot Basics (`spring-boot-basics/`)

**Purpose**: Introduction to Spring Boot framework and basic web development

**Key Features**:
- Basic Spring Boot application setup
- Simple REST controller implementation
- "Hello World" web endpoint
- Maven configuration with Spring Boot Starter Web

**Technologies Used**:
- Spring Boot 3.3.5
- Java 21
- Maven
- Spring Web

**Endpoints**:
- `GET /` - Returns welcome message

**How to Run**:
```bash
cd spring-boot-basics
./mvnw spring-boot:run
```

### 2. Spring Boot Dependency Injection (`spring-boot-di/`)

**Purpose**: Demonstrates Spring's Dependency Injection (DI) capabilities and IoC container

**Key Features**:
- Component scanning and bean management
- `@Autowired` annotation usage
- Interface-based dependency injection
- IoC container demonstration

**Technologies Used**:
- Spring Boot 3.3.5
- Java 21
- Maven
- Spring Core (DI/IoC)

**Key Classes**:
- `Computer` (Interface)
- `Laptop` & `Desktop` (Implementations)
- `Dev` (Service class with injected dependencies)

**How to Run**:
```bash
cd spring-boot-di
./mvnw spring-boot:run
```

### 3. Spring Boot Web Application (`spring-boot-web/`)

**Purpose**: Complete web application with REST APIs, database integration, and CRUD operations

**Key Features**:
- RESTful API endpoints
- JPA/Hibernate integration
- H2 in-memory database
- Complete CRUD operations
- Service layer architecture
- Repository pattern implementation
- Lombok for boilerplate reduction

**Technologies Used**:
- Spring Boot 3.3.5
- Java 21
- Maven
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- Spring Boot DevTools

**API Endpoints**:
- `GET /products` - Get all products
- `GET /products/{id}` - Get product by ID
- `POST /products` - Create new product
- `PUT /products` - Update existing product
- `DELETE /products/{id}` - Delete product by ID

**Database**: H2 in-memory database (accessible via H2 console)

**How to Run**:
```bash
cd spring-boot-web
./mvnw spring-boot:run
```

### 4. Thymeleaf Basics (`thymeleaf_basics/`)

**Purpose**: Server-side templating with Thymeleaf for dynamic web page generation

**Key Features**:
- Thymeleaf template engine integration
- Model-View-Controller (MVC) pattern
- Dynamic HTML generation
- Selection variables and expressions
- URL linking and path variables
- Conditional rendering and loops
- Property file integration

**Technologies Used**:
- Spring Boot 3.4.2
- Java 21
- Maven
- Spring Web
- Thymeleaf Template Engine
- Spring Boot DevTools

**Web Pages**:
- `GET /` or `/home` - Home page with basic templating
- `GET /sel_var` - Selection variables demonstration
- `GET /th_links` - Thymeleaf URL linking examples
- `GET /emp/{id}` - Dynamic employee information by ID

**Template Files**:
- `sax.html` - Basic Thymeleaf syntax
- `selectionVariable.html` - Object property access
- `linkurl.html` - URL generation and linking
- `conditional.html` - Conditional rendering
- `looping.html` - Iteration examples
- `switch.html` - Switch-case statements
- `propertyVariable.html` - Property file usage

**How to Run**:
```bash
cd thymeleaf_basics
./mvnw spring-boot:run
```

## 🛠️ Prerequisites

- **Java 21** or higher
- **Maven 3.6+** (or use included Maven wrapper)
- **IDE** (IntelliJ IDEA, Eclipse, VS Code)

## 📋 Getting Started

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd spring
   ```

2. **Choose a project to run**:
   ```bash
   # For basics
   cd spring-boot-basics && ./mvnw spring-boot:run
   
   # For dependency injection
   cd spring-boot-di && ./mvnw spring-boot:run
   
   # For web application
   cd spring-boot-web && ./mvnw spring-boot:run
   
   # For Thymeleaf templating
   cd thymeleaf_basics && ./mvnw spring-boot:run
   ```

3. **Access the applications**:
   - **Basics**: http://localhost:8080
   - **DI**: Console output (no web interface)
   - **Web**: http://localhost:8080/products
   - **Thymeleaf**: http://localhost:8080 (multiple pages available)

## 🗄️ Database Access (Web Project)

The web project uses H2 in-memory database. Access the H2 console at:
- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (leave empty)

## 📖 Learning Path

**Recommended order**:

1. **Start with `spring-boot-basics`** - Understand basic Spring Boot setup and web controllers
2. **Move to `spring-boot-di`** - Learn dependency injection and IoC concepts
3. **Continue with `spring-boot-web`** - Explore REST APIs and database integration
4. **Finish with `thymeleaf_basics`** - Master server-side templating for dynamic web pages

## 🔧 Project Structure

```
spring Boot/
├── spring-boot-basics/          # Basic Spring Boot application
│   ├── src/main/java/
│   │   └── com/engineeringDigest/springMvc/
│   │       ├── DemoAppApplication.java
│   │       └── Hello.java
│   └── pom.xml
├── spring-boot-di/              # Dependency Injection examples
│   ├── src/main/java/
│   │   └── com/learnSpring/DI_using_springBoot/
│   │       ├── DiUsingSpringBootApplication.java
│   │       ├── Computer.java
│   │       ├── Laptop.java
│   │       ├── Desktop.java
│   │       └── Dev.java
│   └── pom.xml
├── spring-boot-web/             # Full web application
│   ├── src/main/java/
│   │   └── com/telusko/spring_boot_web/
│   │       ├── SpringBootWebApplication.java
│   │       ├── model/Product.java
│   │       ├── repository/ProductRepo.java
│   │       ├── services/productService.java
│   │       └── controller/
│   │           ├── ProductController.java
│   │           ├── HomeController.java
│   │           └── LoginController.java
│   └── pom.xml
└── thymeleaf_basics/            # Thymeleaf templating
    ├── src/main/java/
    │   └── com/example/thymeleaf_basics/
    │       ├── ThymeleafBasicsApplication.java
    │       ├── model/Employee.java
    │       └── controller/
    │           ├── HomeController.java
    │           └── Controller2.java
    ├── src/main/resources/
    │   ├── templates/
    │   │   ├── sax.html
    │   │   ├── selectionVariable.html
    │   │   ├── linkurl.html
    │   │   ├── conditional.html
    │   │   ├── looping.html
    │   │   ├── switch.html
    │   │   └── propertyVariable.html
    │   ├── application.properties
    │   └── project.properties
    └── pom.xml
```

## 🧪 Testing

Each project includes test classes. Run tests using:

```bash
# Run tests for a specific project
cd <project-directory>
./mvnw test

# Run tests for all projects
./mvnw test
```

## 📚 Key Concepts Covered

- **Spring Boot Auto-configuration**
- **Dependency Injection & IoC Container**
- **RESTful Web Services**
- **Spring Data JPA**
- **Repository Pattern**
- **Service Layer Architecture**
- **Entity Mapping with JPA**
- **CRUD Operations**
- **Thymeleaf Template Engine**
- **Model-View-Controller (MVC)**
- **Server-side Rendering**
- **Dynamic HTML Generation**
- **Maven Build Management**

## 🤝 Contributing

Feel free to fork this repository and submit pull requests for improvements or additional examples.

## 📄 License

This project is for educational purposes. Feel free to use and modify as needed for learning.

---

**Happy Learning! 🎓**
