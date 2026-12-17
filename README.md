# Smart API Gateway

Smart API Gateway is a Spring Boot microservices workspace containing a gateway service, an API management service, and an analytics service.

The repository is currently in a scaffold phase: all three applications expose a public health endpoint, use Spring Security, and include dependencies for their planned infrastructure integrations. API routing, analytics collection, and management functionality have not yet been implemented.

## Services

| Service | Directory | Port | Responsibility | Main integrations |
|---|---|---:|---|---|
| Smart Gateway Service | `smart-gatewayservice/` | `8080` | Entry point for gateway routing and traffic handling | Redis, Kafka, Spring Security, OAuth2 Resource Server |
| Analytics Service | `analytics-service/` | `8081` | Collection and reporting of API usage analytics | MongoDB, Kafka, Spring Security, OAuth2 Resource Server |
| Management Service | `managmentservice/` | `8082` | Management of APIs and gateway configuration | JPA, MySQL, Kafka, Spring Security, OAuth2 Resource Server |

## Technology Stack

- Java 21
- Spring Boot 4.1.3
- Maven Wrapper
- Spring Security and OAuth2 Resource Server
- Apache Kafka
- Redis
- MongoDB
- MySQL and Spring Data JPA
- Lombok
- JUnit 5

## Health Endpoints

Each service has a public `GET /health` endpoint.

| URL | Response |
|---|---|
| `http://localhost:8080/health` | Smart Gateway Service status |
| `http://localhost:8081/health` | Analytics Service status |
| `http://localhost:8082/health` | Management Service status |

Example:

```json
{
  "serviceName": "smart-gatewayservice",
  "serviceDescription": "Custom API gateway for routing ,security and traffic management",
  "appStatus": "up"
}
```

The health response fields are:

- `serviceName`: application name
- `serviceDescription`: application description
- `appStatus`: service status

All endpoints other than `/health` require authentication in the current Spring Security configuration.

## Prerequisites

Install or provide:

- Java 21
- MongoDB, if analytics storage is enabled
- MySQL, if management persistence is enabled
- Redis, if gateway caching or state storage is enabled
- Apache Kafka, if message integration is enabled

No external infrastructure is required to compile or start the current health-only applications, although Redis, Kafka, MongoDB, and MySQL properties are not yet configured in `application.properties`.

## Running the Services

Run each service from a separate terminal.

### Gateway service

```bash
cd smart-gatewayservice
./mvnw spring-boot:run
```

### Analytics service

```bash
cd analytics-service
./mvnw spring-boot:run
```

### Management service

```bash
cd managmentservice
./mvnw spring-boot:run
```

On macOS or Linux, if the Maven wrapper is not executable:

```bash
chmod +x mvnw
```

## Building

Build and test each service independently:

```bash
cd smart-gatewayservice && ./mvnw clean package
cd ../analytics-service && ./mvnw clean package
cd ../managmentservice && ./mvnw clean package
```

The Spring Boot executable JARs are written to each service's `target/` directory:

- `smart-gatewayservice/target/smart-gatewayservice-0.0.1-SNAPSHOT.jar`
- `analytics-service/target/analytics-service-0.0.1-SNAPSHOT.jar`
- `managmentservice/target/managmentservice-0.0.1-SNAPSHOT.jar`

Run a built JAR with:

```bash
java -jar target/<service-name>-0.0.1-SNAPSHOT.jar
```

## Testing

Run the context-load test suite for a service:

```bash
cd smart-gatewayservice
./mvnw test
```

Repeat the command in `analytics-service/` and `managmentservice/` for the other services.

## Configuration

Ports and application metadata are defined in each service's `src/main/resources/application.properties`.

| Service | Configuration file |
|---|---|
| Smart Gateway Service | `smart-gatewayservice/src/main/resources/application.properties` |
| Analytics Service | `analytics-service/src/main/resources/application.properties` |
| Management Service | `managmentservice/src/main/resources/application.properties` |

The management application currently excludes `DataSourceAutoConfiguration`, so its JPA and MySQL dependencies are not configured to create a database connection at startup.

Infrastructure and OAuth2 settings can be added to these files or supplied through environment variables. Common Spring Boot property overrides include:

```bash
# Example: change a service port
SERVER_PORT=9090 ./mvnw spring-boot:run

# Example: configure an environment at process level
export SPRING_KAFKA_BOOTSTRAP_SERVERS=localhost:9092
export SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI=https://auth.example.com
```

## Project Structure

```text
Api_gateway/
├── smart-gatewayservice/
│   ├── src/main/java/Smart_gateway/smart/gatewayservice/
│   ├── src/main/resources/application.properties
│   └── pom.xml
├── analytics-service/
│   ├── src/main/java/Smart_gateway/analytics_service/
│   ├── src/main/resources/application.properties
│   └── pom.xml
├── managmentservice/
│   ├── src/main/java/Smart_gateway/managment/
│   ├── src/main/resources/application.properties
│   └── pom.xml
└── .vscode/
```

Each application follows a common package layout:

- `config/`: Spring configuration, including security
- `controller/`: REST controllers
- `dto/`: request and response models
- `src/test/java/`: JUnit tests
