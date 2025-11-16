# Restaurant Order Management System (RAAMS)

A full-stack restaurant order management and kitchen operations system built with **Spring Boot** backend and **React** frontend. This system manages dining orders, menu items, table reservations, and kitchen workflows.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Tech Stack](#tech-stack)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Backend Setup](#backend-setup)
- [Frontend Setup](#frontend-setup)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Frontend Components](#frontend-components)

---

## Project Overview

The Restaurant Order Management System (RAAMS) is designed to streamline restaurant operations by providing:

- **Order Management**: Create, update, view, and manage dining orders
- **Table Management**: Track table occupancy and availability
- **Menu Management**: Manage menu items with categories and pricing
- **Kitchen Operations**: Kitchen Order Tickets (KOT) and item status tracking
- **Table Reservations**: Reserve tables for specific date/time slots
- **Tax Calculations**: Automatic SGST, CGST, and service tax computation

---


## 🛠️ Technology Stack

### Backend
- Apache PDFBox (PDF generation)
- Hibernate Validator
- Lombok
- **Framework**: Spring Boot 3.1.5 with Spring Web, Data JPA, Validation
- **Database**: PostgreSQL
- **ORM**: Hibernate with JPA
- **Build Tool**: Maven
- **API Documentation**: Swagger/OpenAPI
- **Logging**: SLF4J with Logback
- **Java Version**: 17+

### Frontend
- **Framework**: React 18+
- **State Management**: React Hooks (useState, useEffect)
- **HTTP Client**: Axios
- **Routing**: React Router v6
- **Styling**: CSS3
- **Build Tool**: Vite or Create React App

---

## Features

### Backend Features
- ✅ Create, read, update, delete orders
- ✅ Manage order items with quantity and pricing
- ✅ Track order status (NEW, KOT_GENERATED, IN_PROGRESS, READY, COMPLETED, CANCELLED)
- ✅ Track item status (RECEIVED, PREPARING, READY)
- ✅ Table occupancy management
- ✅ Automatic KOT generation
- ✅ Tax calculation (SGST 9%, CGST 9%, Service Tax configurable)
- ✅ Menu item management with categories
- ✅ Table reservation system with availability checks
- ✅ Comprehensive REST APIs with Swagger documentation
- ✅ Exception handling and validation
- ✅ CORS support for frontend integration
- ✅ Logging for debugging and monitoring

### Frontend Features
- ✅ Create new orders with multi-step form
- ✅ Add, remove, and update items in orders
- ✅ Edit existing orders
- ✅ View order details and bill breakdown
- ✅ Search and filter orders by status
- ✅ Table reservation interface
- ✅ Responsive UI design
- ✅ Real-time status updates
- ✅ Error handling and user feedback

---

## Prerequisites

### System Requirements
- **Java**: JDK 17 or higher
- **Node.js**: 16+ and npm/yarn
- **PostgreSQL**: 12+ with admin access
- **Git**: For version control
- **IDE**: IntelliJ IDEA or VS Code
- **RAM**: 4GB minimum
- **Disk Space**: 2GB for development

### Tools Required
- Maven (for backend build)
- Postman (for API testing - optional)
- DBeaver or pgAdmin (for database management - optional)

---

## Backend Setup

### 1. Clone Repository

```bash
git clone <repository-url>
cd restaurant-order-service
```

### 2. Database Setup

Create PostgreSQL database:

```sql
CREATE DATABASE restaurant_order_db;
CREATE USER restaurant_user WITH PASSWORD 'your_secure_password';
GRANT ALL PRIVILEGES ON DATABASE restaurant_order_db TO restaurant_user;
```

### 3. Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/restaurant_order_db
spring.datasource.username=restaurant_user
spring.datasource.password=your_secure_password
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
spring.application.name=restaurant-order-service
```

### 4. Build Backend

```bash
mvn clean install
```

### 5. Run Backend

```bash
mvn spring-boot:run
```

Server will start at `http://localhost:8080`

Swagger UI available at: `http://localhost:8080/swagger-ui.html`

---

## Frontend Setup

### 1. Navigate to Frontend Directory

```bash
cd frontend  # or restaurant-ui directory
```

### 2. Install Dependencies

```bash
npm install
```

### 3. Configure API Endpoint

Edit `src/services/api.js`:

```javascript
import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080/api/v1',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  },
});

export default api;
```

### 4. Run Frontend

```bash
npm start
```

Frontend will open at `http://localhost:3000`

---

## Project Structure

### Backend Structure

```
src/main/
├── java/com/restaurant/orderservice/
│   ├── controller/
│   │   ├── OrderController.java
│   │   ├── TableController.java
│   │   └── TableReservationController.java
│   ├── service/
│   │   ├── OrderService.java
│   │   └── TableService.java
│   ├── entity/
│   │   ├── Order.java
│   │   ├── OrderItem.java
│   │   ├── MenuItem.java
│   │   ├── RestaurantTable.java
│   │   ├── TableReservation.java
│   │   └── RestaurantData.java
│   ├── dto/
│   │   ├── CreateOrderRequest.java
│   │   ├── OrderResponse.java
│   │   ├── OrderItemResponse.java
│   │   ├── CreateOrderItemRequest.java
│   │   ├── UpdateItemStatusRequest.java
│   │   ├── AddTableRequest.java
│   │   └── TableReservationRequest.java
│   ├── enums/
│   │   ├── OrderStatus.java
│   │   └── OrderItemStatus.java
│   ├── repository/
│   │   ├── OrderRepository.java
│   │   ├── OrderItemRepository.java
│   │   ├── MenuItemRepository.java
│   │   ├── RestaurantTableRepository.java
│   │   ├── TableReservationRepository.java
│   │   └── RestaurantDataRepository.java
│   ├── exception/
│   │   ├── OrderNotFoundException.java
│   │   ├── OrderItemNotFoundException.java
│   │   └── TableNotFoundException.java
│   └── OrderServiceApplication.java
└── resources/
    ├── application.properties
    └── db/migration/ (Flyway migrations)
```

### Frontend Structure

```
src/
├── components/
│   ├── CreateOrder.jsx
│   ├── EditOrder.jsx
│   ├── OrdersList.jsx
│   ├── OrderDetails.jsx
│   └── TableReservationForm.jsx
├── services/
│   └── api.js
├── pages/
│   ├── Home.jsx
│   └── Dashboard.jsx
├── App.jsx
├── index.js
└── styles/
    └── App.css
```

---

## Database Schema

### Orders Table
- `id` (PK, Long)
- `table_number` (Integer)
- `customer_id` (Long)
- `status` (Enum: NEW, KOT_GENERATED, IN_PROGRESS, READY, COMPLETED, CANCELLED)
- `total_amount` (Decimal)
- `items_total_amount` (Decimal)
- `sgst_amount` (Decimal)
- `cgst_amount` (Decimal)
- `service_tax_amount` (Decimal)
- `created_at` (Timestamp)
- `updated_at` (Timestamp)

### Order Items Table
- `id` (PK, Long)
- `order_id` (FK)
- `menu_item_id` (FK)
- `item_name` (String)
- `quantity` (Integer)
- `amount` (Decimal)
- `item_status` (Enum: RECEIVED, PREPARING, READY)

### Menu Items Table
- `id` (PK, Long)
- `name` (String)
- `category` (String)
- `price` (Decimal)
- `description` (Text)

### Restaurant Tables Table
- `id` (PK, Long)
- `table_number` (Integer)
- `capacity` (Integer)
- `occupied` (Boolean)

### Table Reservations Table
- `id` (PK, Long)
- `table_number` (Integer)
- `customer_id` (Long)
- `reservation_start` (DateTime)
- `reservation_end` (DateTime)
- `status` (String: BOOKED, CANCELLED, COMPLETED)

---

## Running the Application

### Option 1: Run Both Backend and Frontend Simultaneously

**Terminal 1 - Backend:**
```bash
cd restaurant-order-service
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
Backend will start on `http://localhost:8080`

### 4. Frontend Setup
Navigate to frontend directory:
```bash
cd frontend
npm install
npm start
```

Frontend will start on `http://localhost:3000`

## 🗂️ Project Structure

```
menuservice/
├── src/
│   ├── main/
│   │   ├── java/com/raams/menuservice/
│   │   │   ├── controller/      # REST API controllers
│   │   │   ├── service/         # Business logic
│   │   │   ├── repository/      # Data access layer
│   │   │   ├── entity/          # JPA entities
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   └── exception/       # Custom exceptions
│   │   └── resources/
│   │       └── application.yml  # Configuration
│   └── test/                    # Unit tests
├── frontend/
│   ├── src/
│   │   ├── components/          # React components
│   │   └── services/            # API services
│   └── package.json
├── pom.xml
└── README.md
```

## 🔌 API Endpoints

### Menu Items
- `GET /api/menu-items` - Get all menu items
- `GET /api/menu-items/{id}` - Get menu item by ID
- `POST /api/menu-items` - Create new menu item
- `PUT /api/menu-items/{id}` - Update menu item
- `DELETE /api/menu-items/{id}` - Delete menu item

### Orders
- `POST /api/orders` - Create new order
- `GET /api/orders/{id}` - Get order details
- `PUT /api/orders/{id}` - Update order status

### Billing
- `POST /api/billing/generate` - Generate bill and PDF receipt
- `GET /api/billing/download/{filename}` - Download PDF receipt
### Option 2: Build and Run as JAR

### Restaurant Data
- `GET /api/restaurant` - Get restaurant information
- `PUT /api/restaurant` - Update restaurant information

## 📄 Bill Generation

The system generates professional PDF receipts with:
- Restaurant information
- Order details with aligned columns
- Tax calculations (CGST, SGST, Service Charge)
- Payment mode (Cash, Card, Online)
- Receipt formatting with Courier font

## 🧪 Testing

Run backend tests:
**Backend:**
```bash
mvn test
mvn clean package
java -jar target/restaurant-order-service-1.0.0.jar
```

**Frontend:**
```bash
npm run build
npm install -g serve
serve -s build -l 3000
```

### Verify Both Services

- Backend Swagger: `http://localhost:8080/swagger-ui.html`
- Frontend UI: `http://localhost:3000`

---

## API Documentation

See [`API.md`](API.md) for detailed API endpoint documentation with:

- Request/Response examples
- Error handling
- Status codes
- Authentication (if applicable)
- Rate limiting (if applicable)

---

## Frontend Components

### CreateOrder Component

**Purpose**: Multi-step form to create new orders

**Steps**:
1. Select table and customer ID
2. Add menu items
3. Review order and confirm

**Usage**:
```jsx
<Route path="/create-order" element={<CreateOrder />} />
```

### EditOrder Component

**Purpose**: Edit existing orders including items

**Usage**:
```jsx
<Route path="/orders/:id/edit" element={<EditOrder />} />
```

### OrdersList Component

**Purpose**: View all orders with filtering and search

**Features**:
- Search by order ID or table number
- Filter by status (NEW, KOT_GENERATED, etc.)
- Navigate to order details or edit

**Usage**:
```jsx
<Route path="/orders" element={<OrdersList />} />
```

### TableReservationForm Component

**Purpose**: Create table reservations with availability checks

**Usage**:
```jsx
<Route path="/table-reservation" element={<TableReservationForm />} />
```

---

## Configuration Files

### Backend Configuration (application.properties)

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/restaurant_order_db
spring.datasource.username=restaurant_user
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update

# Server
server.port=8080
server.servlet.context-path=/api/v1

# Application
spring.application.name=restaurant-order-service
logging.level.root=INFO
logging.level.com.restaurant.orderservice=DEBUG
```

### Frontend Configuration (api.js)

```javascript
const api = axios.create({
  baseURL: 'http://localhost:8080/api/v1',
  timeout: 10000,
});
```

---

## Common Issues and Troubleshooting

### 1. Database Connection Error

**Problem**: `PSQLException: Connection to localhost:5432 refused`

**Solution**:
- Check PostgreSQL is running: `pg_isready -h localhost -p 5432`
- Verify credentials in `application.properties`
- Create database: `createdb restaurant_order_db`

### 2. CORS Error

**Problem**: `Access to XMLHttpRequest blocked by CORS policy`

**Solution**:
- Ensure backend has CORS configuration
- Add `@CrossOrigin` annotation to controllers
- Verify frontend baseURL matches backend port

### 3. Frontend Cannot Connect to Backend

**Problem**: Network requests fail with 404 or connection timeout

**Solution**:
- Verify backend is running on port 8080
- Check API baseURL in `src/services/api.js`
- Verify both are using same network interface

### 4. Database Tables Not Creating

**Problem**: Tables don't exist after running application

**Solution**:
- Check `spring.jpa.hibernate.ddl-auto=update` or `create`
- Run Flyway migrations manually
- Check logs for DDL errors

---

## Deployment

### Backend Deployment (Docker)

```dockerfile
FROM openjdk:17-slim
COPY target/restaurant-order-service.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:
```bash
docker build -t restaurant-order-service .
docker run -p 8080:8080 restaurant-order-service
```

### Frontend Deployment (Vercel/Netlify)

```bash
npm run build
# Deploy the 'build' directory to your hosting provider
```

---

## Contributing

1. Create a feature branch: `git checkout -b feature/amazing-feature`
2. Commit changes: `git commit -m 'Add amazing feature'`
3. Push to branch: `git push origin feature/amazing-feature`
4. Open a Pull Request

---

## License

This project is licensed under the MIT License - see LICENSE file for details.

---

## Support

For issues, questions, or feedback:
- Open an issue on GitHub
- Contact: your-email@example.com
- Documentation: [API.md](API.md)

---

## Version History

- **v1.0.0** (Oct 2025): Initial release
  - Order management
  - Table management
  - Menu management
  - Table reservations
  - Kitchen operations

---

## Related Documentation

- [API Documentation](API.md)
- [Database Schema Documentation](DATABASE.md) (optional)
- [Development Guide](DEVELOPMENT.md) (optional)

## 👨‍💻 Author

**Govind**

## 🙏 Acknowledgments

- Spring Boot Documentation
- React Documentation
- Material-UI Team
- Apache PDFBox