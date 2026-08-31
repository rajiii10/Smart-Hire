# Smart Hire – Job Recruitment Management System 
Smart Hire is a backend-based Job Recruitment Management System developed using Java and Spring Boot. It manages the recruitment workflow including users, jobs, candidate applications, interviews, and interview results with secure JWT authentication and role-based access.

Features :
* User Registration & Login
* JWT Authentication
* Role-Based Authorization
* Admin, HR & Candidate Roles
* Job Management
* Candidate Management
* Job Applications
* Application Status Management
* Interview Scheduling & Status Management
* Interview Result Management
* Validation & Exception Handling

Recruitment Workflow :
Register → Login → View Jobs → Apply → Shortlist → Interview → Result

Technology Stack :
Java | Spring Boot | Spring Security | JWT | JPA/Hibernate | MySQL | Maven | REST API

Project Structure :
src/main/java/com/Project/Smart/Hire
├── config
├── controller
├── dto
├── entity
├── Exception
├── repo
├── Security
└── service

Main API Modules :

| Module          | Purpose              |
| --------------- | -------------------- |
| `/auth`         | Registration & Login |
| `/jobs`         | Job Management       |
| `/candidate`    | Candidate Management |
| `/applications` | Job Applications     |
| `/interviews`   | Interview Management |
| `/results`      | Interview Results    |
| `/admin`        | User Management      |

Database :
MySQL with JPA/Hibernate.

Main entities: User, Role, Candidate, Job, Application, Interview, Result.

How to Run :
1. Clone the repository.
2. Configure MySQL details in `application.properties`.
3. Run the Spring Boot application.
4. Test the APIs using Postman.

Project Status: Backend Completed.
