# CoinPlus - Crypto News & Market Website

## Overview
Base project for a Crypto News and Coin Market website built with **Spring Boot 3**, **Thymeleaf**, **PostgreSQL**, and **Redis**. Designed with clean layered architecture, SEO optimization, and i18n support.

## Architecture
This project follows a standard Layered Architecture:

- **Controller Layer** (`com.crypto.controller`): Handles HTTP requests.
- **Service Layer** (`com.crypto.service`): Business logic.
- **Repository Layer** (`com.crypto.repository`): Database interactions (Spring Data JPA).
- **Entity Layer** (`com.crypto.entity`): DB models.
- **DTOs & Mappers** (`com.crypto.dto`, `com.crypto.mapper`): Data transfer and transformation.

## Key Features
1. **Real-time Coin Sync**: `CoinPriceSyncService` fetches data from CoinGecko every 30s.
2. **Caching**: Redis is used to cache Homepage, Top Coins, and Article details.
3. **Internalization (i18n)**: Supports English and Vietnamese (`/en`, `/vi` or `?lang=vi`).
4. **Security**: Role-based access (ADMIN, USER).
5. **SEO**: Dynamic Meta Tags, Slug generation.

## Prerequisites
- Java 17+
- Maven 3.x
- Docker & Docker Compose

## Getting Started

### 1. Start Infrastructure
Run PostgreSQL and Redis using Docker Compose:
```bash
docker-compose up -d
```

### 2. Run Application
```bash
mvn spring-boot:run
```
The application will start at `http://localhost:8080`.

### 3. Login
Default Admin credentials (created by Flyway migration):
- Username: `admin`
- Password: `admin123`

## Directory Structure
```
src/main/java/com/crypto
├── config       # Security, Web, Redis configs
├── controller   # MVC Controllers
├── service      # Business Logic
├── repository   # JPA Repositories
├── entity       # DB Entities
├── dto          # Data Transfer Objects
├── mapper       # MapStruct Mappers
├── security     # UserDetails Implementation
└── util         # Helpers (Slug, SEO)
```

## Database Schema
- **users**: Accounts and roles.
- **coins**: Static coin info (symbol, name).
- **coin_prices**: Real-time price data.
- **articles**: News articles (multilingual support via `article_translations`).
```
         +----------+       +----------------+
         | Articles |<----->| Translations   |
         +----------+       +----------------+
              ^
              |
         +----------+
         | Category |
         +----------+
```
