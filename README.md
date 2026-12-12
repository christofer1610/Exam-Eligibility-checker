# 🏛️ TN Government Exam Eligibility Checker

A clean, high-performance, and responsive Java web application built using **Spring Boot 3.3**, **Embedded Undertow server**, **Thymeleaf**, **JDBC**, and **MySQL 8.0+**. 

This application allows job aspirants to enter their personal details (Date of Birth, Category, and Highest Educational Qualification) and instantly check their eligibility for Tamil Nadu government examinations such as TNPSC Group 4, TNPSC Group 2, TNUSRB Police Constable, etc.

---

## 📌 Technology Stack

- **Framework**: Spring Boot 3.3.4
- **Embedded Server**: Undertow 2.3.17 (High performance, non-blocking I/O)
- **Port**: `8080` (Default: `http://localhost:8080/`)
- **Templating Engine**: Thymeleaf (Preserving original UI design and styles)
- **Database**: MySQL 8.0+
- **Persistence**: Raw JDBC (`com.mysql.cj.jdbc.Driver`)
- **Build Tool**: Apache Maven
- **Styling**: Vanilla CSS3 (Tamil Nadu inspired blue & white color palette, responsive glassmorphism design)

---

## 🚀 Quick Start & How to Run

### Method 1: One-Click Run (Recommended)
Simply double-click or execute from the terminal:
```cmd
run.bat
```

### Method 2: Maven Command
```powershell
mvn spring-boot:run
```

Once started, open your browser and visit:
👉 **[http://localhost:8080/](http://localhost:8080/)**

---

## 📁 Project Structure

```
tn-exam-checker/
│
├── database.sql                 # SQL Script (Database, tables & sample exams)
├── pom.xml                      # Spring Boot + Undertow POM dependencies
├── run.bat                      # One-click launch script
├── README.md                    # Setup & Usage Guide
│
├── src/main/java/
│   ├── com/tngov/examchecker/
│   │   └── Application.java     # Spring Boot Main Class
│   ├── controller/
│   │   ├── HomeController.java          # Landing page (GET /)
│   │   ├── CheckEligibilityController.java # Eligibility check (GET & POST)
│   │   ├── ExamListController.java      # Public exam catalog
│   │   └── AdminController.java         # Protected admin console & CRUD operations
│   ├── model/
│   │   ├── Exam.java            # Exam JavaBean model
│   │   └── Admin.java           # Admin JavaBean model
│   ├── dao/
│   │   ├── ExamDAO.java         # JDBC CRUD operations for exams table
│   │   └── AdminDAO.java        # Authentication DAO for admin table
│   └── util/
│       ├── DBConnection.java    # MySQL JDBC Connection utility
│       └── EligibilityChecker.java # Core age & qualification evaluation engine
│
└── src/main/resources/
    ├── application.properties   # Server port (8080) & Thymeleaf config
    ├── static/
    │   └── css/
    │       └── style.css        # CSS stylesheet
    └── templates/
        ├── index.html           # Landing page
        ├── check-eligibility.html # Input form
        ├── result.html          # Eligibility evaluation result
        ├── exam-list.html       # Public exam catalog
        ├── admin-login.html     # Admin login
        └── admin-dashboard.html # Admin management console
```

---

## 🔐 Default Admin Credentials

- **Username**: `admin`
- **Password**: `admin123`
- **Admin URL**: `http://localhost:8080/admin/login`

---

## 🌐 Public 24/7 Cloud Deployment (Docker + GitHub)

This project is pre-configured for **Render**, **Railway**, or **Koyeb** using `Dockerfile`, `render.yaml`, dynamic `${PORT:8080}`, and automatic database schema + seed initialization on first startup.

### Option A: Deploy on Railway (App + Managed MySQL in One Place)
1. Push this project to a GitHub repository.
2. In [Railway](https://railway.app/), create a **New Project → Deploy from GitHub repo**.
3. Click **+ Create → Database → MySQL** in the same Railway project.
4. On your Java service, add a reference variable `MYSQL_URL = ${{MySQL.MYSQL_URL}}` (or link `MYSQLHOST`, `MYSQLPORT`, `MYSQLDATABASE`, `MYSQLUSER`, `MYSQLPASSWORD`).
5. Under **Settings → Networking**, click **Generate Domain** to get your public URL open to everyone.

### Option B: Deploy on Render + Cloud MySQL (Aiven / TiDB Cloud / Clever Cloud)
1. Create a free managed MySQL database (e.g., Aiven or TiDB Cloud) and note its JDBC URL, username, and password.
2. Push this project to GitHub, then in [Render](https://render.com/) choose **New + → Blueprint** (or **Web Service** using Docker).
3. Set the environment variables:
   - `DB_URL`: `jdbc:mysql://<host>:<port>/<database>?sslMode=REQUIRED&serverTimezone=UTC`
   - `DB_USER`: `<your-db-user>`
   - `DB_PASSWORD`: `<your-db-password>`
   - `ADMIN_USERNAME` / `ADMIN_PASSWORD`: optional custom admin login
4. Render will build the Docker image and give you a public `https://*.onrender.com` link. On first boot, `DatabaseInitializer` creates `exams` and `admins` and seeds all exams from `database.sql` automatically.
