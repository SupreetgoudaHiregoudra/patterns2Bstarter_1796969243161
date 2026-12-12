# Disease Statistics – Design Patterns

## Project Overview

Disease Statistics is a Java Spring Boot application developed to provide disease statistics for India using two data sources: Disease.sh and John Hopkins.

The application provides REST API endpoints to retrieve disease case counts and calculate the infected ratio. It uses different design patterns to keep the code organised, reusable, and easier to maintain.

## Technologies Used

- Java
- Spring Boot
- Maven
- REST API
- Jackson
- Lombok
- Postman
- JSON

## Design Patterns Implemented

This project demonstrates the implementation of five design patterns.

### 1. Singleton Pattern

The Singleton pattern is implemented in `RestServiceGenerator.java`.

It ensures that only one instance of `RestTemplate` is created and shared throughout the application. The `GetInstance()` method provides access to this instance.

### 2. Adapter Pattern

The Adapter pattern is implemented using the `IndianDiseaseStat` interface.

The following classes implement this interface:

- `DiseaseShStrategy`
- `JohnHopkinsStrategy`

Both classes provide a common method called `GetActiveCount()` to retrieve disease statistics from their respective JSON data sources.

### 3. Factory Pattern

The Factory pattern is implemented in `IndiaDiseaseStatFactory.java`.

It selects the appropriate disease statistics strategy based on the selected source type, either Disease.sh or John Hopkins.

### 4. Facade Pattern

The Facade pattern is implemented in `DiseaseCountFacade.java`.

It provides a simple interface to access the disease statistics functionality. It includes methods to retrieve Disease.sh counts, John Hopkins counts, and calculate the infected ratio.

### 5. Chain of Responsibility Pattern

The Chain of Responsibility pattern is implemented through the authentication processor classes.

The authentication process checks JWT authentication first, followed by Basic authentication. Each processor handles the authentication request according to its responsibility.

## Project Structure

```text
patterns2Bstarter
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.upgrad.patterns
│   │   │       ├── Authentication
│   │   │       ├── Config
│   │   │       ├── Constants
│   │   │       ├── Controllers
│   │   │       ├── Entity
│   │   │       ├── Filters
│   │   │       ├── Interfaces
│   │   │       ├── Middleware
│   │   │       ├── Service
│   │   │       └── Strategies
│   │   │
│   │   └── resources
│   │       ├── application.yml
│   │       ├── DiseaseSh.json
│   │       └── JohnHopkins.json
│   │
│   └── test
│
├── pom.xml
└── README.md
```

## Requirements

Before running the project, make sure the following are installed:

- Java JDK
- Maven (the project also includes a Maven Wrapper)
- Postman (for API testing)

## How to Run the Project

**Step 1: Clone the repository**

```bash
git clone <your-github-repository-url>
```

**Step 2: Open the project folder**

```bash
cd patterns2Bstarter
```

**Step 3: Build the project**

For Windows:

```powershell
.\mvnw.cmd clean install
```

For Linux or macOS:

```bash
./mvnw clean install
```

**Step 4: Run the application**

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

For Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## API Endpoints

The application provides the following REST API endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/v1/disease/disease-sh-io/count` | Retrieves the Disease.sh case count |
| GET | `/v1/disease/john-hopkins/count` | Retrieves the John Hopkins case count |
| GET | `/v1/disease/infected-ratio?sourceType=DiseaseSh` | Calculates the infected ratio |

The `sourceType` parameter supports:

- `DiseaseSh`
- `JohnHopkins`

## Authentication

The application uses an authentication filter to validate incoming API requests.

For JWT authentication, add the following header in Postman:

```text
Authorization: Bearer upgrad
```

The Basic authentication provider also checks the following headers:

```text
Username: India
Password: India
```

## Testing with Postman

The APIs can be tested using Postman.

Use the following base URL:

```text
http://localhost:8080
```

Example requests:

**1. Disease.sh Count**

```http
GET http://localhost:8080/v1/disease/disease-sh-io/count
```

**2. John Hopkins Count**

```http
GET http://localhost:8080/v1/disease/john-hopkins/count
```

**3. Infected Ratio**

```http
GET http://localhost:8080/v1/disease/infected-ratio?sourceType=DiseaseSh
```

Add the required authentication header to each request.

## Data Sources

The project includes two JSON files:

- `DiseaseSh.json`
- `JohnHopkins.json`

These files are stored in the resources folder and are used by the respective strategies to retrieve and process disease statistics.

## Conclusion

This project demonstrates how five important design patterns can be applied in a Spring Boot application. Each pattern has a specific responsibility and helps make the application easier to organise, understand, and maintain.
