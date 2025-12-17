# Notification Queue Service

[![GitHub Repository](https://img.shields.io/badge/GitHub-Repository-blue?logo=github)](https://github.com/bishalthakur0/Notification-Queue-Service)
[![Java](https://img.shields.io/badge/Java-17-orange?logo=java)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.1-green?logo=spring)](https://spring.io/projects/spring-boot)

🔗 **GitHub Repository**: [https://github.com/bishalthakur0/Notification-Queue-Service](https://github.com/bishalthakur0/Notification-Queue-Service)

## Objective
A scalable, asynchronous backend service that sends email/SMS notifications using a queue-based architecture. This service decouples request ingestion from notification delivery, ensuring reliability and fault tolerance.

## Features
- **Asynchronous Processing**: Uses an in-memory `BlockingQueue` and worker threads to process notifications.
- **Retry Mechanism**: Automatically retries failed notifications up to a configurable number of times.
- **Status Tracking**: Tracks the status of notifications (PENDING, PROCESSING, SENT, FAILED).
- **Reliability Patterns**: 
    - **Transaction Synchronization**: Ensures notifications are queued only after DB commit.
    - **UUID Queueing**: Workers fetch fresh data from DB, avoiding stale state.
- **Scalable**: Configurable number of worker threads.
- **Mock Sender**: Simulates Email/SMS sending with random delays and failures for testing.

## Tech Stack
- Java 17
- Spring Boot 3
- H2 Database (In-Memory) / MySQL (Optional)
- Maven

## API Endpoints

### 1. Send Notification
**POST** `/notify`

Request Body:
```json
{
  "userId": "123",
  "type": "EMAIL",
  "message": "Order confirmed"
}
```

Response:
```json
{
  "notificationId": "a1b2c3d4-...",
  "status": "PENDING"
}
```

### 2. Get Notification Status
**GET** `/notify/{notificationId}`

Response:
```json
{
  "notificationId": "a1b2c3d4-...",
  "status": "SENT"
}
```

## Configuration
Configuration is located in `src/main/resources/application.properties`.

- `notification.worker.threads`: Number of worker threads (default: 5).
- `notification.max.retries`: Maximum retry attempts (default: 3).

## Running the Application

### Prerequisites
- Java 17+
- Maven

### Build and Run
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

## Testing

### Integration Tests
Run the integration tests to verify the end-to-end flow, including retry logic:
```bash
mvn test
```

### Load Testing
A Python script `load_test.py` is included to verify the non-blocking nature and throughput of the API.

Prerequisites:
- Python 3+
- `requests` library (`pip install requests`)

Run the load test (ensure the service is running on port 8081):
```bash
python load_test.py
```

## Database
By default, the application uses an H2 in-memory database.
Access the H2 Console at `http://localhost:8080/h2-console`.
- **JDBC URL**: `jdbc:h2:mem:notificationdb`
- **User**: `sa`
- **Password**: `password`

### Optional: MySQL Setup
To use MySQL, update `application.properties` or use a separate profile.
A `docker-compose.yml` is provided for convenience.

1. Start MySQL:
   ```bash
   docker-compose up -d
   ```
2. Update `application.properties` with MySQL credentials (see `application-mysql.properties.example`).

## Project Structure
- `com.notification.controller`: REST API endpoints.
- `com.notification.dto`: Data Transfer Objects.
- `com.notification.model`: Database entities and Enums.
- `com.notification.repository`: JPA Repositories.
- `com.notification.service`: Business logic (Queue, Sender).
- `com.notification.worker`: Async worker threads.
