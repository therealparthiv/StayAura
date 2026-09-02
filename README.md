# StayAura — Enterprise Accommodation Booking & Hospitality Platform

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen.svg)](https://github.com/therealparthiv/StayAura)
[![Java Version](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.0-green.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14%2B-blue.svg)](https://www.postgresql.org/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

**StayAura** is a state-of-the-art accommodation booking and property management platform built using **Java 21**, **Spring Boot 3.4.0**, and **PostgreSQL**. Designed with clean architecture, enterprise security, dynamic pricing algorithms, and real-time payment processing, StayAura provides an end-to-end backend solution for guests, hotel managers, and platform administrators.

---

## Table of Contents

- [Features](#-features)
- [Architecture & Design Patterns](#-architecture--design-patterns)
- [Tech Stack](#-tech-stack)
- [System Architecture Diagram](#-system-architecture-diagram)
- [Domain Model & Data Architecture](#-domain-model--data-architecture)
- [API Endpoint Reference](#-api-endpoint-reference)
- [Environment Configuration](#-environment-configuration)
- [Quickstart & Installation Guide](#-quickstart--installation-guide)
- [Swagger & API Documentation](#-swagger--api-documentation)
- [Project Directory Structure](#-project-directory-structure)
- [Development Workflow & Scripts](#-development-workflow--scripts)
- [Contributing & License](#-contributing--license)

---

## 🌟 Features

### 🔐 Authentication & Security
- **Stateless JWT Security**: Secure JSON Web Token authentication using `io.jsonwebtoken` with custom request filter interception.
- **Role-Based Access Control (RBAC)**: Fine-grained permissions across three core user roles: `GUEST`, `HOTEL_MANAGER`, and `ADMIN`.
- **BCrypt Password Hashing**: Enterprise-standard credential encryption for all user accounts.

### 🏨 Hotel & Inventory Management
- **Multi-Property Management**: Full CRUD operations for hotels, contact metadata, and room categories.
- **Real-Time Inventory Tracking**: Automated daily inventory locks, availability checks, and capacity management.
- **Flexible Room Pricing**: Default base pricing per room type with support for dynamic overrides.

### 📈 Dynamic Pricing Engine
- **Decorator Pattern Architecture**: Modular, extensible pricing pipeline layered over base room rates.
- **Surge Pricing Strategy**: Automatically adjusts pricing based on demand multipliers.
- **Occupancy-Based Pricing**: Dynamically scales price tiers according to current room occupancy percentages.
- **Urgency & Holiday Pricing**: Factor in lead-time urgency and holiday calendars.
- **Automated Cron Scheduler**: Scheduled background updates recalculating room price baselines (`PricingUpdateService`).

### 💳 Reservations & Payment Processing
- **Booking Lifecycle Engine**: Reservation state machine managing status transitions (`PENDING`, `CONFIRMED`, `CANCELLED`, `EXPIRED`).
- **Stripe Checkout Integration**: Seamless payment session generation via Stripe Java SDK (`v28.2.0`).
- **Stripe Webhook Processing**: Instant payment verification, payment status update, and inventory fulfillment via asynchronous webhooks.

---

## 🏗 Architecture & Design Patterns

### 1. Decorator Pattern for Dynamic Pricing
The pricing engine utilizes the **Decorator Pattern** (`PricingStrategy` interface wrapped by `BasePricingStrategy`, `SurgePricingStrategy`, `OccupancyPricingStrategy`, `UrgencyPricingStrategy`, and `HolidayPricingStrategy`). This allows pricing strategies to be chained dynamically at runtime without modifying core domain logic.

```
                  +-----------------------+
                  |    PricingStrategy    |  <<Interface>>
                  +-----------------------+
                              ^
                              |
           +------------------+------------------+
           |                                     |
+---------------------+               +-----------------------+
| BasePricingStrategy |               | Dynamic Decorators    |
+---------------------+               | (Surge/Occupancy/etc) |
                                      +-----------------------+
```

### 2. State Pattern for Reservations
Booking statuses transition through strict state validation rules to prevent double bookings, orphan locks, or invalid payment states.

### 3. Layered Spring Boot Architecture
Strict separation of concerns across presentation (`controller`), security (`security`), business logic (`service`), strategy (`strategy`), data access (`repository`), and domain (`entity`).

---

## 🛠 Tech Stack

| Layer | Technology | Details |
| :--- | :--- | :--- |
| **Language & Runtime** | Java 21 | OpenJDK / Temurin / Corretto LTS |
| **Framework** | Spring Boot 3.4.0 | Core, Web, Data JPA, Security |
| **Database** | PostgreSQL | Relational Storage & Spatial Queries |
| **ORM / Data Access** | Hibernate / Spring Data JPA | Entity mappings, custom queries, repository interfaces |
| **Security & Auth** | Spring Security 6 + JJWT | Stateless JWT filters, password encoders |
| **Payment Gateway** | Stripe Java SDK | Version 28.2.0 (Checkout Sessions & Webhooks) |
| **Object Mapper** | ModelMapper 3.2.2 | DTO to Entity bi-directional mapping |
| **API Docs** | SpringDoc OpenAPI | OpenApi 3.0 / Swagger UI v2.8.3 |
| **Utilities** | Project Lombok (v1.18.36) | Boilerplate reduction (Getters, Setters, Builders) |
| **Build Tool** | Apache Maven | Wrapper included (`./mvnw`) |

---

## 📊 System Architecture Diagram

```
+-----------------------------------------------------------------------------------+
|                               Client / Frontend                                   |
+-----------------------------------------------------------------------------------+
                                          |
                                          v  HTTP / REST Requests
+-----------------------------------------------------------------------------------+
|                           StayAura Spring Boot Backend                            |
|                                                                                   |
|  +-----------------------------------------------------------------------------+  |
|  |                            CORS & JWT Auth Filter                           |  |
|  +-----------------------------------------------------------------------------+  |
|                                         |                                         |
|  +-----------------------------------------------------------------------------+  |
|  |                            Controller Layer                                 |  |
|  |     (AuthController, HotelController, BookingController, WebhookController)   |  |
|  +-----------------------------------------------------------------------------+  |
|                                         |                                         |
|        +--------------------------------+--------------------------------+        |
|        |                                                                 |        |
|        v                                                                 v        |
|  +---------------------------+                         +-----------------------+  |
|  |      Service Layer        |                         | Dynamic Pricing Engine|  |
|  | (Hotel, Booking, User,    |                         |  - Surge Strategy     |  |
|  |  Inventory, Checkout)     |                         |  - Occupancy Strategy |  |
|  +---------------------------+                         |  - Urgency Strategy   |  |
|        |                                               +-----------------------+  |
|        |                                                         |                |
|        +--------------------------------+------------------------+                |
|                                         |                                         |
|                                         v                                         |
|  +-----------------------------------------------------------------------------+  |
|  |                           Spring Data JPA Repositories                      |  |
|  +-----------------------------------------------------------------------------+  |
+-----------------------------------------------------------------------------------+
                               |                         |
                               v                         v
                +------------------------------+  +-------------------------------+
                |     PostgreSQL Database      |  |     Stripe API & Webhooks     |
                |   (Hotels, Rooms, Bookings)  |  |  (Checkout & Payment Verification)|
                +------------------------------+  +-------------------------------+
```

---

## 🗄 Domain Model & Data Architecture

The primary domain entities and relationships within StayAura:

- **`User`**: Account identity with email, password hash, and set of `Role` authorities (`GUEST`, `HOTEL_MANAGER`, `ADMIN`).
- **`Guest`**: Profile metadata associated with a user or booking reservation.
- **`Hotel`**: Property information, address, rating, contact details (`HotelContactInfo`), and owner (`User`).
- **`Room`**: Room type configurations belonging to a hotel (capacity, base price, photos, amenities).
- **`Inventory`**: Daily room availability records tracking booked count, reserved count, base price, and dynamic surge factors.
- **`Booking`**: Reservation record connecting guest, hotel, room, stay dates, amount, `BookingStatus`, `PaymentStatus`, and Stripe session ID.
- **`HotelMinPrice`**: Pre-calculated minimum price cache per hotel for rapid search indexing.

---

## 🌐 API Endpoint Reference

All endpoints are prefixed with `/api/v1`.

### Authentication (`/api/v1/auth`)
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/auth/signup` | Public | Register a new user account |
| `POST` | `/auth/login` | Public | Authenticate user and receive JWT access token |

### Hotel Browsing & Search (`/api/v1/hotels`)
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/hotels/search` | Public | Search hotels by city, date range, and guest capacity |
| `GET` | `/hotels/{id}` | Public | Get detailed hotel information and available rooms |
| `GET` | `/hotels/{id}/info` | Public | Get hotel contact info and policies |

### Hotel Administration (`/api/v1/admin/hotels`)
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/admin/hotels` | `HOTEL_MANAGER`, `ADMIN` | Create a new hotel property |
| `PUT` | `/admin/hotels/{id}` | `HOTEL_MANAGER`, `ADMIN` | Update hotel property details |
| `DELETE` | `/admin/hotels/{id}` | `ADMIN` | Delete a hotel property |
| `GET` | `/admin/hotels/{id}/reports` | `HOTEL_MANAGER`, `ADMIN` | Generate booking and revenue reports |

### Room Administration (`/api/v1/admin/rooms`)
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/admin/hotels/{hotelId}/rooms` | `HOTEL_MANAGER`, `ADMIN` | Add a room category to hotel |
| `DELETE` | `/admin/rooms/{roomId}` | `HOTEL_MANAGER`, `ADMIN` | Remove a room category |

### Inventory Management (`/api/v1/admin/inventory`)
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/admin/inventory/rooms/{roomId}` | `HOTEL_MANAGER`, `ADMIN` | Fetch room inventory date range |
| `PATCH` | `/admin/inventory/rooms/{roomId}` | `HOTEL_MANAGER`, `ADMIN` | Update room inventory availability or price |

### Booking & Payments (`/api/v1/bookings`)
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/bookings/initiate` | `GUEST`, `ADMIN` | Initiate a room reservation |
| `POST` | `/bookings/{id}/add-guests` | `GUEST`, `ADMIN` | Add guest list to booking reservation |
| `POST` | `/bookings/{id}/payments` | `GUEST`, `ADMIN` | Initiate Stripe checkout session |
| `POST` | `/bookings/{id}/cancel` | `GUEST`, `ADMIN` | Cancel an active booking |
| `POST` | `/webhooks/stripe` | Public (Stripe Signature) | Stripe payment event webhook listener |

### User Profile (`/api/v1/users`)
| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/users/me` | Authenticated | Fetch current authenticated profile |
| `PATCH` | `/users/me` | Authenticated | Update user profile details |
| `GET` | `/users/me/bookings` | Authenticated | List all user bookings |

---

## ⚙️ Environment Configuration

Configuration properties are managed via environment variables with defaults set in `src/main/resources/application.properties`.

| Environment Variable | Default Value | Description |
| :--- | :--- | :--- |
| `DB_URL` | `jdbc:postgresql://localhost:5432/stayaura` | PostgreSQL JDBC connection URL |
| `DB_USERNAME` | `postgres` | Database username |
| `DB_PASSWORD` | `postgres` | Database password |
| `JWT_SECRET_KEY` | *(Set in `.env`)* | Secret signing key for JWT (256-bit min) |
| `FRONTEND_URL` | `http://localhost:8080` | Client application domain for CORS |
| `STRIPE_SECRET_KEY` | *(Set in `.env`)* | Stripe API secret key (`sk_test_...`) |
| `STRIPE_WEBHOOK_SECRET` | *(Set in `.env`)* | Stripe webhook signing secret (`whsec_...`) |

---

## 🚀 Quickstart & Installation Guide

### Prerequisites
1. **Java 21 JDK** installed (`java -version`).
2. **PostgreSQL 14+** running locally on port `5432`.
3. Apache Maven wrapper included (`./mvnw`).

### 1. Clone the Repository
```bash
git clone https://github.com/therealparthiv/StayAura.git
cd StayAura
```

### 2. Configure Environment Variables
Copy the template `.env.example` file:
```bash
cp .env.example .env
```
Update `.env` with your PostgreSQL credentials and Stripe API keys.

### 3. Create PostgreSQL Database
Create the target database in PostgreSQL:
```sql
CREATE DATABASE stayaura;
```

### 4. Build the Application
Compile the project and package the JAR binary:
```bash
./mvnw clean package -DskipTests
```

### 5. Run the Application
Start the Spring Boot backend server:
```bash
./mvnw spring-boot:run
```
The server will start at `http://localhost:8080/api/v1`.

---

## 📖 Swagger & API Documentation

StayAura features full interactive OpenAPI 3.0 specifications powered by SpringDoc.

Once the application is running, access Swagger UI in your browser:
- **Swagger UI Console**: [http://localhost:8080/api/v1/swagger-ui.html](http://localhost:8080/api/v1/swagger-ui.html)
- **OpenAPI JSON Spec**: `http://localhost:8080/api/v1/v3/api-docs`

---

## 📁 Project Directory Structure

```
StayAura/
├── .editorconfig
├── .env.example
├── .gitattributes
├── .gitignore
├── CHANGELOG.md
├── CONTRIBUTING.md
├── HELP.md
├── Makefile
├── README.md
├── pom.xml
├── scripts/
│   ├── build-all.sh
│   └── start-dev.sh
└── src/
    ├── main/
    │   ├── java/com/parthivprojects/stayaura/
    │   │   ├── StayAuraApplication.java
    │   │   ├── advice/          # Global Exception & Response Handling
    │   │   ├── config/          # Security, Cors, Mapper, Stripe Configs
    │   │   ├── controller/      # REST API Controllers
    │   │   ├── dto/             # Request & Response Data Transfer Objects
    │   │   ├── entity/          # JPA Domain Entities & Enums
    │   │   ├── exception/       # Custom Exception Classes
    │   │   ├── repository/     # Spring Data JPA Repositories
    │   │   ├── security/       # JWT Services & Web Security Chains
    │   │   ├── service/        # Business Logic Services
    │   │   ├── strategy/       # Dynamic Pricing Decorator Strategies
    │   │   └── util/           # Utility Classes & Helpers
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/parthivprojects/stayaura/
            └── StayAuraApplicationTests.java
```

---

## ⚡️ Development Workflow & Scripts

StayAura provides streamlined automation through `Makefile` and helper shell scripts:

```bash
# Display all Makefile command options
make help

# Run local development launcher (auto-checks .env and Java runtime)
make start-dev

# Execute complete build and test packaging
make build-all

# Execute unit and integration tests
make test

# Clean Maven target directory
make clean
```

---

## 🤝 Contributing & License

### Contributing
We welcome contributions to StayAura! Please read [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines on code formatting, branch rules, and pull request procedures.

### License
Maintained by **Parthiv Projects** ([@therealparthiv](https://github.com/therealparthiv)).
Licensed under the [MIT License](LICENSE).
