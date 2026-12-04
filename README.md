# Student Advising Appointment System

## Project Description

The Student Advising Appointment System is a Java console application that allows students to book, view, reschedule and cancel advising appointments. Advisors can also mark appointments as completed.

The application uses layered architecture, the Repository, Builder and Strategy design patterns, and MongoDB Atlas for data storage.

## Technologies and Versions

- JDK: 26.0.2.1 (development and testing)
- Java compilation target: 21
- Apache Maven: 3.10.2
- MongoDB Java Driver: 5.2.1
- JUnit Jupiter: 5.11.4
- PlantUML
- Git and GitHub

## Build and Dependency Instructions

Clone the GitHub repository:

```bash
git clone https://github.com/simran12m/StudentAdvisingSystem.git
cd StudentAdvisingSystem
```

All required dependencies are defined in the pom.xml file. Maven automatically downloads these dependencies.

To build the project:

```bash
mvn clean compile
```

## MongoDB Configuration

1. Create or sign in to a MongoDB Atlas account.
2. Create a cluster and database user.
3. Configure network access for your IP address.
4. Obtain the MongoDB connection string.
5. Set the connection string as an environment variable.

For Windows PowerShell:

```powershell
$env:MONGODB_URI = "YOUR_CONNECTION_STRING"
```

For Linux or macOS:

```bash
export MONGODB_URI="YOUR_CONNECTION_STRING"
```

The application uses the following database and collection:

- Database: student_advising
- Collection: appointments

The database and collection are created automatically when the first appointment is saved, provided the database user has the required permissions.

Database credentials are not included in the source code or Git repository.

## Running the Application

Run the following command from the project directory:

```bash
mvn clean compile exec:java
```

The application displays a console menu with the following options:

1. Book appointment
2. View appointments
3. Reschedule appointment
4. Cancel appointment
5. Complete appointment
6. Exit

## Running Automated Tests

Run the following command:

```bash
mvn clean test
```

The project contains eight JUnit tests covering appointment booking, duration, conflict detection, rescheduling, cancellation, completion and invalid operations.

All eight tests passed during development.

The tests use an in-memory repository and do not require a MongoDB connection.

## Required Setup and Sample Data

The application contains predefined student and advisor records. No manual sample data insertion is required.

### Students

| Student ID | Name |
|---|---|
| S001 | Alice |
| S002 | Emma |

### Advisors

| Advisor ID | Name |
|---|---|
| A001 | John |
| A002 | Sarah |

### Appointment Types

| Type | Duration |
|---|---|
| Course Planning | 30 minutes |
| Graduation Planning | 60 minutes |

Dates must be entered using the following format:

```text
yyyy-MM-dd HH:mm
```

Example:

```text
2026-12-20 10:00
```

Appointments must be scheduled for a future date and must not conflict with existing booked appointments.

## Design Patterns

- Repository: Separates database operations from business logic.
- Builder: Simplifies the creation of appointment objects.
- Strategy: Determines the duration of different appointment types.

## Limitations

The application uses a console interface and predefined students and advisors. Authentication and concurrent booking protection are not included in the current implementation.

## Git Repository

https://github.com/simran12m/StudentAdvisingSystem

## Technical Demonstration Video


https://youtu.be/q8TgjZlE2xc



## Author

Simran Bola

COMP 371 – Final Project

University of the Fraser Valley