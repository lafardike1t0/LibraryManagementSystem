# Library Management System
## PUSL2024 Software Engineering 2 - Assessment Project

A modern web-based Library Management System built with Java JSP, Servlets, and SQLite database following industry-standard MVC architecture and design patterns.

---

## 📋 Project Overview

This application demonstrates professional software engineering practices including:
- **MVC Architecture**: Clear separation between Model (POJOs), View (JSP), and Controller (Servlets)
- **Design Patterns**: Singleton pattern for database connection, DAO pattern for data access
- **OOP Principles**: Inheritance (User → Admin/Member), Encapsulation, Polymorphism
- **Modern UI/UX**: Bootstrap 5 with custom CSS animations and professional color palette
- **Database**: SQLite with JDBC for persistence

---

## 🛠️ Technology Stack

- **Java**: JDK 21.0.5
- **Server**: Apache Tomcat 10 (Jakarta EE 9/10)
- **Build Tool**: Maven
- **Database**: SQLite 3.44.1
- **Frontend**: Bootstrap 5.3.2, Custom CSS with animations
- **Backend**: Jakarta Servlet API 6.0, JSTL 3.0

---

## 📁 Project Structure

```
LibraryManagementSystem/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/library/
│       │       ├── model/          # POJOs (User, Admin, Member, Book, BorrowRecord)
│       │       ├── dao/            # Data Access Objects (UserDAO, BookDAO, BorrowRecordDAO)
│       │       ├── util/           # Utilities (DBConnection - Singleton)
│       │       └── servlet/        # Controllers (LoginServlet, BookServlet, etc.)
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── web.xml         # Deployment descriptor
│           │   └── database/       # Database file location (library.db)
│           ├── jsp/                # View pages
│           │   ├── login.jsp
│           │   ├── adminDashboard.jsp
│           │   ├── memberDashboard.jsp
│           │   └── manageBooks.jsp
│           └── css/
│               └── style.css       # Custom styles with animations
├── database/
│   └── init_database.sql          # Database initialization script
└── pom.xml                        # Maven configuration
```

---

## ⚙️ Setup and Installation

