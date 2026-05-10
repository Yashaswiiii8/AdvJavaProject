# Advanced Java Project - Assignment 2

## Intrusion Detection Log System with Servlet/JSP and JDBC

This project extends the original Swing-based Intrusion Detection Log System to include web functionality using Servlets, JSP, and JDBC for database persistence.

### Features

- **Web Interface**: Access the system through a web browser
- **Database Storage**: Logs are stored in an H2 database using JDBC
- **CRUD Operations**: View, add, and filter intrusion logs
- **Navigation**: Clicking buttons navigates to different pages via Servlets

### Technologies Used

- **Servlets**: Handle HTTP requests and responses
- **JSP**: Server-side rendering of web pages
- **JDBC**: Database connectivity for data persistence
- **H2 Database**: Embedded database for data storage
- **Maven**: Build and dependency management

### Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/advjava/
│   │       ├── IntrusionLog.java          # Log data model
│   │       ├── IntrusionLogDAO.java       # Database access layer
│   │       ├── LogListServlet.java        # Displays log list
│   │       └── AddLogServlet.java         # Handles adding new logs
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml                    # Servlet configuration
│       ├── index.jsp                      # Home page
│       ├── logs.jsp                       # Logs list page
│       └── addLog.jsp                     # Add log form page
pom.xml                                    # Maven configuration
```

### Prerequisites

- Java 11 or higher
- Apache Maven 3.6+
- Servlet container (Tomcat 9+, Jetty, etc.)

### Setup Instructions

1. **Install Maven** (if not already installed):
   - Download from https://maven.apache.org/download.cgi
   - Add `bin` directory to PATH

2. **Build the project**:
   ```bash
   mvn clean compile
   ```

3. **Package the application**:
   ```bash
   mvn package
   ```
   This creates `target/advjava-web-1.0-SNAPSHOT.war`

4. **Deploy to Tomcat**:
   - Copy the WAR file to Tomcat's `webapps` directory
   - Start Tomcat server
   - Access the application at `http://localhost:8080/advjava-web-1.0-SNAPSHOT/`

### Database

The application uses H2 embedded database. The database file will be created automatically in the user's home directory (`~/intrusion_logs.mv.db`).

Sample data is automatically inserted on first run.

### Usage

- **Home Page**: Overview and navigation links
- **View Logs**: Display all logs with filtering capability
- **Add Log**: Form to add new intrusion logs to the database

### Assignment Requirements Met

- ✅ Servlet code for navigation between pages
- ✅ JDBC code for database insertion
- ✅ Web-based interface using JSP
- ✅ Database persistence for log data

### Original Swing Application

The original Swing-based GUI is preserved in `advjavaproject.java` for comparison.