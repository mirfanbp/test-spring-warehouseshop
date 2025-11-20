
# Warehouse Shop
A RESTful API for a simple shop warehouse management system using Spring Boot.


## Project Requirements / Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Spring Validation
- Lombok
- PostgreSQL
- Hibernate ORM
- Maven 3.9.x
- Springdoc OpenAPI (Swagger)


## Core Requirements
- Items: The shop sells items that need to be tracked
- Variants: Items can have variants (e.g., different sizes, colors)
- Pricing: Each item/variant has a price
- Stock: Track inventory levels for items and their variants



## Run Locally
Clone the project

```bash
  git clone https://github.com/mirfanbp/test-spring-warehouseshop.git
```

Go to the project directory
```bash
  cd test-spring-warehouseshop
```

Configure Database
```bash
  CREATE DATABASE warehouse_shop
```

Update `application.yml`
```yml
    spring:
      datasource:
        username: postgres
        password: your_password
```

Run the Application
```bash
  mvn spring-boot:run
```

## System Architecture
```bash
  Controller → Service → Repository → Database
```
### Main Features

- Item Management
- Variant Management
- Stock Management
- Order Management (Create, Cancel)

### Concurrency Handling
Stock operations are protected using pessimistic locking:
```java
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Stock s WHERE s.variant.id = :variantId")
    Optional<Stock> findForUpdate(Long variantId);
```
This ensures only one transaction modifies stock at a time → prevents overselling.

## Database Schema
### Items

| Field                 | Type      |
| --------------------- | --------- |
| id                    | bigint PK |
| name                  | varchar   |
| description           | varchar   |
| attributes_definition | jsonb     |
| created_at            | timestamp |
| updated_at            | timestamp |

### Variants
| Field      | Type              |
| ---------- | ----------------- |
| id         | bigint PK         |
| item_id    | bigint FK → items |
| name       | varchar           |
| sku        | varchar           |
| price      | numeric(10,2)     |
| attributes | jsonb             |
| created_at | timestamp         |
| updated_at | timestamp         |

### Stocks
| Field        | Type                 |
| ------------ | -------------------- |
| id           | bigint PK            |
| variant_id   | bigint FK → variants |
| qty          | bigint               |
| reserved_qty | bigint               |
| created_at   | timestamp            |
| updated_at   | timestamp            |

### Orders
| Field      | Type      |
| ---------- | --------- |
| id         | bigint PK |
| status     | varchar   |
| total      | numeric   |
| created_at | timestamp |
| updated_at | timestamp |

### Order Items
| Field      | Type      |
| ---------- | --------- |
| id         | bigint PK |
| order_id   | bigint FK |
| variant_id | bigint FK |
| qty        | bigint    |
| price      | numeric   |
| created_at | timestamp |
| updated_at | timestamp |


## API Documentation
### Swagger UI
```bash
    http://localhost:8080/swagger-ui/index.html?urls.primaryName=Variants
```
#### Swagger Screenshot
![App Screenshot](assets/screen-swagger.png)

### HTTP Test Scripts
```bash
  src/test/java/com/test/spring/warehouseshop/http
```
Contains positive and negative test cases for:
- Items
- Variants
- Stock
- Orders

## Authors

- Irfan Prakoso | [@mirfanbp](https://www.github.com/mirfanbp)

