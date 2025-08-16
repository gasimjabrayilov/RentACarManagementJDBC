# Car Rental Management (JDBC + PostgreSQL)

A clean, layered **console** application for managing a small car rental business using **Java (JDBC)** and **PostgreSQL**.  
It demonstrates separation of concerns with DAO/Service/UI layers, DTOs, and defensive database design.

## ✨ Key Features
- Manage **Cars**, **Customers**, and **Rentals**
- Business rules:
    - Exactly **one active rental per car**
    - Car lifecycle via `status`: `ACTIVE`, `MAINTENANCE`, `RETIRED`
    - Customer soft-delete via `is_active`
- Helpful **reports**: cars currently rented, returns due today, etc.
- Portable console UI and service layer ready for a future REST API

## 🧱 Architecture
```
src/
  Main.java
  config/
    DBConfig.java
    DatabaseConnectionConfig.java
  dao/
    BusinessDao.java
    CarDao.java
    CustomerDao.java
    RentalDao.java
  dto/
    CurrentlyUsedCarDto.java
    CustomerReturnToday.java
  enums/
    CarStatus.java
  model/
    Car.java
    Customer.java
    Rental.java
  service/
    BusinessService.java
    CarService.java
    CustomerService.java
    RentalService.java
  ui/
    CarConsoleUI.java
    CustomerConsoleUI.java
    RentalConsoleUI.java
  util/
    Printer.java
```

**Layers**
- **config/**: database configuration and connection factory
- **dao/**: CRUD and query logic (pure JDBC)
- **service/**: business logic and validations
- **dto/**: read models for console/report outputs
- **ui/**: console flows (create, list, rent, return, etc.)
- **util/**: helpers (e.g., pretty printing)

## 🗄️ Database
- Database schema is in [`schema.sql`](src/schema.sql). Run it once on a new database.
- Highlights:
    - `car(model_year)` validated with a sensible range
    - `rental` has `chk_dates` constraint and **one-active-rental-per-car** enforced via a **partial unique index** on `(car_id) WHERE return_date IS NULL`
    - Useful partial indexes for due/return date queries

> Why a partial unique index? It guarantees you can have multiple historical rentals per car, but **only one row with `return_date IS NULL`** at a time—perfect for “one active rental” without triggers.

## 📦 Tech Stack
- Java 17+
- PostgreSQL 14+
- JDBC (no ORM)
- (Development) IntelliJ IDEA; driver: `postgresql-42.7.7.jar`

## 🚀 Quick Start

### 1) Prerequisites
- Install Java 17+ and PostgreSQL 14+
- Download PostgreSQL JDBC driver (`postgresql-42.7.7.jar`) and add it to your IDE/Run configuration classpath

### 2) Create database & user
```sql
-- in psql
CREATE DATABASE carrental;
CREATE USER carrental_user WITH PASSWORD 'strong_password';
GRANT ALL PRIVILEGES ON DATABASE carrental TO carrental_user;
```

### 3) Apply schema
```bash
psql -d carrental -U carrental_user -f schema.sql
```

### 4) Configure DB connection
Set your DB credentials in the config class:

- `src/config/DBConfig.java` (constants)
- or `src/config/DatabaseConnectionConfig.java` (connection factory)

Example fields to review: host, port, db name, username, password.

### 5) Run the app

**In IntelliJ IDEA**
1. Open the project folder.
2. Ensure the PostgreSQL driver JAR is added to the project dependencies.
3. Run `Main`.

**From command line** (example for Linux/macOS):
```bash
# From project root (where src/ lives)
javac -cp .:postgresql-42.7.7.jar $(find src -name "*.java") -d out
java  -cp out:postgresql-42.7.7.jar Main
```
(Use `;` instead of `:` on Windows.)

## 🎮 Console Flows (examples)
- **Cars**
    - Add new car, list cars, change status
- **Customers**
    - Register customer, list customers
- **Rentals**
    - Create rental (validates availability)
    - Return car (sets `return_date` and frees the car)
    - Reports: rentals due today / active rentals

## ✅ Business Rules Enforced
- A car cannot have two rentals with `return_date IS NULL`
- `start_date <= due_date`
- `license_plate` unique
- Customer age range check (16–120)

## 🧪 Testing Ideas (next steps)
- Use JUnit + Testcontainers (or a local test DB) for DAO/Service tests
- Seed data scripts for repeatable scenarios
- Add a `Flyway` migration baseline if you move to Maven/Gradle

## 🗂️ Project Structure
The project currently includes compiled classes under `out/` and IntelliJ metadata under `.idea/`. Source code is under `src/` (see tree above).

## 🛣️ Roadmap
- Switch to **Maven/Gradle** and add Flyway migrations
- Replace console UI with a **REST API (Spring Boot)** and a simple web UI
- Add **role-based operations** and basic auth
- Add **pagination** and **filters** for large datasets

## 🤝 Contributing
1. Fork the repo & create your branch: `git checkout -b feature/amazing`
2. Commit changes: `git commit -m "feat: add amazing thing"`
3. Push: `git push origin feature/amazing`
4. Open a PR

## 📄 License
MIT

---

**Author**: Gasim Jabrayilov
**Contact**: gasims.jabrayilov@gmail.com