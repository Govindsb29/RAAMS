# Restaurant Management System - Menu Service

A full-stack restaurant management application with menu management, order processing, billing, and table management features.

## 🚀 Features

### Backend (Spring Boot)
- **Menu Management**: CRUD operations for menu items with categories
- **Order Management**: Create, update, and track customer orders
- **Billing System**: Generate professional PDF receipts with tax calculations
- **Table Management**: Track table occupancy and assignments
- **Restaurant Data**: Manage restaurant information and settings

### Frontend (React)
- **Responsive UI**: Built with Material-UI components
- **Menu Item Management**: Add, edit, and delete menu items
- **Restaurant Profile**: View and edit restaurant details
- **Order Tracking**: Real-time order status updates
- **Bill Generation**: Download PDF receipts

## 📋 Prerequisites

- **Java 17** or higher
- **Node.js 16+** and npm
- **PostgreSQL 14+**
- **Maven 3.8+**

## 🛠️ Technology Stack

### Backend
- Spring Boot 3.1.5
- Spring Data JPA
- PostgreSQL
- Apache PDFBox (PDF generation)
- Hibernate Validator
- Lombok

### Frontend
- React 18
- Material-UI (MUI)
- Axios
- React Router DOM

## 📦 Installation

### 1. Clone the repository
```bash
git clone <your-repo-url>
cd menuservice
```

### 2. Database Setup
Create a PostgreSQL database:
```sql
CREATE DATABASE restaurant_db;
CREATE USER restaurant_user WITH PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE restaurant_db TO restaurant_user;
```

### 3. Backend Setup
Navigate to the backend directory and update `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/restaurant_db
    username: restaurant_user
    password: your_password
```

Build and run:
```bash
mvn clean install
mvn spring-boot:run
```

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
```bash
mvn test
```

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Govind**

## 🙏 Acknowledgments

- Spring Boot Documentation
- React Documentation
- Material-UI Team
- Apache PDFBox
