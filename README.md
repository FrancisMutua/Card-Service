# 💳 Card Service - Banking Platform Microservice

The **Card Service** is part of a microservices-based banking platform. It manages customer payment cards and supports secure operations including CRUD, filtering, and masking of sensitive card data.

---

## 📌 Features

- Create, Read, Update, Delete (CRUD) card records
- Filter by alias, type (PHYSICAL/VIRTUAL), or PAN
- Masked display of PAN and CVV with optional unmasking
- Only one card of each type allowed per account
- UUID-based card IDs
- Enum-based card type
- Built with pagination support

---

## ⚙️ Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

---

## 📁 Project Structure

```text
src/main/java/com/bank/card/
├── controller/
│   └── CardController.java
├── entity/
│   └── Card.java
├── repo/
│   └── CardRepository.java
