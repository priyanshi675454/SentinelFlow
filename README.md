# SentinelFlow - Zero-Trust API Traffic Inspector

## Problem
Most companies struggle with monitoring exactly what data is moving through their microservices. While tools like Postman exist for testing, there's a lack of native Java-based traffic inspectors that can be plugged into a company's backend to audit data leaks in real-time. Without proper monitoring, sensitive information like passwords or PII can inadvertently be sent to external logs or third-party APIs, posing significant security risks.

## Solution
SentinelFlow is a comprehensive Zero-Trust API Traffic Inspector that acts as a security layer for Java applications. It uses advanced bytecode instrumentation to monitor method calls without modifying source code, providing real-time insights into data flows between services.

## Core Features

### Bytecode Instrumentation
- Uses Java Instrumentation API to monitor method calls in real-time
- No changes required to existing application source code
- Minimal performance impact (typically <2ms latency)

### Visual Dependency Graph
- Real-time dashboard showing service-to-service communication
- Interactive graph visualization of API traffic patterns
- Dependency mapping for microservices architecture

### Red-Flag System
- Automated rule engine for detecting sensitive data patterns
- Configurable rules for credit cards, passwords, PII, etc.
- Immediate blocking of suspicious traffic

### Auto-Documentation
- Automatic generation of Swagger/OpenAPI documentation
- Live traffic analysis for accurate API specs
- Continuous documentation updates

## Architecture

### Modular Design
- **Core**: Shared components and design patterns
- **API**: REST API for traffic data and configuration
- **Dashboard**: Web interface for monitoring and visualization
- **Agent**: Java Instrumentation agent for bytecode monitoring

### Design Patterns
- **Observer Pattern**: Traffic monitoring system
- **Strategy Pattern**: Pluggable security rules

### Tech Stack
- **Backend**: Java 21, Spring Boot 3.x
- **Database**: PostgreSQL (audit logs), Redis (temporary storage)
- **Frontend**: Thymeleaf (dashboard)
- **Build**: Maven (multi-module)
- **Containerization**: Docker, Docker Compose

## Performance Impact
SentinelFlow is designed for minimal overhead:
- Bytecode instrumentation adds <1ms per method call
- Traffic analysis runs asynchronously
- Redis caching ensures fast lookups
- Overall system latency increase: ~2ms

## Getting Started

### Prerequisites
- Java 21
- Maven 3.8+
- Docker & Docker Compose

### Quick Start with Docker
```bash
docker-compose up
```

This will start:
- PostgreSQL database
- Redis cache
- SentinelFlow API (port 8080)
- SentinelFlow Dashboard (port 8081)

### Manual Build
```bash
mvn clean install
java -jar api/target/sentinelflow-api-1.0.0-SNAPSHOT.jar
```

### Using the Agent
```bash
java -javaagent:agent/target/sentinelflow-agent-1.0.0-SNAPSHOT.jar -jar your-app.jar
```

## Development

### Test-Driven Development
- JUnit 5 for unit tests
- Mockito for mocking
- Target: 80%+ code coverage

### Running Tests
```bash
mvn test
```

### Code Coverage
```bash
mvn jacoco:report
```

## Contributing
1. Fork the repository
2. Create a feature branch
3. Write tests for new functionality
4. Ensure all tests pass
5. Submit a pull request

## License
This project is licensed under the MIT License.

*************************************************************************************************

Run this project:- 
Step 1: Set up Maven (if not already done)
$env:PATH += ";C:\maven\apache-maven-3.9.6\bin"

Step 2: Start the API Server (Port 8080)
Open a new PowerShell terminal and run:
java -jar api\target\sentinelflow-api-1.0.0-SNAPSHOT.jar

Step 3: Start the Dashboard Server (Port 8081)
Open another new PowerShell terminal and run:
java -jar dashboard\target\sentinelflow-dashboard-1.0.0-SNAPSHOT.jar

Access the Application
API Server: http://localhost:8080
Dashboard: http://localhost:8081
H2 Database Console: http://localhost:8080/h2-console
Alternative: Run with Docker (if you prefer)

If you want to use Docker instead:
docker-compose up