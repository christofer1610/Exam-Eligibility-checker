# TN & Central Government Exam Eligibility Checker

A full-stack Java web application that helps aspirants check their eligibility across **230+ Tamil Nadu State and Central Government examinations** (TNPSC, TNUSRB, UPSC, SSC, RRB, IBPS/SBI, etc.) based on age, reservation category, educational qualification, domicile, and special criteria.

**Repository:** https://github.com/christofer1610/Exam-Eligibility-checker

---

## Key Features

- **Check My Eligibility (5-Step Wizard):** Evaluates a candidate's profile against all database exams and categorizes results into *Eligible*, *Possibly Eligible*, and *Not Eligible* with exact reasons.
- **Single Exam Check:** Instant eligibility verification against a specific target examination with category-wise age relaxation rules.
- **Browse All Exams:** Searchable, multi-filter exam catalog (keyword, qualification, candidate age, reservation category, Central/State, state, department, notification status).
- **Admin Management Console:** Session-protected dashboard to add, edit, and delete examination rules in MySQL.

---

## Technology Stack

- **Language:** Java 17+
- **Backend Framework:** Spring Boot 3.3.4 (Spring Web MVC)
- **Embedded Server:** Undertow 2.3.17
- **Frontend / Templating:** Thymeleaf, HTML5, CSS3, Vanilla JavaScript
- **Database & Persistence:** MySQL 8.0+ with Raw JDBC (`mysql-connector-j`)
- **Build & Containerization:** Apache Maven, Docker

---

## Important Project Files

| File / Folder | Purpose |
| :--- | :--- |
| `src/main/java/com/tngov/examchecker/Application.java` | Spring Boot entry point (starts embedded Undertow server) |
| `src/main/java/com/tngov/examchecker/DatabaseInitializer.java` | Auto-creates tables and seeds `database.sql` on empty databases |
| `src/main/java/controller/` | Web controllers (`HomeController`, `CheckEligibilityController`, `ComprehensiveEligibilityController`, `ExamListController`, `AdminController`, `CustomErrorController`) |
| `src/main/java/dao/` | JDBC data access (`ExamDAO`, `AdminDAO`) |
| `src/main/java/model/` | Domain models (`Exam`, `StudentProfile`, `ComprehensiveEligibilityResult`, `Admin`) |
| `src/main/java/util/` | Eligibility engines and DB utility (`EligibilityChecker`, `ComprehensiveEligibilityEngine`, `DBConnection`) |
| `src/main/resources/templates/` | Thymeleaf HTML views (`index.html`, `check-eligibility.html`, `check-my-eligibility.html`, `my-eligibility-result.html`, `exam-list.html`, `result.html`, `admin-login.html`, `admin-dashboard.html`) |
| `src/main/resources/static/css/style.css` | Application stylesheet |
| `src/main/resources/application.properties` | Port (`${PORT:8080}`) and Thymeleaf configuration |
| `database.sql` | MySQL schema and 230+ exam seed records |
| `pom.xml` | Maven dependencies and Spring Boot build configuration |
| `Dockerfile` | Container build for cloud deployment |

---

## How to Run

### Run Locally
1. Ensure **Java 17+**, **Maven**, and **MySQL 8.0+** are installed and MySQL is running.
2. Create a database (or import `database.sql`; `DatabaseInitializer` will also auto-create tables and seed data if the target database is empty).
3. Set database environment variables and start the application:
   ```powershell
   $env:DB_URL="jdbc:mysql://localhost:3306/<your-db-name>?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
   $env:DB_USER="<your-mysql-user>"
   $env:DB_PASSWORD="<your-mysql-password>"
   mvn spring-boot:run
   ```
4. Open `http://localhost:8080/` in your browser.

### Deploy to Cloud (Railway / Render)
1. Connect this GitHub repository using `Dockerfile`.
2. Attach a managed **MySQL** database and set `MYSQL_URL` (or `DB_URL`, `DB_USER`, `DB_PASSWORD`).
3. On first startup, `DatabaseInitializer` automatically creates the schema and seeds all exams from `database.sql`.

### Default Admin Login
- **URL:** `/admin/login`
- **Username:** `admin`
- **Password:** `admin123`
