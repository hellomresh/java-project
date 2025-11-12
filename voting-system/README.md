# Online Voting System

A simple online voting system built with Java Spring Boot.

## Features

- **Admin Login**: Default admin (username: `admin`, password: `admin123`)
- **Voter Registration & Login**: Voters can register and login
- **Candidate Management**: Admin can add/remove candidates
- **Voting**: Voters can vote for listed candidates (one vote per voter)
- **Results**: Admin can view voting results

## Technology Stack

- Java 17
- Spring Boot 3.2.0
- Spring Security
- Spring Data JPA
- H2 Database (in-memory)
- Thymeleaf (templating)
- Maven

## How to Run

1. Navigate to the project directory:
   ```
   cd voting-system
   ```

2. Run the application:
   ```
   mvnw.cmd spring-boot:run
   ```

3. Open browser and go to: `http://localhost:8080`

## Default Credentials

- **Admin**: username=`admin`, password=`admin123`
- **Voters**: Register new accounts through the registration page

## Usage

1. **Admin Functions**:
   - Login with admin credentials
   - Add new candidates with name and party
   - Remove existing candidates
   - View voting results with percentages

2. **Voter Functions**:
   - Register a new voter account
   - Login and view available candidates
   - Cast vote (only one vote allowed per voter)
   - Cannot vote again after casting vote

## Database

Uses H2 in-memory database. Data is reset on application restart.
Database console available at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:votingdb`
- Username: `sa`
- Password: (empty)