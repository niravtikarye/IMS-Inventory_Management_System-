# IMS - Inventory Management System

An enterprise-grade Inventory Management System (IMS) designed for seamless client operations. Built with Spring Boot and GraphQL, it leverages Oracle Database for robust data management and Spring Data JPA for data access.

## 🚀 Overview

The Inventory Management System (IMS) is developed to help clients track, manage, and optimize their inventory workflows. By utilizing a modern tech stack—including GraphQL for efficient data querying—the system ensures high performance, flexibility, and scalability.

## ✨ Features

- **Inventory Tracking**: Monitor stock levels, product details, and inventory movements.
- **GraphQL API**: Flexible and efficient data fetching via GraphQL endpoints, reducing over-fetching of data.
- **Relational Data Management**: Leveraging Spring Data JPA with an Oracle Database backend for secure, transactional data persistence.
- **JSP Views Integration**: Support for server-side rendered views using Tomcat Embed Jasper and JSTL.

## 🛠️ Technology Stack

- **Backend Framework**: Java 17, Spring Boot (3.2.2)
- **Database**: Oracle Database (ojdbc11)
- **ORM**: Spring Data JPA (Hibernate)
- **API**: Spring for GraphQL
- **Frontend / Views**: JSP, JSTL (via Tomcat Embed Jasper)
- **Build Tool**: Apache Maven

## 📋 Prerequisites

Ensure you have the following installed before setting up the project locally:

- [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Apache Maven](https://maven.apache.org/download.cgi)
- Oracle Database instance (local or remote)

## ⚙️ Installation & Setup

1. **Clone the repository (or navigate to the project directory):**
   ```bash
   cd IMS-Inventory_Management_System
   ```

2. **Database Configuration:**
   - Ensure your Oracle Database instance is running.
   - Update your `src/main/resources/application.properties` (or `.yml`) with the appropriate Oracle DB connection details:
     ```properties
     spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XEPDB1
     spring.datasource.username=your_username
     spring.datasource.password=your_password
     spring.datasource.driver-class-name=oracle.jdbc.OracleDriver
     
     spring.jpa.hibernate.ddl-auto=update
     spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.OracleDialect
     ```

3. **Build the project:**
   Compile the code and download dependencies using Maven wrapper or local Maven.
   ```bash
   ./mvnw clean install
   ```
   *(Or `mvn clean install` if Maven is installed locally)*

4. **Run the Application:**
   Start the Spring Boot application using Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
   Alternatively, run the generated JAR file:
   ```bash
   java -jar target/IMS-0.0.1-SNAPSHOT.jar
   ```

5. **Access the API:**
   - The application will start on `http://localhost:8080` (by default).
   - GraphQL endpoint and GraphiQL interface (if enabled) can typically be accessed via `/graphql` and `/graphiql`.

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

## 📄 License

This project is proprietary / licensed under specific client terms. (Update this section based on actual licensing).
