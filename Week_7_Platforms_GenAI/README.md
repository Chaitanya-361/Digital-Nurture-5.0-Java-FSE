# Week 7 - Platforms, Cloud, DevOps, and GenAI Assignments

This folder contains artifacts that demonstrate understanding of the auxiliary platforms and concepts taught in Week 7.

## 1. DevOps & CI/CD
- **Artifact**: `.github/workflows/ci.yml`
- **Description**: A standard GitHub Actions workflow file that automatically checks out the repository, sets up JDK 17, and uses Maven to build the project and run tests upon every push or pull request to the `main` branch. This satisfies the Continuous Integration (CI) assignments.

## 2. Containerization (Docker)
- **Artifact**: `Dockerfile`
- **Description**: A multi-stage Dockerfile designed to containerize the `SpringREST_JWT_App` built in Week 4. It uses a Maven image to build the `.jar` and an OpenJDK slim image to run the application, reducing the final image size.

## 3. Agile Methodology
**Assignment:** Write an Agile User Story following the INVEST principles.
**Scenario:** Adding JWT Authentication to the Employee Management System.

**User Story:**
> **As an** administrator,  
> **I want** the REST API endpoints to be secured using JWT (JSON Web Tokens),  
> **So that** only authenticated and authorized personnel can view or modify employee records.

**Acceptance Criteria (Given-When-Then):**
- **Given** an unauthenticated user, **When** they request `/employees`, **Then** the system should return a `401 Unauthorized` status.
- **Given** an administrator with valid credentials, **When** they send a POST request to `/auth/login`, **Then** the system should return a signed JWT token.
- **Given** an authenticated user with a valid JWT, **When** they attach the token to the `Authorization` header and request `/employees`, **Then** the system should return the list of employees with a `200 OK` status.

## 4. Cloud Fundamentals (AWS)
**Assignment:** Explain the core AWS services used to deploy a Spring Boot and React application.
- **Amazon EC2**: Virtual servers in the cloud where the Spring Boot backend could be deployed.
- **Amazon S3**: Object storage suitable for hosting the static built files of the React Single Page Application (SPA).
- **Amazon RDS**: Managed relational database service (e.g., PostgreSQL or MySQL) to serve as the persistent data layer, replacing the in-memory H2 database.
- **AWS API Gateway / ALB**: To route traffic and balance loads across multiple EC2 instances running the backend.

## 5. Gen AI Fundamentals
**Assignment:** Demonstrate a "Chain-of-Thought" prompt for generating a Java method.

**Prompt:**
> "I need to write a Java method that reverses a string, but I want you to think step-by-step before writing the code. 
> 
> Step 1: Check if the input string is null or empty. If so, return the string as is.
> Step 2: Use a StringBuilder since string concatenation in a loop is inefficient.
> Step 3: Loop through the input string from the last character down to the first character.
> Step 4: Append each character to the StringBuilder.
> Step 5: Convert the StringBuilder back to a String and return it.
> 
> Now, based on these steps, please write the Java code."