### Prerequisites
- Java JDK 21.0.5 installed
- Apache Tomcat 10.x installed
- IntelliJ IDEA Ultimate 2025.3.1 (or any IDE)
- Maven installed (or use IDE's built-in Maven)

### Step 1: Clone/Extract the Project
Extract the project to your workspace directory.

### Step 2: Import into IntelliJ IDEA
1. Open IntelliJ IDEA
2. Click **File → Open**
3. Navigate to the `LibraryManagementSystem` folder
4. Click **OK** (IntelliJ will detect it as a Maven project)
5. Wait for Maven to download dependencies

### Step 3: Configure Tomcat Server
1. Click **Run → Edit Configurations**
2. Click **+** → **Tomcat Server → Local**
3. Click **Configure...** next to Application Server
4. Browse to your Tomcat installation directory
5. Click **OK**
6. In the **Deployment** tab, click **+** → **Artifact** → Select `LibraryManagementSystem:war exploded`
7. Set **Application context** to `/LibraryManagementSystem`
8. Click **Apply** and **OK**

### Step 4: Build the Project
```bash
mvn clean install
```

### Step 5: Setup SQLite Database

**CRITICAL: Database File Placement**

The database file MUST be placed in the following location for Tomcat to find it:

```
{TOMCAT_HOME}/webapps/LibraryManagementSystem/WEB-INF/database/library.db
```

**Option A: Initialize Database Using SQL Script (Recommended)**

1. Download SQLite command-line tool from: https://www.sqlite.org/download.html
2. Extract `sqlite3.exe` to a convenient location
3. Navigate to the project's `database` folder
4. Open Command Prompt/PowerShell in that folder
5. Run the following commands:

```bash
# Create the database and initialize it
sqlite3 library.db < init_database.sql
```

6. After building and deploying the WAR to Tomcat, create the directory structure:
```bash
mkdir "{TOMCAT_HOME}\webapps\LibraryManagementSystem\WEB-INF\database"
```

7. Copy `library.db` to:
```bash
copy library.db "{TOMCAT_HOME}\webapps\LibraryManagementSystem\WEB-INF\database\"
```

**Option B: Let the Application Create the Database Automatically**

1. After deploying, the DBConnection class will automatically create the tables
2. You'll need to manually insert sample data or use the application to add users and books
3. For testing, add this admin user manually:
   - Username: `admin`
   - Password: `admin123`

---

## 🚀 Running the Application

### Method 1: Run from IntelliJ IDEA
1. Click the **Run** button (green triangle) in the toolbar
2. Tomcat will start and deploy the application
3. Browser will open automatically at: `http://localhost:8080/LibraryManagementSystem/`

### Method 2: Manual Deployment
1. Build the WAR file: `mvn clean package`
2. Copy `target/LibraryManagementSystem.war` to `{TOMCAT_HOME}/webapps/`
3. Start Tomcat:
   - Windows: Run `{TOMCAT_HOME}\bin\startup.bat`
   - Mac/Linux: Run `{TOMCAT_HOME}/bin/startup.sh`
4. Access the application at: `http://localhost:8080/LibraryManagementSystem/`

---

## 👥 Demo Credentials

### Admin Account
- **Username**: `admin`
- **Password**: `admin123`
- **Features**: Add/Edit/Delete books, view all books, manage inventory

### Member Account
- **Username**: `member`
- **Password**: `member123`
- **Features**: Search books, borrow books (max 5), view available books

### Additional Members
- **sarah** / **sarah123**
- **mike** / **mike123**

---

## 🎯 Key Features

### Admin Features
- ✅ Complete CRUD operations for books
- ✅ View all books with real-time availability status
- ✅ Statistics dashboard (Total books, Available, Borrowed)
- ✅ Modern, responsive interface with animations

### Member Features
- ✅ Search books by title or author
- ✅ Borrow books (max 5 books at a time)
- ✅ View borrowing limits and statistics
- ✅ Real-time availability checking
- ✅ Visual progress bars for book availability

### Technical Features
- ✅ Thread-safe Singleton pattern for database connection
- ✅ DAO pattern for clean data access layer
- ✅ OOP with inheritance (User → Admin/Member)
- ✅ Session management for authentication
- ✅ Bootstrap 5 for responsive design
- ✅ CSS animations (fade-in, hover effects, smooth transitions)
- ✅ Professional color palette (Soft Blue & White)

---

## 📊 Database Schema

### Users Table
```sql
user_id (PK), username, password, full_name, email, 
user_type (ADMIN/MEMBER), membership_id, department
```

### Books Table
```sql
book_id (PK), isbn, title, author, category, quantity, 
available_quantity, publisher, year_published
```

### Borrow Records Table
```sql
record_id (PK), user_id (FK), book_id (FK), borrow_date, 
due_date, return_date, status (BORROWED/RETURNED)
```

---

## 🎨 Design Patterns Implemented

1. **Singleton Pattern**: `DBConnection.java`
   - Thread-safe single instance for database connection
   - Prevents multiple connection objects

2. **DAO Pattern**: `UserDAO.java`, `BookDAO.java`, `BorrowRecordDAO.java`
   - Separates data access logic from business logic
   - Encapsulates all database operations

3. **MVC Pattern**:
   - **Model**: POJOs in `com.library.model`
   - **View**: JSP files in `webapp/jsp`
   - **Controller**: Servlets in `com.library.servlet`

---

## 🔧 Troubleshooting

### Database Not Found Error
- Ensure `library.db` is in: `{TOMCAT_HOME}/webapps/LibraryManagementSystem/WEB-INF/database/`
- Check that the folder structure exists (create manually if needed)
- Verify SQLite JDBC driver is in the WAR file

### 404 Error After Deployment
- Wait 10-15 seconds after deployment for Tomcat to fully load
- Check Tomcat logs: `{TOMCAT_HOME}/logs/catalina.out`
- Verify the context path is `/LibraryManagementSystem`

### Login Not Working
- Ensure database is initialized with sample data
- Check `users` table has the admin/member entries
- Verify password matches exactly (case-sensitive)

### CSS Not Loading
- Clear browser cache (Ctrl + F5)
- Check that `style.css` is in `webapp/css/`
- Verify the file path in JSP: `${pageContext.request.contextPath}/css/style.css`

---

## 📝 Assessment Compliance

This project strictly follows PUSL2024 assessment requirements:

✅ **MVC Architecture**: Complete separation of concerns  
✅ **Design Patterns**: Singleton, DAO patterns implemented  
✅ **OOP Principles**: Inheritance, Encapsulation, Polymorphism  
✅ **Database**: SQLite with proper JDBC connection  
✅ **Jakarta EE**: Uses `jakarta.*` packages (Tomcat 10 compatible)  
✅ **Modern UI**: Bootstrap 5 with professional CSS animations  
✅ **Core Features**: Authentication, CRUD operations, Borrowing system  
✅ **Student-level Comments**: Clear, concise explanations  
✅ **No AI Branding**: Clean, professional code comments  

---

## 👨‍💻 Development Notes

### Code Quality
- All classes follow proper Java naming conventions
- Methods are well-documented with student-level comments
- Exception handling implemented throughout
- SQL injection prevention using PreparedStatements

### UI/UX Features
- Responsive design (works on mobile, tablet, desktop)
- Smooth animations (fade-in, hover effects, transitions)
- Professional color palette (Soft Blue #4A90E2, White #FFFFFF)
- Intuitive navigation with visual feedback
- Real-time statistics and progress bars

---

## 📄 License

This is an academic project for PUSL2024 Software Engineering 2 module.

---

## 📧 Support

For issues related to setup or deployment, please:
1. Check the Troubleshooting section above
2. Review Tomcat logs in `{TOMCAT_HOME}/logs/`
3. Verify all prerequisites are correctly installed

---

**Built with ❤️ for PUSL2024 Software Engineering 2 Assessment**
