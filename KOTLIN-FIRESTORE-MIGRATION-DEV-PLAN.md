# Kotlin & Firestore Migration Roadmap

This document outlines the strategy for migrating the City Flocks "server" repo from Node.js/PostgreSQL to a Kotlin/Ktor/Firestore architecture, including a self-contained containerized deployment.

## Phase 1: Data Modeling & Persistence (The "Whole 9 Yards")
Transition from a relational schema (Postgres) to a document-based schema (Firestore).

### Current Schema (Relational)
- **User**: id, username, email, password, teamId
- **Team**: id, name
- **Event**: id, name, description
- **Tasks**: id, title, status, eventTeamId

### Target Schema (Firestore - Document Model)
- **Collection: `users`**
  - `id`: string (Auth UID)
  - `username`: string
  - `email`: string
  - `teamId`: string (Reference)
- **Collection: `teams`**
  - `id`: string
  - `name`: string
  - `memberIds`: string[] (Array of user IDs for efficient lookup)
- **Collection: `events`**
  - `id`: string
  - `name`: string
  - `description`: string
  - **Sub-collection: `tasks`** (Nested or referenced depending on access patterns)

### Task: Data "ETL" Implementation
- [ ] Create a Kotlin `Seeder` service to replace `script/seed.js`.
- [ ] Implement write logic to populate Firestore Emulator with an expanded dataset (e.g., adding `category` to events or `priority` to tasks).

## Phase 2: Kotlin Backend Implementation
Build the core GraphQL API using Ktor and GraphQL-Kotlin.

- [ ] **Auth Layer**: Implement JWT or Session handling in Ktor to match the original Passport logic.
- [ ] **GraphQL Queries**: Implement resolvers using Firestore async calls (`ApiFuture`).
- [ ] **GraphQL Mutations**: 
  - `createTeam`: Atomic write to `teams` collection and update `users` document.
  - `addUserToTeam`: Transactional update for data consistency.

## Phase 3: Event-Driven Logic (GCP Pub/Sub)
- [ ] Implement a Pub/Sub publisher in Kotlin for "Event Created" or "Task Completed" triggers.
- [ ] (Optional) Local emulation of Pub/Sub for the dev environment.

## Phase 4: Containerization & Deployment
Transition from local development to a self-contained GCP-ready image.

- [ ] **Dockerfile Optimization**: Finalize the multi-stage Gradle build.
- [ ] **Cloud Run Deployment**: Bare-bones deployment to Cloud Run (Service-to-DB connectivity).
- [ ] **K8S/GKE**: 
  - Create `k8s/deployment.yaml` and `k8s/service.yaml`.
  - Experiment with sidecar patterns or ConfigMaps for Firestore Emulator configuration.

## Phase 5: Client Integration
- [ ] Update the `city-flocks-web` scaffold to point to the Kotlin GraphQL endpoint.
- [ ] Verify networking within the container (Client calling localhost:8080/graphql).

---
*Generated on: 2026-05-10*

## Phase 6: Apollo Kotlin Galaxy (Production Simulation)
Enhance the Kotlin agent with production-grade GraphQL tooling.

- [ ] **Type-Safe Models**: Use Apollo Kotlin code generation to create models from the GraphQL schema.
- [ ] **Normalized Cache**: Implement the Apollo Normalized Cache for offline-first agent capabilities.
- [ ] **Multi-platform Capability**: Explore Kotlin Multiplatform (KMP) to share logic between the Kotlin agent and a future mobile app.
- [ ] **Testing with Apollo**: Use `ApolloTestNetworkTransport` for robust unit testing of the agent's API consumption.
