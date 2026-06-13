# Student Result Management System

A REST API backend application built with Spring Boot and MySQL
that manages student results, auto-calculates grades, and
provides semester-wise performance tracking.

## Tech Stack
- Java 21
- Spring Boot 3.5.15
- MySQL
- Spring Data JPA / Hibernate
- Maven
- Postman (API Testing)

## Features
- Add and manage students and subjects
- Enter marks and auto-calculate grades (A+/A/B/C/D/F)
- Auto Pass/Fail status based on percentage
- Get results by student
- Get results by student and semester
- RESTful API design

## Grade Calculation Logic
| Percentage | Grade |
|------------|-------|
| 90% and above | A+  |
| 80% - 89%     | A   |
| 70% - 79%     | B   |
| 60% - 69%     | C   |
| 50% - 59%     | D   |
| Below 50%     | F   |

## Database Tables
- students
- subjects
- results

## API Endpoints

### Student APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/students/add | Add new student |
| GET | /api/students/all | Get all students |
| GET | /api/students/{id} | Get student by ID |
| DELETE | /api/students/delete/{id} | Delete student |

### Subject APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/subjects/add | Add new subject |
| GET | /api/subjects/all | Get all subjects |
| GET | /api/subjects/{id} | Get subject by ID |
| DELETE | /api/subjects/delete/{id} | Delete subject |

### Result APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/results/add | Add result with auto grade |
| GET | /api/results/student/{id} | Get all results for student |
| GET | /api/results/student/{id}/semester/{sem} | Get results by semester |

## How to Run

### Prerequisites
- JDK 21
- MySQL Server
- Maven

### Steps
1. Clone the repository
   git clone https://github.com/kalaiarasim55/student-result-management.git

2. Create MySQL database
   CREATE DATABASE studentresult;

3. Update application.properties
   spring.datasource.username=root
   spring.datasource.password=yourpassword

4. Run the application
   mvn spring-boot:run

5. Test APIs using Postman
   Base URL: http://localhost:8080

## Sample Request - Add Result
POST /api/results/add
{
"student": {"id": 1},
"subject": {"id": 1},
"marksObtained": 85,
"totalMarks": 100,
"semester": 1
}

## Sample Response
{
"id": 1,
"student": {
"id": 1,
"name": "Kalai",
"rollNumber": "RA2211",
"department": "ECE"
},
"subject": {
"id": 1,
"subjectName": "Java Programming",
"subjectCode": "CS101"
},
"marksObtained": 85,
"totalMarks": 100,
"grade": "A",
"status": "Pass",
"semester": 1
}

## Project Structure
src/main/java/com/kalai/studentresult/
├── model/
│   ├── Student.java
│   ├── Subject.java
│   └── Result.java
├── repository/
│   ├── StudentRepository.java
│   ├── SubjectRepository.java
│   └── ResultRepository.java
├── service/
│   ├── StudentService.java
│   ├── SubjectService.java
│   └── ResultService.java
├── controller/
│   ├── StudentController.java
│   ├── SubjectController.java
│   └── ResultController.java
└── StudentresultApplication.java

## Author
Kalaiarasi M
kalaiarasim55@gmail.com
linkedin.com/in/kalaiarasi-m-140897257
