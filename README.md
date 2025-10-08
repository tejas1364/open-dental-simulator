# Open Dental API Simulator

A complete mock implementation of the Open Dental API for testing and development purposes.

## Features

- Full REST API implementation matching Open Dental API v1 specification
- In-memory H2 database for fast testing
- Docker Compose for easy deployment
- Authentication with API keys
- Comprehensive endpoint coverage for all major resources:
  - Patients (GET, POST, PUT)
  - Appointments (GET, POST, PUT with various operations)
  - Allergies, Medications, Diseases
  - Documents, Claims, Payments
  - Providers, Clinics, Operatories
  - Custom queries
  - And many more...

## Quick Start

### Prerequisites
- Docker and Docker Compose
- Java 21+ (for local development)
- Maven (for local development)

### Using Docker Compose

1. Clone the repository
2. Navigate to the project directory
3. Run:
```bash
docker-compose up -d
```

The API will be available at `http://localhost:8080/api/v1`

### Local Development

```bash
mvn clean install
mvn spring-boot:run
```

## API Authentication

All API requests must include an Authorization header:

```
Authorization: ODFHIR {DeveloperKey}/{CustomerKey}
```

### Test Credentials

For testing, use:
```
Authorization: ODFHIR NFF6i0KrXrxDkZHt/VzkmZEaUWOjnQX2z
```

## Sample Endpoints

### Patients
- `GET /api/v1/patients/{patNum}` - Get single patient
- `GET /api/v1/patients?LName=Smith` - Search patients
- `POST /api/v1/patients` - Create patient
- `PUT /api/v1/patients/{patNum}` - Update patient

### Appointments
- `GET /api/v1/appointments/{aptNum}` - Get appointment
- `GET /api/v1/appointments?date=2024-01-15` - Get appointments by date
- `POST /api/v1/appointments` - Create appointment
- `PUT /api/v1/appointments/{aptNum}/Confirm` - Confirm appointment

### Providers
- `GET /api/v1/providers` - Get all providers

### Queries
- `POST /api/v1/queries` - Execute custom SQL query (SFTP-based)
- `PUT /api/v1/queries/ShortQuery` - Execute query with inline results

## Database

The simulator uses an in-memory H2 database that is automatically seeded with sample data on startup. Data includes:
- 50+ sample patients
- Multiple providers and clinics
- Appointments, procedures, medications
- Insurance plans and subscriptions

## Configuration

Configuration can be modified in `application.yml`:
- Server port
- Database settings
- Logging levels
- CORS settings

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/tejas1364/opendentalsimulator/
│   │       ├── config/          # Spring configuration
│   │       ├── controller/      # REST controllers
│   │       ├── model/           # Domain models
│   │       ├── repository/      # JPA repositories
│   │       ├── service/         # Business logic
│   │       ├── security/        # Auth filters
│   │       └── exception/       # Error handling
│   └── resources/
│       ├── application.yml      # Configuration
│       └── data.sql             # Sample data
└── test/                        # Unit tests
```

## Testing

Run tests with:
```bash
mvn test
```

## API Documentation

When running, visit `http://localhost:8080/swagger-ui.html` for interactive API documentation.

## Limitations

This is a simulator for testing purposes:
- Data is stored in-memory (lost on restart)
- SFTP operations are mocked
- Some complex business logic is simplified
- No actual file storage for documents
- No email/SMS functionality

## License

MIT License - Free for testing and development use