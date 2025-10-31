# Restaurant Order Management System - API Documentation

Complete REST API documentation for the Restaurant Order Management System (RAAMS).

**Base URL**: `http://localhost:8080/api/v1`

**API Version**: 1.0

---

## Table of Contents

- [Authentication](#authentication)
- [Order Management APIs](#order-management-apis)
- [Table Management APIs](#table-management-apis)
- [Table Reservation APIs](#table-reservation-apis)
- [Menu Management APIs](#menu-management-apis)
- [Error Handling](#error-handling)
- [Status Codes](#status-codes)
- [Example Workflows](#example-workflows)

---

## Authentication

Currently, the API does not require authentication. All endpoints are publicly accessible. In a production environment, implement JWT or OAuth2 authentication.

---

## Order Management APIs

### 1. Create Order

**Endpoint**: `POST /orders`

**Description**: Creates a new order for a table with specified menu items

**Request Body**:
```json
{
  "tableNumber": 5,
  "customerId": 123,
  "items": [
    {
      "menuItemId": 1,
      "quantity": 2
    },
    {
      "menuItemId": 3,
      "quantity": 1
    }
  ]
}
```

**Response** (201 Created):
```json
{
  "id": 101,
  "tableNumber": 5,
  "customerId": 123,
  "status": "KOT_GENERATED",
  "totalAmount": 850.00,
  "itemsTotalAmount": 500.00,
  "sgstAmount": 45.00,
  "cgstAmount": 45.00,
  "serviceTaxAmount": 50.00,
  "createdAt": "2025-10-31T10:30:00Z",
  "items": [
    {
      "id": 201,
      "itemName": "Butter Chicken",
      "quantity": 2,
      "amount": 180.00,
      "itemStatus": "RECEIVED"
    }
  ]
}
```

**Error Responses**:
- `400 Bad Request`: Invalid request data
- `404 Not Found`: Table not found
- `409 Conflict`: Table is already occupied

**cURL Example**:
```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "tableNumber": 5,
    "customerId": 123,
    "items": [
      {"menuItemId": 1, "quantity": 2}
    ]
  }'
```

---

### 2. Get Order by ID

**Endpoint**: `GET /orders/{orderId}`

**Description**: Retrieves complete order details with all items

**Path Parameters**:
- `orderId` (Long): The order ID

**Response** (200 OK):
```json
{
  "id": 101,
  "tableNumber": 5,
  "customerId": 123,
  "status": "IN_PROGRESS",
  "totalAmount": 850.00,
  "itemsTotalAmount": 500.00,
  "sgstAmount": 45.00,
  "cgstAmount": 45.00,
  "serviceTaxAmount": 50.00,
  "createdAt": "2025-10-31T10:30:00Z",
  "items": [
    {
      "id": 201,
      "itemName": "Butter Chicken",
      "quantity": 2,
      "amount": 180.00,
      "itemStatus": "PREPARING"
    }
  ]
}
```

**Error Responses**:
- `404 Not Found`: Order not found

**cURL Example**:
```bash
curl -X GET http://localhost:8080/api/v1/orders/101 \
  -H "Content-Type: application/json"
```

---

### 3. Get All Orders

**Endpoint**: `GET /orders`

**Description**: Retrieves all orders with optional status filter

**Query Parameters**:
- `status` (Optional, String): Filter by order status (NEW, KOT_GENERATED, IN_PROGRESS, READY, COMPLETED, CANCELLED)

**Response** (200 OK):
```json
[
  {
    "id": 101,
    "tableNumber": 5,
    "status": "IN_PROGRESS",
    "totalAmount": 850.00,
    "customerId": 123,
    "createdAt": "2025-10-31T10:30:00Z",
    "items": [...]
  },
  {
    "id": 102,
    "tableNumber": 8,
    "status": "READY",
    "totalAmount": 1200.00,
    "customerId": 0,
    "createdAt": "2025-10-31T10:45:00Z",
    "items": [...]
  }
]
```

**cURL Examples**:
```bash
# Get all orders
curl -X GET http://localhost:8080/api/v1/orders

# Get orders by status
curl -X GET "http://localhost:8080/api/v1/orders?status=IN_PROGRESS"
```

---

### 4. Update Order Item Status

**Endpoint**: `PUT /orders/{orderId}/items/{itemId}/status`

**Description**: Updates status of a specific item in order (used by kitchen staff)

**Path Parameters**:
- `orderId` (Long): The order ID
- `itemId` (Long): The order item ID

**Query Parameters**:
- `status` (String, required): New status (RECEIVED, PREPARING, READY)

**Response** (200 OK):
```json
{
  "id": 101,
  "tableNumber": 5,
  "status": "READY",
  "totalAmount": 850.00,
  "items": [
    {
      "id": 201,
      "itemName": "Butter Chicken",
      "quantity": 2,
      "itemStatus": "READY"
    }
  ]
}
```

**Error Responses**:
- `404 Not Found`: Order or item not found
- `400 Bad Request`: Invalid status

**cURL Example**:
```bash
curl -X PUT "http://localhost:8080/api/v1/orders/101/items/201/status?status=READY" \
  -H "Content-Type: application/json"
```

---

### 5. Update Order (Add/Remove/Update Items)

**Endpoint**: `PUT /orders/{orderId}`

**Description**: Update entire order including adding, removing, or updating items

**Path Parameters**:
- `orderId` (Long): The order ID

**Request Body**:
```json
{
  "tableNumber": 5,
  "customerId": 123,
  "items": [
    {
      "id": 201,
      "menuItemId": 1,
      "quantity": 3
    },
    {
      "menuItemId": 2,
      "quantity": 1
    }
  ]
}
```

**Response** (200 OK):
```json
{
  "id": 101,
  "tableNumber": 5,
  "customerId": 123,
  "status": "IN_PROGRESS",
  "totalAmount": 950.00,
  "itemsTotalAmount": 600.00,
  "items": [...]
}
```

**cURL Example**:
```bash
curl -X PUT http://localhost:8080/api/v1/orders/101 \
  -H "Content-Type: application/json" \
  -d '{
    "tableNumber": 5,
    "customerId": 123,
    "items": [
      {"id": 201, "menuItemId": 1, "quantity": 3}
    ]
  }'
```

---

## Table Management APIs

### 1. Add Table

**Endpoint**: `POST /tables`

**Description**: Add a new table to the restaurant

**Request Body**:
```json
{
  "tableNumber": 10,
  "capacity": 4
}
```

**Response** (201 Created):
```json
{
  "id": 5,
  "tableNumber": 10,
  "capacity": 4,
  "occupied": false
}
```

**cURL Example**:
```bash
curl -X POST http://localhost:8080/api/v1/tables \
  -H "Content-Type: application/json" \
  -d '{
    "tableNumber": 10,
    "capacity": 4
  }'
```

---

### 2. Get Table Status

**Endpoint**: `GET /tables/{tableNumber}`

**Description**: Check if a table is occupied

**Path Parameters**:
- `tableNumber` (Integer): Table number

**Response** (200 OK):
```json
{
  "id": 1,
  "tableNumber": 5,
  "capacity": 4,
  "occupied": true
}
```

**cURL Example**:
```bash
curl -X GET http://localhost:8080/api/v1/tables/5
```

---

### 3. Mark Table as Occupied

**Endpoint**: `PUT /tables/{tableNumber}/occupy`

**Description**: Mark table as occupied

**Path Parameters**:
- `tableNumber` (Integer): Table number

**Response** (200 OK):
```json
{
  "occupied": true
}
```

**cURL Example**:
```bash
curl -X PUT http://localhost:8080/api/v1/tables/5/occupy
```

---

### 4. Mark Table as Free

**Endpoint**: `PUT /tables/{tableNumber}/free`

**Description**: Mark table as free

**Path Parameters**:
- `tableNumber` (Integer): Table number

**Response** (200 OK):
```json
{
  "occupied": false
}
```

**cURL Example**:
```bash
curl -X PUT http://localhost:8080/api/v1/tables/5/free
```

---

## Table Reservation APIs

### 1. Create Table Reservation

**Endpoint**: `POST /reservations`

**Description**: Create a new table reservation with availability check

**Request Body**:
```json
{
  "tableNumber": 5,
  "customerId": 123,
  "reservationStart": "2025-10-31T19:00:00.000Z",
  "reservationEnd": "2025-10-31T21:00:00.000Z"
}
```

**Response** (200 OK):
```json
{
  "id": 1,
  "tableNumber": 5,
  "customerId": 123,
  "reservationStart": "2025-10-31T19:00:00.000Z",
  "reservationEnd": "2025-10-31T21:00:00.000Z",
  "status": "BOOKED"
}
```

**Error Responses**:
- `400 Bad Request`: Table already reserved for that time slot
- `404 Not Found`: Table not found

**cURL Example**:
```bash
curl -X POST http://localhost:8080/api/v1/reservations \
  -H "Content-Type: application/json" \
  -d '{
    "tableNumber": 5,
    "customerId": 123,
    "reservationStart": "2025-10-31T19:00:00.000Z",
    "reservationEnd": "2025-10-31T21:00:00.000Z"
  }'
```

---

### 2. Get All Reservations

**Endpoint**: `GET /reservations`

**Description**: Get all table reservations

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "tableNumber": 5,
    "customerId": 123,
    "reservationStart": "2025-10-31T19:00:00.000Z",
    "reservationEnd": "2025-10-31T21:00:00.000Z",
    "status": "BOOKED"
  }
]
```

**cURL Example**:
```bash
curl -X GET http://localhost:8080/api/v1/reservations
```

---

### 3. Cancel Reservation

**Endpoint**: `DELETE /reservations/{reservationId}`

**Description**: Cancel an existing reservation

**Path Parameters**:
- `reservationId` (Long): The reservation ID

**Response** (204 No Content):
```
(Empty response body)
```

**cURL Example**:
```bash
curl -X DELETE http://localhost:8080/api/v1/reservations/1
```

---

## Menu Management APIs

### 1. Get All Menu Items

**Endpoint**: `GET /menu`

**Description**: Get all available menu items

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "name": "Butter Chicken",
    "category": "Mains",
    "price": 180.00,
    "description": "Creamy butter chicken"
  },
  {
    "id": 2,
    "name": "Tandoori Chicken",
    "category": "Mains",
    "price": 200.00,
    "description": "Spiced tandoori chicken"
  }
]
```

**cURL Example**:
```bash
curl -X GET http://localhost:8080/api/v1/menu
```

---

## Error Handling

### Error Response Format

All errors follow this standard format:

```json
{
  "error": "Error Type",
  "message": "Detailed error message",
  "timestamp": "2025-10-31T10:30:00Z",
  "status": 400
}
```

### Common Error Messages

| Error | Status | Message |
|-------|--------|---------|
| Order Not Found | 404 | Order with ID {id} not found |
| Table Not Found | 404 | Table {tableNumber} not found |
| Table Occupied | 409 | Table {tableNumber} is already occupied |
| Invalid Request | 400 | Invalid request data |
| Reservation Conflict | 400 | Table is already reserved for the requested time slot |
| Internal Server Error | 500 | An unexpected error occurred |

---

## Status Codes

| Code | Meaning | Use Case |
|------|---------|----------|
| 200 | OK | Successful GET, PUT request |
| 201 | Created | Successful POST request |
| 204 | No Content | Successful DELETE request |
| 400 | Bad Request | Invalid request parameters or body |
| 404 | Not Found | Resource doesn't exist |
| 409 | Conflict | Resource state conflict (e.g., table occupied) |
| 500 | Internal Server Error | Server error |

---

## Order Status Values

| Status | Description |
|--------|-------------|
| NEW | Order just created |
| KOT_GENERATED | Kitchen Order Ticket generated |
| IN_PROGRESS | Items are being prepared |
| READY | All items ready for serving |
| COMPLETED | Order completed and paid |
| CANCELLED | Order cancelled |

---

## Order Item Status Values

| Status | Description |
|--------|-------------|
| RECEIVED | Item received by kitchen |
| PREPARING | Item is being prepared |
| READY | Item is ready |

---

## Example Workflows

### Workflow 1: Complete Order Process

**1. Create Order**
```bash
POST /orders
{
  "tableNumber": 5,
  "customerId": 123,
  "items": [
    {"menuItemId": 1, "quantity": 2},
    {"menuItemId": 2, "quantity": 1}
  ]
}
```

**2. Check Order Status**
```bash
GET /orders/101
```

**3. Update Item Status (Kitchen)**
```bash
PUT /orders/101/items/201/status?status=PREPARING
PUT /orders/101/items/201/status?status=READY
```

**4. Get Updated Order**
```bash
GET /orders/101
```

---

### Workflow 2: Table Reservation Process

**1. Create Reservation**
```bash
POST /reservations
{
  "tableNumber": 5,
  "customerId": 123,
  "reservationStart": "2025-10-31T19:00:00Z",
  "reservationEnd": "2025-10-31T21:00:00Z"
}
```

**2. Check Reservation**
```bash
GET /reservations
```

**3. Cancel Reservation (if needed)**
```bash
DELETE /reservations/1
```

---

### Workflow 3: Edit Order

**1. Get Current Order**
```bash
GET /orders/101
```

**2. Update Order Items**
```bash
PUT /orders/101
{
  "tableNumber": 5,
  "customerId": 123,
  "items": [
    {"id": 201, "menuItemId": 1, "quantity": 3},
    {"menuItemId": 3, "quantity": 1}
  ]
}
```

---

## Frontend API Service Examples

### Using Axios in React

```javascript
import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080/api/v1',
  timeout: 10000,
});

// Create Order
export const createOrder = async (orderData) => {
  const response = await api.post('/orders', orderData);
  return response.data;
};

// Get Order by ID
export const getOrderById = async (orderId) => {
  const response = await api.get(`/orders/${orderId}`);
  return response.data;
};

// Get All Orders
export const getAllOrders = async () => {
  const response = await api.get('/orders');
  return response.data;
};

// Update Order Item Status
export const updateOrderItemStatus = async (orderId, itemId, status) => {
  const response = await api.put(
    `/orders/${orderId}/items/${itemId}/status?status=${status}`
  );
  return response.data;
};

// Update Order
export const updateOrder = async (orderId, updateData) => {
  const response = await api.put(`/orders/${orderId}`, updateData);
  return response.data;
};

// Get All Menu Items
export const getMenuItems = async () => {
  const response = await api.get('/menu');
  return response.data;
};

// Create Reservation
export const createReservation = async (reservationData) => {
  const response = await api.post('/reservations', reservationData);
  return response.data;
};

// Get All Reservations
export const listReservations = async () => {
  const response = await api.get('/reservations');
  return response.data;
};

// Cancel Reservation
export const cancelReservation = async (reservationId) => {
  const response = await api.delete(`/reservations/${reservationId}`);
  return response.data;
};
```

---

## Postman Collection

You can import a Postman collection to test all APIs. Create a collection with the following requests:

**Orders**
- POST /orders
- GET /orders
- GET /orders/{id}
- PUT /orders/{id}/items/{itemId}/status
- PUT /orders/{id}

**Tables**
- POST /tables
- GET /tables/{tableNumber}
- PUT /tables/{tableNumber}/occupy
- PUT /tables/{tableNumber}/free

**Reservations**
- POST /reservations
- GET /reservations
- DELETE /reservations/{id}

**Menu**
- GET /menu

---

## Rate Limiting

Currently, no rate limiting is implemented. In production, consider adding:
- Request rate limiting per IP
- Request rate limiting per user (if authentication added)
- Daily quota limits

---

## Pagination (Future Enhancement)

Future versions may include pagination support:

```bash
GET /orders?page=0&size=20&sort=createdAt,desc
```

---

## API Versioning

Current version: `v1`

Future versions will maintain backward compatibility or be accessible at:
- `/api/v2/orders`
- `/api/v3/reservations`

---

## Support & Documentation

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/v3/api-docs`
- **README**: See `README.md`

---

## Version History

- **v1.0** (Oct 2025): Initial API release
  - Order management
  - Table management
  - Table reservations
  - Menu management

---

## Last Updated

31 October 2025
