# Electric Bicycle Rental Management System (EBRMS)

Student project workspace for `alm042`.

## Workspace layout

- Git repository root: `D:\projects\alm042\ISE2026`
- Project workspace: `D:\projects\alm042\ISE2026\alm042`
- Working branch: `alm042`

All project files (documentation, backend and frontend source code, database scripts, tests, reports, and configuration) belong inside this `alm042` folder. Do not create project files in the repository root and do not touch other students' folders.

## Project summary

EBRMS is a web application for renting electric bicycles. Customers can register, find available bicycles, start and end rentals, view rental/payment history, and manage their profile. Administrators manage users, bicycles, stations, rentals, payments, maintenance, and dashboard information. Maintenance staff view assigned tasks, report problems, update task status, and view maintenance history.

## Technical stack

- Frontend: HTML5, CSS3, vanilla JavaScript
- Backend: Java 21, Spring Boot 3.5.x, Maven, Spring Web, Spring Data JPA, Spring Security, JWT, Bean Validation, Swagger/OpenAPI
- Database: MySQL 8.4 LTS, `ebike_rental`, `jdbc:mysql://127.0.0.1:3306/ebike_rental`
- API: REST with JSON

## Documentation

Detailed project rules and workflows are in `docs/`:

- `00_PROJECT_OVERVIEW.md` — product scope, roles, business rules, technical decisions
- `01_ENVIRONMENT_READINESS.md` — environment audit procedure
- `02_PHASES_AND_TASKS.md` — phase plan and checklist
- `03_OPENCODE_START_PROMPT.md` — Phase 0 start prompt (historical)
- `04_GITHUB_WORKFLOW.md` — Git and commit handoff rules

## Secrets

Database credentials are stored outside the repository at `C:\Users\pc\.ebike\mysql-credentials.txt`. Use environment variables or an untracked local configuration file. Never commit passwords, tokens, or credentials.

## Status

Phase 0 (environment audit) is complete. Application development has not started.
