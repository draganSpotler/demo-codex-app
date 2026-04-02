# MVP Patient & Clinical Data Management System

Full-stack demo app with Java 17 + Spring Boot backend, React + TypeScript frontend, MySQL, JWT authentication, and seed fake data.

## Tech Stack
- Backend: Spring Boot 3, Spring Security, JWT, JPA/Hibernate, Validation
- Frontend: React 18, TypeScript, Vite
- Database: MySQL 8

## Architecture
Backend packages: `controller`, `service`, `repository`, `dto`, `entity`, `security`, `config`, `exception`.

## Features
- Login/logout with JWT token auth
- Roles: `ADMIN`, `DOCTOR`, `NURSE`, `RECEPTIONIST`
- Patient CRUD with pagination and search/filter
- Appointment CRUD (create/list) and Visit CRUD (create/list)
- Clinical records create endpoints for diagnoses, medications, allergies, vitals, labs, notes
- Patient timeline/history aggregation API
- Dashboard summary API with upcoming appointments
- Global exception handling and validation
- Audit log entity + service logging key actions
- Fake seed data on startup

## Run locally
1. Start MySQL:
   ```bash
   docker compose up -d mysql
   ```
2. Start backend:
   ```bash
   cd backend
   mvn spring-boot:run
   ```
3. Start frontend:
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

## Demo credentials
- `admin / admin123` (ADMIN)
- `doctor / doctor123` (DOCTOR)
- `nurse / nurse123` (NURSE)
- `reception / reception123` (RECEPTIONIST)

## API highlights
- `POST /api/auth/login`
- `GET/POST/PUT/DELETE /api/patients`
- `GET /api/patients?search={query}&page=0&size=10`
- `POST/GET /api/clinical/appointments`
- `POST/GET /api/clinical/visits`
- `POST /api/clinical/{diagnoses|medications|allergies|vitals|labs|notes}`
- `GET /api/clinical/timeline/{patientId}`
- `GET /api/clinical/dashboard`

## Tests
Backend integration test for login + patient CRUD happy path.
Frontend includes basic vitest sanity test.

## Assumptions
- This is an MVP with fake data only.
- Role-based authorization rules are not fully granular yet; roles are included in auth payload for extension.
- Update/delete endpoints for all clinical sub-resources can be added next.
