# Sample Module

An easy Spring Boot sample project demonstrating a minimal CRUD REST API using an in-memory H2 database. This module is intended to satisfy the "Easy Spring Boot Sample Project" specification by providing a clear, runnable, and well-documented example.

## Features Implemented

| Spec Ref | Description | Implemented | Notes |
|----------|-------------|-------------|-------|
| FR-001 | Create a new Spring Boot project from a template | ✅ | Implemented as Gradle sub-module `sample` |
| FR-002 | Provide sample data/entities | ✅ | `SampleItem` entity + data initializer seeds two items |
| FR-003 | Include setup instructions | ✅ | See below |
| FR-004 | View and interact with sample endpoints | ✅ | CRUD endpoints under `/api/sample-items` |
| FR-005 | Easy to set up and understand | ✅ | Single command run, simple code structure |
| (Assumption) Database choice | In-memory storage | ✅ | Chose H2 to avoid external dependencies |
| (Assumption) Frontend | Backend only | ✅ | Focus on REST API |
| (Assumption) Tests | Automated tests | ✅ | Context + controller tests |

## Assumptions Made (Resolving Spec Ambiguities)
- Target users: Developers evaluating Spring Boot.
- Scope: Backend-only REST API; no authentication layer.
- Persistence: In-memory H2 for simplicity (no external setup required).
- Deployment: Local run only (containerization not included to keep it minimal).
- Retention: Ephemeral data (clears on restart); persistence policies intentionally omitted.

## Domain Model
`SampleItem` with fields:
- `id` (Long, generated)
- `name` (String, required, max 100)
- `description` (String, optional, max 500)

## REST Endpoints
| Method | Path | Description | Response Codes |
|--------|------|-------------|----------------|
| GET | /api/sample-items | List all items | 200 |
| GET | /api/sample-items/{id} | Get item by id | 200, 404 |
| POST | /api/sample-items | Create new item | 201, 400 |
| PUT | /api/sample-items/{id} | Update existing item | 200, 400, 404 |
| DELETE | /api/sample-items/{id} | Delete item | 204, 404 |

## Quick Start

```bash
# From repository root
./gradlew :sample:bootRun
```
The application starts on a random port (see console output). Example using `curl` (replace PORT):
```bash
curl http://localhost:PORT/api/sample-items
```

Create a new item:
```bash
curl -H 'Content-Type: application/json' -d '{"name":"New Item","description":"Created via curl"}' http://localhost:PORT/api/sample-items -i
```

## Running Tests
```bash
./gradlew :sample:test
```

## Example JSON
```json
{
  "id": 1,
  "name": "Getting Started",
  "description": "An example item to explore the API"
}
```

## Validation & Error Handling
- 404 returns JSON: `{ "error": "Not Found", ... }`
- Validation errors aggregate field messages.

## Next Possible Enhancements (Out of Current Scope)
- Add pagination.
- Add OpenAPI documentation.
- Add authentication & role-based access.
- Containerize with Docker.
- Persistence via PostgreSQL.

## License
Inherits repository license.

