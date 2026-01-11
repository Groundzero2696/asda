# CAT201 Project Report — ThriftStore E-Commerce

## 1. Objective
Construct an e-commerce website using a web server and Java, with user-friendly GUI for user and administrator.

## 2. Team Members & Roles
- Project Manager: <name>
- Member 2: <module>
- Member 3: <module>
- Member 4 (if any): <module>

## 3. System Overview
### 3.1 Main Modules
**User (Customer)**
- Browse products (search + category filter)
- Product details
- Cart (add/update/remove)
- Checkout -> create order
- View order history

**Administrator**
- Dashboard (stats, recent orders)
- Product CRUD
- Order status updates
- User role/activation management

### 3.2 Technology Stack
- Java 11, Servlets + JSP (no frameworks)
- SQLite via JDBC
- HTML/CSS/JavaScript (AJAX, form validation)

## 4. Screenshots
Insert screenshots for:
- Home, Shop, Product Detail, Cart, Checkout, Orders
- Admin Dashboard, Products, Product Form, Orders, Users

## 5. Member Contributions
| Member | Module | Evidence (Git commits / screenshots) |
|---|---|---|
| ... | ... | ... |

## 6. How to Run
1. `mvn clean package`
2. Deploy WAR to Tomcat 9
3. Open `http://localhost:8080/thriftstore/`

## 7. References
- SQLite JDBC driver
- JSTL
- Gson
