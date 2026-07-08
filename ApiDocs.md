# API Documentation

This document provides the API specifications for the `ProjectWebFrameworks` Backend application.

## Base Path
All endpoints are relative to the root URL (e.g., `http://localhost:8080`).

---

## 1. Authentication Endpoints

### 1.1 Staff Login
- **URL**: `/api/auth/staff/login`
- **Method**: `POST`
- **Request Body**: `LoginRequest` (JSON containing email and password)
- **Response**: `LoginResponse` (JSON containing token or user details)
- **Description**: Authenticates a staff user.

### 1.2 Client Login
- **URL**: `/api/auth/client/login`
- **Method**: `POST`
- **Request Body**: `LoginRequest` (JSON containing email and password)
- **Response**: `LoginResponse`
- **Description**: Authenticates a client user.

---

## 2. Client Management

### 2.1 Get All Clients
- **URL**: `/api/clients`
- **Method**: `GET`
- **Response**: `ApiResponse` (returns list of `ClientAccount` objects)
- **Description**: Retrieves a list of all registered clients.

### 2.2 Register Client
- **URL**: `/api/clients/register`
- **Method**: `POST`
- **Request Body**: `ClientAccount`
- **Response**: `ApiResponse`
- **Description**: Registers a new client account.

### 2.3 Update Client
- **URL**: `/api/clients/{id}`
- **Method**: `PUT`
- **Path Parameter**: `id` (Integer) - Client ID
- **Request Body**: `ClientAccount`
- **Response**: `ApiResponse`
- **Description**: Updates an existing client's details.

### 2.4 Delete Client
- **URL**: `/api/clients/{id}`
- **Method**: `DELETE`
- **Path Parameter**: `id` (Integer) - Client ID
- **Response**: `ApiResponse`
- **Description**: Deletes a client account.

---

## 3. Order Management

### 3.1 Get All Orders
- **URL**: `/api/orders`
- **Method**: `GET`
- **Response**: `ApiResponse` (returns list of `Order` objects)
- **Description**: Retrieves all orders in the system.

### 3.2 Get Orders by Client ID
- **URL**: `/api/orders/client/{clientId}`
- **Method**: `GET`
- **Path Parameter**: `clientId` (Integer)
- **Response**: `ApiResponse` (returns list of `Order` objects)
- **Description**: Retrieves all orders placed by a specific client.

### 3.3 Get Orders by Status
- **URL**: `/api/orders/status/{status}`
- **Method**: `GET`
- **Path Parameter**: `status` (String)
- **Response**: `ApiResponse` (returns list of `Order` objects)
- **Description**: Retrieves all orders matching a specific status.

### 3.4 Track Order
- **URL**: `/api/orders/track`
- **Method**: `GET`
- **Query Parameters**: 
  - `nama` (String) - Customer Name
  - `idpesanan` (Integer) - Order ID
- **Response**: `ApiResponse` (returns `Order` object if found)
- **Description**: Tracks an order using customer name and order ID.

### 3.5 Create Order
- **URL**: `/api/orders`
- **Method**: `POST`
- **Request Body**: `Order`
- **Response**: `ApiResponse`
- **Description**: Creates a new order.

### 3.6 Update Order
- **URL**: `/api/orders/{id}`
- **Method**: `PUT`
- **Path Parameter**: `id` (Integer) - Order ID
- **Request Body**: `Order`
- **Response**: `ApiResponse`
- **Description**: Updates an existing order.

### 3.7 Delete Order
- **URL**: `/api/orders/{id}`
- **Method**: `DELETE`
- **Path Parameter**: `id` (Integer) - Order ID
- **Response**: `ApiResponse`
- **Description**: Deletes an order.

---

## 4. Product Management

### 4.1 Get All Products
- **URL**: `/api/products`
- **Method**: `GET`
- **Response**: `ApiResponse` (returns list of `Product` objects)
- **Description**: Retrieves all available products.

### 4.2 Get Product by ID
- **URL**: `/api/products/{id}`
- **Method**: `GET`
- **Path Parameter**: `id` (Integer) - Product ID
- **Response**: `ApiResponse` (returns `Product` object)
- **Description**: Retrieves details of a specific product.

### 4.3 Create Product
- **URL**: `/api/products`
- **Method**: `POST`
- **Request Body**: `Product`
- **Response**: `ApiResponse`
- **Description**: Adds a new product.

### 4.4 Update Product
- **URL**: `/api/products/{id}`
- **Method**: `PUT`
- **Path Parameter**: `id` (Integer) - Product ID
- **Request Body**: `Product`
- **Response**: `ApiResponse`
- **Description**: Updates an existing product's details.

### 4.5 Delete Product
- **URL**: `/api/products/{id}`
- **Method**: `DELETE`
- **Path Parameter**: `id` (Integer) - Product ID
- **Response**: `ApiResponse`
- **Description**: Deletes a product.

---

## 5. Staff Management

### 5.1 Get All Staff
- **URL**: `/api/staff`
- **Method**: `GET`
- **Response**: `ApiResponse` (returns list of `StaffAccount` objects)
- **Description**: Retrieves all staff members.

### 5.2 Create Staff
- **URL**: `/api/staff`
- **Method**: `POST`
- **Request Body**: `StaffAccount`
- **Response**: `ApiResponse`
- **Description**: Creates a new staff account.

### 5.3 Update Staff
- **URL**: `/api/staff/{id}`
- **Method**: `PUT`
- **Path Parameter**: `id` (Integer) - Staff ID
- **Request Body**: `StaffAccount`
- **Response**: `ApiResponse`
- **Description**: Updates an existing staff account.

### 5.4 Delete Staff
- **URL**: `/api/staff/{id}`
- **Method**: `DELETE`
- **Path Parameter**: `id` (Integer) - Staff ID
- **Response**: `ApiResponse`
- **Description**: Deletes a staff account.
