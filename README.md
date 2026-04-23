# Card Vault API

A RESTful API built with Java and Spring Boot for managing a sports card collection.
This project serves as the backend companion to the
[Card Vault](https://github.com/MarkShumway/the-card-vault) React/TypeScript frontend.

## Tech Stack

- Java 17
- Spring Boot 4.0.5
- Spring Data JPA
- Hibernate
- H2 (in-memory database)
- Lombok
- Maven
- JUnit 5 / Mockito

## Getting Started

### Prerequisites

- Java 17+
- Maven

### Run the application

```bash
./mvnw spring-boot:run
```

The API will start on `http://localhost:8080`.

### Run the tests

```bash
./mvnw test
```

## Database Console

H2 console is available at `http://localhost:8080/h2-console` while the app is running.

| Field     | Value                     |
|-----------|---------------------------|
| JDBC URL  | `jdbc:h2:mem:cardvaultdb` |
| User Name | `sa`                      |
| Password  | (leave blank)             |

## API Endpoints

### Get all cards

```
GET /api/cards
```

### Get card by ID

```
GET /api/cards/{id}
```

### Search cards

```
GET /api/cards/search?playerName=Trout
GET /api/cards/search?sport=Baseball
GET /api/cards/search?team=Angels
GET /api/cards/search?year=2011
GET /api/cards/search?brand=Topps
GET /api/cards/search?grader=PSA
GET /api/cards/search?condition=GRADED
```

### Create a card

```
POST /api/cards
Content-Type: application/json

{
  "playerName": "Derek Jeter",
  "year": 1993,
  "brand": "Topps",
  "set": "Traded",
  "cardNumber": "98T",
  "sport": "Baseball",
  "team": "New York Yankees",
  "condition": "RAW",
  "estimatedValue": 150.00,
  "notes": "Rookie card"
}
```

### Update a card

```
PUT /api/cards/{id}
Content-Type: application/json

{
  "playerName": "Mike Trout",
  "year": 2011,
  "brand": "Topps",
  "set": "Update Series",
  "cardNumber": "US175",
  "sport": "Baseball",
  "team": "Los Angeles Angels",
  "condition": "GRADED",
  "grade": "9.5",
  "grader": "PSA",
  "estimatedValue": 550.00,
  "notes": "Upgraded grade estimate"
}
```

### Delete a card

```
DELETE /api/cards/{id}
```

## Card Fields

| Field          | Type       | Required | Description                         |
|----------------|------------|----------|-------------------------------------|
| playerName     | String     | Yes      | Name of the player                  |
| year           | Integer    | Yes      | Year the card was produced          |
| brand          | String     | Yes      | Card manufacturer (Topps, Panini)   |
| set            | String     | No       | Set name (Prizm, Chrome)            |
| cardNumber     | String     | No       | Card number within the set          |
| sport          | String     | No       | Sport (Baseball, Football, Hockey)  |
| team           | String     | No       | Player's team                       |
| condition      | Enum       | No       | RAW or GRADED                       |
| grade          | String     | No       | Grade value (9, 9.5, 10)            |
| grader         | String     | No       | Grading company (PSA, BGS, SGC)     |
| estimatedValue | BigDecimal | No       | Estimated market value              |
| notes          | String     | No       | Additional notes                    |

## Project Structure

```
src/
├── main/java/com/cardvault/card_vault_api/
│   ├── controller/        # REST controllers
│   ├── exception/         # Global exception handling
│   ├── model/             # JPA entities
│   ├── repository/        # Spring Data repositories
│   ├── service/           # Business logic
│   └── DataLoader.java    # Seed data on startup
└── test/java/com/cardvault/card_vault_api/
    └── service/           # Unit tests
```

## Related Projects

- [Card Vault Frontend](https://github.com/MarkShumway/the-card-vault) — React, TypeScript, Redux Toolkit, Supabase
