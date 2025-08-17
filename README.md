# Expense Tracker API – Personal Finance Management

A simple **backend REST API** for tracking personal expenses, built with **Spring Boot**, **Hibernate (JPA)**, and **MySQL**. This project allows users to add, view, update, and delete their expenses with category, amount, and date fields.

---

## Features

- **CRUD operations** for expenses
    - Create a new expense
    - Read all expenses or by ID
    - Update an existing expense
    - Delete an expense
- **Layered MVC architecture** (Controller → Service → Repository)
- **Database integration** using Hibernate JPA and MySQL
- **Tested with Postman** to validate API endpoints
- Ready to extend for authentication, filtering, and reporting

---

## Tech Stack

- **Backend:** Java, Spring Boot
- **Database:** MySQL
- **ORM:** Hibernate (JPA)
- **Testing:** Postman
- **Build Tool:** Maven



---
## Getting Started

### Prerequisites

- Java 21
- Maven
- MySQL
- IDE like IntelliJ IDEA or Eclipse
- Postman (for testing API)

### Setup

1. **Clone the repository:**
```bash
git clone https://github.com/Rahul-Kulkarni14/Expense_Tracker.git
```
Create a MySQL database:
```bash

CREATE DATABASE expense_tracker;
```
Configure database connection:
```bash
Copy src/main/resources/application.properties.example to application.properties
```
Fill in your MySQL credentials and database name

Run the application:

```bash
mvn spring-boot:run
```
API Endpoints
```bash
Method	Endpoint	Description
GET	/api/expenses	List all expenses
POST	/api/expenses	Add a new expense
GET	/api/expenses/{id}	Get expense by ID
PUT	/api/expenses/{id}	Update an expense
DELETE	/api/expenses/{id}	Delete an expense
```
Example Expense JSON
```bash
{
  "category": "Food",
  "amount": 500.0,
  "date": "2025-08-17"
}
```
Notes
The application.properties file is ignored in Git for security. Use the .example file as a template.

This is a simple backend project suitable for learning Spring Boot, REST API design, and database integration.
