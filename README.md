# Expense Tracker API

## Overview

A RESTful Expense Tracker API built using Java, Spring Boot, and MySQL to manage personal expenses, categorize transactions, and generate spending summaries. The API supports expense CRUD operations, category-wise filtering, monthly summaries, and dashboard-level financial insights.

## Features

- Add, view, update, and delete expenses
- Filter expenses by category
- Generate monthly expense summaries
- View total spending and category-wise reports
- MySQL database integration
- REST API tested using Postman

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/expenses` | Get all expenses |
| GET | `/api/expenses/{id}` | Get expense by ID |
| POST | `/api/expenses` | Add new expense |
| PUT | `/api/expenses/{id}` | Update expense |
| DELETE | `/api/expenses/{id}` | Delete expense |
| GET | `/api/expenses/category/{category}` | Filter by category |
| GET | `/api/expenses/summary/monthly?year=2026&month=6` | Monthly summary |
| GET | `/api/expenses/summary/dashboard` | Dashboard summary |

## Sample POST JSON

```json
{
  "title": "Internet Bill",
  "category": "Utilities",
  "amount": 899,
  "expenseDate": "2026-06-07",
  "paymentMode": "UPI",
  "notes": "Monthly broadband bill"
}
```

## Setup

Create database:

```sql
CREATE DATABASE expense_tracker_db;
```

Update MySQL password in:

```text
src/main/resources/application.properties
```

Run:

```bash
mvn spring-boot:run
```

Base URL:

```text
http://localhost:8080
```

## Screenshots

### Database Records
![Database](screenshots/database-table.jpg)

### Add Expense API
![Add Expense](screenshots/postman-add-expense.jpg)

### Get Expenses API
![Get Expenses](screenshots/postman-get-expenses.jpg)