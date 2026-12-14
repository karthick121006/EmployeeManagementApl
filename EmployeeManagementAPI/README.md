# Employee Management REST API

Spring Boot REST API using Java 17, Spring Web, Spring Data JPA/Hibernate, MySQL, Jakarta Validation, Maven and JUnit 5.

## Features
- Employee CRUD endpoints (POST, GET, PUT, DELETE).
- Department create/list/get endpoints.
- `Employee @ManyToOne Department` and `Department @OneToMany Employee`.
- Spring Data `JpaRepository`, derived query and custom JPQL `@Query`.
- Validation: `@NotBlank`, `@NotNull`, `@Size`, `@Email`, `@PositiveOrZero`.
- Centralized error responses for validation, missing records and database conflicts.
- Tests use an in-memory H2 database; MySQL is not needed for `mvn test`.

## MySQL setup
Install/start MySQL, then create the database:
```sql
CREATE DATABASE employee_management;
```
Edit `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. Do not commit real passwords to a public repository.

## Run
```bash
mvn clean spring-boot:run
```
API base URL: `http://localhost:8080`

## Endpoints
| Method | URL | Purpose |
|---|---|---|
| POST | `/api/departments` | Create department |
| GET | `/api/departments` | List departments |
| GET | `/api/departments/{id}` | Get department |
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | List employees |
| GET | `/api/employees/{id}` | Get employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/search?name=har` | Search by name |

## Example requests
Create department:
```json
{"name":"Engineering"}
```
Create employee (use the department ID returned above):
```json
{"name":"Harini","email":"harini@example.com","salary":45000,"departmentId":1}
```

Send JSON requests using Postman to `http://localhost:8080`.

## Tests
```bash
mvn test
```

## GitHub
Create a public repository named `EmployeeManagementAPI`, then:
```bash
git init
git add .
git commit -m "Build Spring Boot Employee Management REST API"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/EmployeeManagementAPI.git
git push -u origin main
```
Replace `YOUR-USERNAME` with your GitHub username.
