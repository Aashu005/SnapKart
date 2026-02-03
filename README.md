# SnapKart – E-commerce Application

A **Spring Boot + MongoDB e-commerce application** to manage users, products, carts, and orders. Features include **CRUD for users and products**, **add/remove/clear products in cart**, **place and track orders**, **cart integration with orders**, **flexible total price calculation**, and **robust error handling**. The project uses **Lombok** for boilerplate reduction, **@Autowired** for dependency injection, and a **clean layered architecture** (controllers, services, repositories) suitable for **Spring Boot freshers** to learn REST API development and MongoDB integration efficiently.

---

## Features

- User Management: Register, Login, and View all users
- Product Management: Create, View, Delete products
- Cart Management: Add, Remove, View, Clear products
- Order Management: Place orders, Track orders
- Cart-Order Integration: Orders are placed using cart items
- Automatic total price calculation for cart and orders
- Robust error handling for invalid requests

---

## Technologies Used

- Java 17
- Spring Boot
- MongoDB
- Lombok (`@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`)
- Maven

---

---

## API Endpoints (Postman Ready)

### User
- `POST /users/register` – Register new user
- `POST /users/login` – Login user
- `GET /users` – List all users

### Product
- `POST /products` – Create product
- `GET /products` – List all products
- `GET /products/{id}` – Get product by ID
- `DELETE /products/{id}` – Delete product

### Cart
- `GET /cart/{userId}` – Get user cart
- `POST /cart/add?userId=&productId=` – Add product to cart
- `POST /cart/remove?userId=&productId=` – Remove product from cart
- `POST /cart/clear?userId=` – Clear cart

### Order
- `POST /orders` – Place order
- `GET /orders` – Get all orders

---

## Setup & Run

1. Clone the repository
```bash
git clone https://github.com/Aashu005/SnapKart.git

