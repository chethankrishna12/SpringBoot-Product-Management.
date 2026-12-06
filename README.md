# Product Management System | Spring Boot & Thymeleaf

A web-based Product Management Application developed using Java, Spring Boot, Spring Data JPA, Thymeleaf, and MySQL. This application allows users to perform CRUD (Create, Read, Update, Delete) operations on product records through a simple and user-friendly web interface.

## Overview

The Product Management System provides a simple way to manage product information. Users can add new products, view all available products, update existing product details, and delete products from the database.

The application follows a layered architecture, separating the Controller, Service, Repository, and Entity components to maintain clean and organized code.

## Features

- **Add Product:** Register new products with their name and price.
- **View Products:** Display all stored products in a tabular format.
- **Edit Product:** Retrieve and modify existing product information.
- **Update Product:** Save updated product details to the database.
- **Delete Product:** Remove unwanted product records.
- **Database Integration:** Persist product information using MySQL and Spring Data JPA.
- **Dynamic Web Pages:** Render application pages using Thymeleaf.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot 4.2.0 | Application framework |
| Spring MVC | Web request handling |
| Spring Data JPA | Database operations |
| Hibernate | ORM implementation |
| MySQL | Relational database |
| Thymeleaf | Server-side HTML rendering |
| HTML5 | Web page structure |
| CSS3 | Web page styling |
| Maven | Dependency management and build |
| Lombok | Reducing boilerplate code |

## Project Architecture

The application follows a layered architecture:

```text
SpringBoot_Thymleaf
│
├── src/main/java
│   └── com.jsp.SpringBoot_Thymleaf
│       │
│       ├── controller
│       │   └── ProductController.java
│       │
│       ├── entity
│       │   └── Product.java
│       │
│       ├── repository
│       │   └── ProductRepository.java
│       │
│       ├── service
│       │   └── ProductService.java
│       │
│       └── SpringBootThymleafApplication.java
│
├── src/main/resources
│   ├── static
│   ├── templates
│   │   ├── reg.html
│   │   ├── display.html
│   │   └── edit.html
│   │
│   └── application.properties
│
├── src/test
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Application Workflow

1. The user accesses the application through the web browser.
2. Spring MVC receives the incoming HTTP request.
3. The Controller communicates with the Service layer.
4. The Service layer performs business operations using the Repository.
5. Spring Data JPA communicates with the MySQL database.
6. Thymeleaf renders the resulting data on the web pages.

## CRUD Operations

| Operation | HTTP Method | Endpoint | Description |
|---|---|---|---|
| Register Product | GET | `/reg` | Opens the product registration form |
| Save Product | POST | `/save` | Saves a new product |
| View Products | GET | `/find` | Displays all products |
| Edit Product | GET | `/edit/{id}` | Opens the edit form |
| Update Product | POST | `/update` | Updates product details |
| Delete Product | GET | `/delete/{id}` | Deletes a product |

## Database Structure

**Database:** `product`

**Table:** `product`

| Column | Data Type | Description |
|---|---|---|
| id | Integer | Primary key with auto-generated value |
| name | String / VARCHAR | Product name |
| price | Integer | Product price |

The database table is managed through Hibernate using the JPA entity configuration.

## Screenshots

Add your actual application screenshots here after running the project.

### 1. Product Registration Page

![Product Registration](screenshots/product-registration.png)

### 2. Product List Page

![Product List](screenshots/product-list.png)

### 3. Edit Product Page

![Edit Product](screenshots/edit-product.png)

## Getting Started

Follow these instructions to run the project locally.

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 21
- MySQL Server
- Eclipse IDE or IntelliJ IDEA
- Maven (or use the included Maven Wrapper)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/SpringBoot_Thymleaf.git
```

### 2. Open the Project

Import the cloned project into Eclipse or IntelliJ IDEA as an existing Maven project.


### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE product;
```

### Configure Application Properties

The project uses Spring Boot profiles to manage local database configuration securely.

1. Open `src/main/resources/`.
2. Copy `application-local.example.properties`.
3. Rename the copied file to `application-local.properties`.
4. Update the database URL, username, and password with your own MySQL credentials.

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/product?createDatabaseIfNotExist=true
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

The `application-local.properties` file is excluded from GitHub to prevent sensitive credentials from being uploaded.

The main `application.properties` file activates the local profile and contains common application configurations.


### 4. Build the Project

Using Maven Wrapper:

**Windows:**

```bash
mvnw.cmd clean install
```

**Linux / macOS:**

```bash
./mvnw clean install
```

### 5. Run the Application

Run the main class:

`SpringBootThymleafApplication.java`

Alternatively:

```bash
mvnw.cmd spring-boot:run
```

### 6. Access the Application

Open your browser and navigate to:

```text
http://localhost:8082/reg
```

You can now add, view, edit, and delete products.

## Future Enhancements

- Add product validation and exception handling.
- Implement user authentication and authorization.
- Improve the UI using Bootstrap 5.
- Add product search and filtering.
- Implement pagination and sorting.
- Add REST API support.
- Add automated unit and integration tests.

## Learning Outcomes

Through this project, I gained practical experience with:

- Developing web applications using Spring Boot.
- Understanding the MVC architecture.
- Implementing CRUD operations using Spring Data JPA.
- Integrating Java applications with MySQL.
- Working with Thymeleaf templates.
- Understanding the Controller, Service, Repository, and Entity layers.
- Handling HTTP requests and form submissions.

## Author

**Chethan Krishna**

- GitHub: [github.com/chethankrishna12](https://github.com/chethankrishna12)
- LinkedIn: [linkedin.com/in/chethan-krishna12](https://linkedin.com/in/chethan-krishna12)

---

If you found this project useful, feel free to explore the repository and share your feedback.

**Developed as part of my Java Full Stack Development learning journey.**