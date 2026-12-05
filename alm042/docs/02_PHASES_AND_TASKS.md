# Project Phases and Task Checklist

## Mandatory phase workflow
Work on **one phase at a time**. The student must explicitly approve each next phase.

**Workspace rule:** the Git repository root is `D:\projects\alm042\ISE2026`, but the student project workspace is `D:\projects\alm042\ISE2026\alm042`. All project files (documentation, source code, scripts, tests, reports, and configuration) must be created inside `alm042`. Never create project files in the repository root and never touch another student's folder. Stage explicit paths under `alm042/`; never use `git add .`.

For every phase:
1. Read the relevant project documents and inspect the current repository before changing anything.
2. Confirm the phase scope and list the intended tasks.
3. Complete only the approved phase.
4. Test the work and collect evidence. Never claim success without verification.
5. Update the relevant documentation and this checklist.
6. Produce a phase completion report: what changed, files created/modified, tests run, results, known issues, and remaining work.
7. Prepare a Git commit proposal using the rules in `04_GITHUB_WORKFLOW.md`. Include a ready-to-copy commit message and exact commands for the student.
8. **Do not run `git add`, `git commit`, or `git push` on the student's behalf.** The student will review and execute the commands manually.
9. Stop and ask for explicit approval before starting the next phase.

Do not bundle tasks from later phases into the current phase.

## Phase 0 — Environment readiness audit
**Authorized initially. Audit only.**
- [ ] Confirm project workspace `ISE2026\alm042`, Git repository root `ISE2026`, and current branch `alm042`.
- [ ] Verify Git remotes and branch.
- [ ] Verify Java 21, javac, Maven, Git, and MySQL client versions.
- [ ] Check MySQL84 service and port 3306 read-only.
- [ ] Verify database connectivity only if safe credentials are already configured; never expose secrets.
- [ ] Identify IDE settings that need manual confirmation.
- [ ] Optionally create `alm042\ENVIRONMENT_AUDIT_REPORT.md` (internal record, not a university deliverable).
- [ ] Optionally create `alm042\ENVIRONMENT_SETUP_REPORT.md` (internal record, not a university deliverable).
- [ ] Prepare a commit proposal for the student.
- [ ] Stop and request approval for Phase 1.

## Phase 1 — Spring Boot project foundation
Only after explicit approval.
- [ ] Confirm project structure and exact Spring Boot version compatibility.
- [ ] Scaffold the Java 21 / Spring Boot application inside `D:\projects\alm042\ISE2026\alm042` (not in the repository root).
- [ ] Configure Maven dependencies appropriate to the agreed stack.
- [ ] Configure local database settings without committing secrets.
- [ ] Add health endpoint and basic application configuration.
- [ ] Run Maven build and start the application locally.
- [ ] Verify health endpoint and startup logs.
- [ ] Update docs and prepare commit proposal; wait for student approval before Phase 2.

## Phase 2 — Requirements and system design
Only after explicit approval.
- [ ] Refine functional and non-functional requirements.
- [ ] Define roles, permissions, use cases, and acceptance criteria.
- [ ] Confirm rental pricing rounding/minimum-charge rule before implementing fees.
- [ ] Design database entities and relationships.
- [ ] Plan REST API contracts.
- [ ] Create and review diagrams with the student. The student must understand, verify, and complete UML diagrams; do not present AI-generated diagrams as independently authored student work.
- [ ] Update documentation and prepare commit proposal; wait for approval.

## Phase 3 — Database and backend core
Only after explicit approval.
- [ ] Implement database schema and migrations.
- [ ] Implement authentication and role-based authorization.
- [ ] Implement users, bicycles, stations, rentals, payments, and maintenance modules.
- [ ] Enforce bicycle availability and concurrent-rental safety.
- [ ] Implement return station capture and fee calculation.
- [ ] Add validation, consistent error responses, and API documentation.
- [ ] Add automated tests and run them.
- [ ] Update docs and prepare commit proposal; wait for approval.

## Phase 4 — Frontend and integration
Only after explicit approval.
- [ ] Implement green-and-white dashboard UI with left sidebar.
- [ ] Implement role-specific pages and navigation.
- [ ] Connect frontend to REST APIs.
- [ ] Implement simulated QR unlock and payment flows.
- [ ] Verify login, role redirects, rental, return, and payment flows end-to-end.
- [ ] Update docs and prepare commit proposal; wait for approval.

## Phase 5 — Testing and hardening
Only after explicit approval.
- [ ] Test normal, invalid, boundary, and authorization scenarios.
- [ ] Test simultaneous rental attempts for one bicycle.
- [ ] Test fee calculation and return to a different station.
- [ ] Fix verified defects and rerun regression tests.
- [ ] Review secret handling, validation, and error messages.
- [ ] Update test report and prepare commit proposal; wait for approval.

## Phase 6 — Report, UML, and presentation
Only after explicit approval.
- [ ] Prepare the required project report (minimum 1,200 words).
- [ ] Identify stakeholders and document project scope and objectives.
- [ ] Document functional and non-functional requirements.
- [ ] Write at least three detailed use cases and user stories with acceptance criteria.
- [ ] Create at least two activity diagrams and at least two sequence diagrams.
- [ ] Prepare a Work Breakdown Structure (WBS), a Gantt chart, and a risk management plan.
- [ ] Document the working prototype and test cases.
- [ ] Prepare at least 10 presentation slides for a 10–15 minute presentation, plus 2–3 minutes of Q&A.
- [ ] Include the complete source code as a ZIP or GitHub link.
- [ ] Disclose AI assistance as required by the course.
- [ ] Ensure the student personally understands and verifies all diagrams and presentation claims; do not present AI-generated diagrams as independently designed or verified student work.
- [ ] Prepare commit proposal; wait for approval.

## Phase 7 — Final packaging and submission check
Only after explicit approval.
- [ ] Verify clean build and final tests.
- [ ] Review README and setup instructions.
- [ ] Check `.gitignore` and confirm no credentials or local-only files are tracked.
- [ ] Verify all intended changes are pushed to the student's Fork branch `alm042`.
- [ ] Confirm the teacher's repository has not been pushed to directly.
- [ ] Prepare final submission checklist and commit proposal.
- [ ] Stop and report final status.

## Global rules
- Do not use Docker.
- Do not introduce React, Vue, Angular, MongoDB, Redis, or Python.
- Do not add Node.js project dependencies.
- Do not commit passwords, tokens, private keys, local credential files, or machine-specific secrets.
- Do not force-push, rewrite history, delete branches, or merge upstream changes without explicit approval.
- Do not switch away from `alm042` without explicit approval.
- Do not start a new phase until the student explicitly approves it.
