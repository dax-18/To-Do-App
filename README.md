# Full Stack To-Do Application

A full-stack task management application built using **Java Spring Boot, React, and PostgreSQL**. This project demonstrates REST API development, database integration, CRUD operations, validation, and modern frontend development.

## 🚀 Project Overview

The To-Do Application allows users to manage their daily tasks through a simple and intuitive interface. It follows a layered backend architecture and communicates with the React frontend through RESTful APIs.

### Technology Stack

| Layer | Technology |
|---|---|
| Backend | Java, Spring Boot |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Frontend | React 18+ |
| Build Tool | Maven |
| HTTP Client | Axios |
| UI Framework | Material UI |
| API Testing | Postman |
| Version Control | Git & GitHub |

## ✨ Features

The application is being developed with the following features:

- Create new tasks with titles and descriptions.
- Assign priorities to tasks.
- Set optional task due dates.
- View all tasks, ordered by creation date.
- View individual tasks by ID.
- Update existing tasks.
- Delete tasks.
- Manage task statuses.
- Filter tasks by status.
- Validate user inputs.
- Handle API errors with meaningful responses.

## 📋 Task Status Workflow

Each task will have one of the following statuses:

- `PENDING`
- `IN_PROGRESS`
- `COMPLETED`

New tasks are automatically assigned the `PENDING` status.

## 🏗️ Project Architecture

The backend follows a layered architecture:

```text
Backend
│
├── Controller
│   └── Handles HTTP requests and responses
│
├── Service
│   └── Contains business logic
│
├── Repository
│   └── Handles database operations
│
├── Entity
│   └── Database entity mappings
│
├── DTO
│   └── Request and response objects
│
└── Exception
    └── Centralized error handling
```

The frontend and backend are maintained as separate applications within the same repository.

## ⚙️ Getting Started

### Prerequisites

Install the following before running the application:

- Java 21 (LTS recommended)
- IntelliJ IDEA
- PostgreSQL
- Maven (or use the included Maven Wrapper)
- Node.js and npm
- Git

### 1. Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

Navigate into the project directory:

```bash
cd todo-application
```

### 2. Configure PostgreSQL

Create a PostgreSQL database named:

```sql
CREATE DATABASE todo_db;
```

### 3. Configure Environment Variables

Configure your database credentials using environment variables.

```text
DB_PASSWORD=your_postgresql_password
```

The backend uses the following database configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/todo_db
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver
```

Never commit actual database passwords or other sensitive credentials to GitHub.

### 4. Run the Backend

Navigate to the backend directory:

```bash
cd backend
```

Run using the Maven Wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The backend will run at:

```text
http://localhost:8080
```

### 5. Run the Frontend

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend development URL will be displayed in the terminal.

## 🔗 REST API Endpoints

The following endpoints are planned for the application:

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/todos` | Create a task |
| GET | `/api/todos` | Retrieve all tasks |
| GET | `/api/todos/{id}` | Retrieve a task by ID |
| PUT | `/api/todos/{id}` | Update a task |
| DELETE | `/api/todos/{id}` | Delete a task |

Status filtering will be supported through a query parameter:

```text
GET /api/todos?status=PENDING
```

## 🧪 API Testing

Postman will be used to test the REST API endpoints, including:

- Successful CRUD operations.
- Invalid request validation.
- Non-existent task IDs.
- Task status filtering.
- Appropriate HTTP status codes and error responses.

The Postman collection will be maintained in the `docs` directory.

## 🌿 Version Control

Git and GitHub are used for version control and project collaboration.

The project follows a feature-branch workflow:

- `main` - Stable application code.
- `feature/backend-crud` - Backend CRUD functionality.
- `feature/frontend` - Frontend implementation.
- `feature/api-integration` - Frontend and backend integration.

Commit messages follow conventional prefixes such as:

```text
feat: add todo creation endpoint
fix: handle invalid todo identifiers
docs: update project documentation
```

## 📦 Project Deliverables

- GitHub repository containing backend and frontend.
- Project documentation (`README.md`).
- Exported Postman API collection.
- Screenshots of the main application screens.
- Short application demonstration.
- Project reflection and learning outcomes.

## 🔮 Future Enhancements

Potential improvements include:

- Pagination and sorting.
- Search tasks by title.
- Dedicated task status update endpoint.
- Swagger / OpenAPI documentation.
- Docker Compose integration.
- Database migrations using Flyway.
- Kanban board interface.
- JWT-based authentication.

## 📌 Project Status

**Currently in development.**

The initial development environment and PostgreSQL database connection have been configured. Backend and frontend implementation will proceed incrementally.

---

Developed as part of a Full Stack Development Internship Task.

**Technologies:** Java | Spring Boot | React | PostgreSQL
