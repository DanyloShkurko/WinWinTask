# Log Processor

## Overview
Log Processor is an application that processes text and stores processing history. It consists of two services:

- auth-api – handles users and authentication
- data-api – transforms text

## Getting Started

### 1. Prerequisites:
Before you begin, ensure that you have the following installed:
- Docker
- Docker Compose

### 2. Running the Application:
To build and start the application, run the following command:

```bash
docker compose up --build
```

This command:
- builds both services
- starts PostgreSQL
- connects all services together
- exposes APIs on ports 8080 and 8081

### 3. Features:
### Register & Login:

#### REgister user
Creates a new user account

```bash
curl -X POST http://localhost:8080/api/auth/register 
-H "Content-Type: application/json" 
-d '{"email":"user@email.com","password":"password"}'
```

Response:
```bash
User registered successfully!
```

#### Login user
Authenticates user and returns JWT token

```bash
curl -X POST http://localhost:8080/api/auth/login 
-H "Content-Type: application/json" 
-d '{"email":"user@email.com","password":"password"}'
```

Response:
```bash
{"token":"jwt_token","expiresIn":3600000}
```

### Text transformer:
Processes text using internal service.

```bash
curl -X POST http://localhost:8080/api/process -H "Authorization: Bearer jwt_token" -H "Content-Type: application/json" -d '{"text":"Lorem ipsum dolor"}'
```
data-api converts characters to ASCII codes

Response:
```bash
{"result":"76-111-114-101-109 105-112-115-117-109 100-111-108-111-114"}
```

### 4. Validation rules
The API validates all incoming requests using the following rules:

- **Email**
  - Cannot be empty
  - Must have a valid email format

- **Password**
  - Cannot be empty
  - Must contain at least **8 characters**

- **Text**
  - Cannot be empty
  - Must contain at least **8 characters**