# 🚀 Craft Microservices: Customer & Order System

A **Spring Boot microservices monorepo** demonstrating:

- 🔍 Service Discovery with **Eureka**
- 🔗 Inter-service communication via **Load-Balanced RestTemplate**
- 💾 **MongoDB** persistence per service
- 🧩 Maven **multi-module (monorepo)** setup

---

## 🏗️ Project Structure

This repository is a **Maven monorepo** containing the following modules:



craft-microservices/
├── eureka-server # Service Registry (Port: 8761)
├── order-service # Order Management Service (Port: 8081)
└── customer-service # Customer Management & Orchestration (Port: 8080)


### Modules Overview

| Module            | Description                                           | Port |
|-------------------|-------------------------------------------------------|------|
| eureka-server     | Service discovery and registry                        | 8761 |
| order-service     | Manages product orders                                | 8081 |
| customer-service  | Manages customers and orchestrates order creation     | 8080 |

---

## 🛠️ Prerequisites

Ensure the following are installed and running:

- ☕ **Java 17+**
- 📦 **Maven 3.8+**
- 🍃 **MongoDB** (local)

```text
mongodb://localhost:27017

🚦 Startup Sequence

⚠️ Important: Services must be started in the following order to ensure proper registration with Eureka.

1️⃣ Start Eureka Server
cd eureka-server
mvn spring-boot:run


Verify Eureka Dashboard:

http://localhost:8761

2️⃣ Start Order Service
cd order-service
mvn spring-boot:run

3️⃣ Start Customer Service
cd customer-service
mvn spring-boot:run


✅ Both services should now appear under "Instances currently registered" in the Eureka dashboard.

💾 Database Configuration

Each microservice connects to its own MongoDB database.

Service	Database Name	Collection
Order Service	orders_database	orders
Customer Service	customer_db	customer
📡 API Endpoints & Testing
1️⃣ Create a Customer

POST

http://localhost:8080/api/customers


Request Body

{
  "name": "Hara Semay",
  "email": "hsy@craft.com"
}

2️⃣ Create an Order (Direct Call)

POST

http://localhost:8081/api/orders


Request Body

{
  "customerId": "PASTE_CUSTOMER_ID_HERE",
  "product": "Tablet",
  "amount": 10
}

3️⃣ Inter-Service Call: Create Order via Customer Service

This endpoint demonstrates service-to-service communication using
@LoadBalanced RestTemplate and the logical service name registered in Eureka.

POST

http://localhost:8080/api/customers/{customerId}/orders


Request Body

{
  "product": "Smart Phone",
  "amount": 45
}

🔗 Inter-Service Communication (Implementation Details)
Load-Balanced RestTemplate Bean
@Bean
@LoadBalanced
public RestTemplate restTemplate() {
    return new RestTemplate();
}

Internal Service Call
// Logic inside CustomerController
String url = "http://order-service/api/orders";
restTemplate.postForObject(url, orderRequest, OrderResponse.class);


✔️ order-service is resolved dynamically via Eureka Service Discovery.

🔍 Verification
Eureka

Check registered services:

http://localhost:8761


You should see:

CUSTOMER-SERVICE

ORDER-SERVICE

MongoDB

Use MongoDB Compass or shell:

use orders_database
db.orders.find()

use customer_db
db.customer.find()

✅ Summary

This project showcases:

Spring Boot microservices best practices

Eureka-based service discovery

Load-balanced inter-service communication

Clean separation of databases per service

Maven monorepo structure

Happy coding 🚀
