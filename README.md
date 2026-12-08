# Disha – Career Guidance Management System

Disha is a full-stack web application designed to help students explore career opportunities, understand career requirements, and receive recommendations based on their interests and skills.

## Features

- Student registration and login
- Student dashboard
- Student profile
- Explore career options
- Search careers by title or category
- View career descriptions and required skills
- Career assessment
- Career recommendations based on assessment results
- Admin dashboard

## Technologies Used

| Area | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript, Thymeleaf |
| Backend | Java, Spring Boot |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Build Tool | Maven |
| IDE | Visual Studio Code |

## Project Structure

```text
Disha/
├── src/
│   └── main/
│       ├── java/com/disha/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── model/
│       │   └── repository/
│       └── resources/
│           ├── static/css/
│           ├── templates/
│           └── application.properties
├── pom.xml
└── README.md
```

## Requirements

- Java 21 or later
- Maven
- MySQL Server
- Visual Studio Code or another Java IDE

## How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/dhanwatsamiksha-hub/Career-Guidance-Management-System.git
cd Career-Guidance-Management-System
```

### 2. Create the database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE disha_db;
```

### 3. Configure database credentials

Set these environment variables in PowerShell, replacing the password placeholder with your own local MySQL application-user password:

```powershell
$env:DB_USERNAME="disha_app"
$env:DB_PASSWORD="YOUR_LOCAL_DATABASE_PASSWORD"
```

Do not upload your actual database password to GitHub.

### 4. Run the application

```powershell
mvn spring-boot:run
```

### 5. Open the application

Visit:

```text
http://localhost:8080

## Application Screenshots

### Home Page
![Disha Home Page](screenshots/home.png)

### Login Page
![Login Page](screenshots/login.png)

### Student Profile
![Student Profile](screenshots/profile.png)

### Explore Careers
![Explore Careers](screenshots/careers.png)

### Career Assessment
![Career Assessment](screenshots/assessment.png)

### Career Assessment Results
![Career Assessment Results](screenshots/results.png)
```

## Learning Outcomes

Through this project, I gained practical experience in:

- Java and Spring Boot application development
- Connecting a Java application with MySQL
- Creating database entities and repositories using JPA
- Developing web pages using HTML, CSS and Thymeleaf
- Implementing registration, login and session-based workflows
- Building career search and assessment functionality

## Developer

**Samiksha Dhanwat**
B.Tech – Information Technology

GitHub: [dhanwatsamiksha-hub](https://github.com/dhanwatsamiksha-hub)

---

*Disha – Helping students explore career opportunities and make informed career decisions.*