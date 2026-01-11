# ThriftStore E-Commerce (CAT201)

A Java (Servlet + JSP) e-commerce web application for an **online thrift store**, built **without web frameworks** (no Spring/Struts/GWT).  
Includes **user + administrator GUIs**, Java OOP backend processing, and vanilla **JavaScript** for interactive features.

## Quick Start (Windows / macOS / Linux)

### Prerequisites
- JDK 11+
- Apache Maven 3.8+
- Apache Tomcat 9.x (Servlet 4 / `javax.servlet.*`)

### Build
```bash
mvn clean package
```

This produces:
- `target/thriftstore.war`

### Deploy to Tomcat
1. Copy `target/thriftstore.war` to Tomcat `webapps/`
2. Start Tomcat
3. Open:
- `http://localhost:8080/thriftstore/`

### Default Accounts (seeded)
- Admin  
  - email: `admin@thrift.local`
  - password: `Admin123!`
- User  
  - email: `user@thrift.local`
  - password: `User123!`

## Features

### Customer (User) GUI
- Browse products (category + search)
- Product detail view
- Add to cart, update quantities (AJAX)
- Checkout (creates order)
- View order history

### Administrator GUI
- Dashboard (quick stats)
- Manage products (CRUD)
- Manage orders (update status)
- Manage users (set role, deactivate)

## Data Storage
Uses **SQLite** via JDBC. On first run, the app initializes:
- `WEB-INF/data/thriftstore.db`

Schema + seed scripts are in:
- `src/main/resources/db/schema.sql`
- `src/main/resources/db/seed.sql`

## Project Structure
- `com.thriftstore.model` – entities (OOP)
- `com.thriftstore.dao` – data access layer
- `com.thriftstore.service` – business logic
- `com.thriftstore.web` – servlets + filters
- `src/main/webapp/WEB-INF/jsp` – JSP views (user/admin)
- `src/main/webapp/assets` – CSS/JS

## Git Guidance (rubric)
Commit often, e.g.:
- `feat(cart): add ajax cart updates`
- `feat(admin): product CRUD`
- `fix(auth): session checks`
- `docs(report): add screenshots`

## Notes
- This project intentionally avoids web frameworks; it uses standard Java EE-style Servlets/JSP.
