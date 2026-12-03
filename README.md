# Inventory-Management-System (IMS)
The Inventory Management System (IMS) is a web-based application designed to help businesses organize and manage inventory records. Users will be able to add, view, update, and delete inventory items, monitor stock levels, and identify items that need restocking. The application will also include user authentication, role-based permissions, and inventory reports. It will be developed using Java, Spring Boot, Thymeleaf, Bootstrap, MySQL, and Spring Data JPA.

# 1. Clone the GitHub Repository

- Clone the inventory-management-system repository from GitHub.
- Open the project in IntelliJ IDEA.
- Make sure Java Development Kit (JDK) 21 is installed.
- Navigate to File → Project Structure → Project and select Java 21 as the Project SDK.
- Locate the inventory-app folder containing the pom.xml file.
- If necessary, right-click pom.xml and select Add as Maven Project.
- Reload Maven and allow the required dependencies to download.

## 2. Set Up the MySQL Database

Each team member must configure their local MySQL database before running the application.

Either of the following database environments can be used:

- WAMPServer with MySQL and phpMyAdmin.
- Standalone MySQL Community Server.

### Database Configuration

- Make sure MySQL is running on port 3306.
- Open phpMyAdmin, MySQL Workbench, or MySQL Command Line Client.
- Create an empty database named `inventorydb`.

```sql
CREATE DATABASE IF NOT EXISTS inventorydb;
```

- Do not manually create any tables.

The application is configured to automatically create and update database tables using Hibernate. This is enabled in the application.properties file:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Each team member manages their own local database.

# 3. Configure Database Credentials

Each team member must configure their own MySQL credentials in IntelliJ.

- Open the project in IntelliJ IDEA.

- Navigate to Run → Edit Configurations.

![img.png](img.png)

- Select the InventoryAppApplication configuration.

- Find the Environment variables section.(May need to go to modify options to find setting)

- Add the following variables: Add the environment variables shown below. Replace "USERNAME" and "PW" with your own MySQL account username and password.
  ![img_2.png](img_2.png)
- Click "OK"


## 4. Application Login

The application uses Spring Security to provide user authentication, logout functionality, and role-based authorization.

### Demonstration Accounts

| Role | Username | Password |
|---|---|---|
| Inventory Manager | manager | Manager123! |
| Stockroom Employee | employee | Employee123! |
| Upper Management | management | Management123! |

These credentials are used to access the Inventory Management System and are separate from the MySQL database credentials.

The demonstration accounts are intended for local classroom development and testing only. They should not be used in a production environment.

### Role-Based Permissions

| Functionality | Manager | Employee | Management |
|---|---|---|---|
| View Inventory | Yes | Yes | Yes |
| Add Inventory | Yes | Yes | No |
| Update Inventory | Yes | Yes | No |
| Delete Inventory | Yes | No | No |
| View Inventory Reports | Yes | No | Yes |
| Print Reports | Yes | No | Yes |
| Logout | Yes | Yes | Yes |

Unauthorized users are prevented from accessing restricted application features. 
## 5. Run the Application

- Make sure MySQL Community Server or WAMPServer's MySQL service is running.
- Make sure the inventorydb database has been created.
- Verify that the DB_USERNAME and DB_PASSWORD environment variables have been configured.
- Run InventoryAppApplication.java in IntelliJ IDEA.
- Verify that the Spring Boot application starts successfully.
- Open http://localhost:8080/ in your web browser.
- Log in using one of the demonstration accounts listed above.

Once logged in, users will be redirected to the Inventory Management System. Available features will depend on the user's assigned role.

**Note:** Each team member has their own local database. Database structures are generated from the project's entity classes, but individual database records are not shared between team members.

## 6. Application Features

### Inventory Management

- View existing inventory records.
- Add new inventory items.
- Update existing inventory items.
- Delete inventory items with a confirmation prompt.
- Monitor inventory quantities and stock statuses.
- Display color-coded inventory status indicators.

### Authentication and Authorization

- Spring Security login and logout functionality.
- Role-based access for managers, employees, and upper management.
- Protected application pages.
- Restrictions on unauthorized actions.
- Display of the currently logged-in user and assigned role.

### Inventory Reports

- Display the total number of inventory records.
- Calculate total inventory quantities.
- Identify in-stock, low-stock, and out-of-stock items.
- Identify items that require reordering.
- Print inventory reports or save them as PDF files.

### User Interface

- Bootstrap-styled inventory tables and forms.
- Custom CSS styling.
- Consistent application appearance and navigation.
- Dynamic content displayed using Thymeleaf.

### Database Persistence

- MySQL database integration.
- Spring Data JPA repository.
- Automatic database table creation using Hibernate.
- Persistent inventory records across application sessions.


## 7. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 21 |
| Backend | Spring Boot 4.1.2 |
| Frontend | Thymeleaf, Bootstrap 4, HTML, CSS |
| Database | MySQL |
| Persistence | Spring Data JPA and Hibernate |
| Authentication and Authorization | Spring Security |
| Development Environment | IntelliJ IDEA |
| Dependency Management | Maven |
| Local Database Environment | MySQL Community Server or WAMPServer |
| Database Administration | MySQL Workbench, phpMyAdmin, or MySQL Command Line Client |
| Version Control | Git and GitHub |

## 8. Application Architecture

The Inventory Management System follows a layered application architecture to separate the application's presentation, business logic, and database responsibilities.

| Layer | Responsibility |
|---|---|
| Presentation | Thymeleaf, Bootstrap, HTML, and CSS provide the user interface. |
| Controller | Handles incoming web requests and returns the appropriate application pages. |
| Service | Handles application logic and communicates with the repository. |
| Repository | Uses Spring Data JPA to communicate with the MySQL database. |
| Entity | Defines the inventory data model and its database mappings. |
| Security | Manages authentication, authorization, and protected application access. |

The application follows the general request flow:

Browser → Controller → Service → Repository → MySQL Database