# MyPortfolio

A Kotlin Multiplatform Web + Ktor portfolio website starter.

## Requirements
- JDK 17+
- Gradle wrapper (generate with `gradle wrapper` if Gradle is installed)

## Project layout
- `frontend/`: Compose Multiplatform Web (Wasm)
- `backend/`: Ktor HTTP API
- `database/migrations/`: SQL migrations (added in a later phase)
- `deploy/`: container deployment assets

## Run locally

### Backend
```bash
gradle :backend:run
```
The API listens on `http://localhost:8082`.
- `GET /health`
- `GET /api/articles`
- `GET /api/projects`

### Frontend
```bash
gradle :frontend:wasmJsBrowserDevelopmentRun
```

The frontend is configured to call `http://localhost:8082`. For local browser development, the frontend dev server is expected on `http://localhost:8080`; the backend API listens on port `8082`.
