# Do I Need a Jacket - Full Stack Application

This repository contains both the backend API and frontend web application for the "Do I Need a Jacket" project.

## Project Structure

```
.
├── backend/                 # Kotlin/Spring Boot backend API
├── frontend/                # Vanilla JavaScript frontend
├── docker-compose.yml       # Docker Compose configuration
└── README.md                # This file
```

## Services

1. **Backend API** (`doineedajacket-backend`)
   - Kotlin-based application using Spring Boot
   - Exposes a single GET HTTP endpoint that, given coordinates, calculates if a person needs a jacket based on weather conditions
   - Connects to a PostgreSQL database

2. **Frontend Web App** (`doineedajacket-frontend`)
   - Simple web interface without frameworks
   - Communicates with the backend API to provide weather recommendations

3. **Database** (`db`)
   - PostgreSQL database for persistence

## Quick Start

To run all services together:

```bash
docker-compose up --build
```

This will start:
- Backend API on port 8081
- Frontend web app on port 1234
- PostgreSQL database on port 5432

## Individual Service Access

- **Frontend**: http://localhost:1234
- **Backend API**: http://localhost:8081
- **Database**: localhost:5432 (PostgreSQL)

## Development

Each service can be developed independently:

### Backend Development
See `backend/README.md` for backend-specific instructions.

### Frontend Development
See `frontend/README` for frontend-specific instructions.