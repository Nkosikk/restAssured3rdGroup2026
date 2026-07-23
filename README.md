# REST Assured API Automation Testing Framework - Group 3

A comprehensive API automation testing framework built with **REST Assured** and **TestNG** for testing the NDOSI Automation API. This project demonstrates best practices in API testing, including payload building, request handling, database integration, and JSON schema validation.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Setup & Installation](#setup--installation)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Cases](#test-cases)
- [Key Components](#key-components)
- [Test Reporting](#test-reporting)
- [Database Integration](#database-integration)
- [API Endpoints](#api-endpoints)
- [Best Practices](#best-practices-implemented)
- [Troubleshooting](#troubleshooting)

## 🎯 Overview

This project is an automated API testing suite designed for the **NDOSI Automation API** (https://ndosiautomation.co.za). It automates critical user workflows including registration, login, and admin approval processes. The framework leverages industry-standard tools to ensure robust, maintainable, and scalable test automation.

## ✨ Features

- **API Testing**: Comprehensive REST API testing with REST Assured
- **User Registration Tests**: Complete user registration workflow with validation
- **User Login Tests**: Authentication and token generation testing
- **Admin Operations**: Admin login and user approval workflows
- **JSON Schema Validation**: Response validation against predefined JSON schemas
- **Database Integration**: Direct MySQL database connectivity for data verification
- **Test Data Generation**: Random test data generation using Java Faker
- **Allure Reporting**: Detailed test execution reports with Allure
- **TestNG Framework**: Organized test execution with TestNG annotations and priorities
- **Request Builders**: Reusable request builder pattern for API calls
- **Payload Builders**: Clean payload construction using JSON objects

## 🛠 Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Java** | 21 | Programming Language |
| **Maven** | Latest | Build Management |
| **REST Assured** | 6.0.0 | API Testing Library |
| **TestNG** | 7.12.0 | Test Management Framework |
| **JSON Schema Validator** | 6.0.0 | Response Validation |
| **MySQL Connector** | 9.7.0 | Database Connectivity |
| **Gson** | 2.14.0 | JSON Processing |
| **JSON Simple** | 1.1.1 | JSON Handling |
| **Java Faker** | 1.0.2 | Test Data Generation |
| **Allure TestNG** | 2.35.3 | Test Reporting |

## 📦 Prerequisites

Before setting up this project, ensure you have the following installed:

- **Java Development Kit (JDK)**: Version 21 or higher
- **Maven**: Version 3.6.0 or higher
- **MySQL Server**: Version 5.7 or higher
- **Git**: For version control
- **IDE**: IntelliJ IDEA or Eclipse (recommended)

## 📁 Project Structure

```
restAssured3rdGroup2026/
├── src/
│   ├── main/
│   │   └── java/org/example/
│   │       └── Main.java                    # Main entry point
│   └── test/
│       ├── java/
│       │   ├── commons/
│       │   │   └── Paths.java               # Configuration constants (BASE_URL, DB credentials)
│       │   ├── requestBuilder/
│       │   │   ├── UserRequestBuilder.java  # User registration & login requests
│       │   │   └── AdminRequestBuilder.java # Admin login & approval requests
│       │   ├── payloadBuilder/
│       │   │   └── UserPayload.java         # Payload construction methods
│       │   ├── utils/
│       │   │   └── DatabaseConnection.java  # MySQL database utilities
│       │   ├── basicTests/
│       │   │   └── UserLoginTest.java       # Basic login test cases
│       │   ├── userTests/
│       │   │   └── userRegistrationTest.java # Complete registration workflow tests
│       │   └── test.java                     # Additional test cases
│       └── resources/
│           └── schemas/
│               └── register_user_schema.json # JSON schema for response validation
├── pom.xml                                   # Maven configuration
├── .gitignore                                # Git ignore rules
├── allure-results/                           # Allure test reports
├── target/                                   # Maven build output
└── README.md                                 # This file
```

## 🚀 Setup & Installation

### 1. Clone the Repository

```bash
git clone https://github.com/Nkosikk/restAssured3rdGroup2026.git
cd restAssured3rdGroup2026
```

### 2. Install Dependencies

```bash
mvn clean install
```

This command:
- Downloads all required dependencies
- Compiles the project
- Runs any existing tests

### 3. Verify Installation

```bash
mvn -v
java -version
```

Expected output:
- Maven version 3.6.0 or higher
- Java version 21 or higher

## ⚙️ Configuration

### API Configuration

Update the `src/test/java/commons/Paths.java` file with your API endpoints:

```java
public static final String BASE_URL = "https://ndosiautomation.co.za";
public static final String JSON_SCHEMA_PATH = "src/test/resources/schemas/";
```

### Database Configuration

Update the database credentials in `src/test/java/commons/Paths.java`:

```java
public static final String DB_URL = "jdbc:mysql://YOUR_HOST:3306/YOUR_DATABASE";
public static final String DB_USERNAME = "YOUR_USERNAME";
public static final String DB_PASSWORD = "YOUR_PASSWORD";
```

**Example with local MySQL:**
```java
public static final String DB_URL = "jdbc:mysql://localhost:3306/ndosian6b8b7_teaching";
public static final String DB_USERNAME = "root";
public static final String DB_PASSWORD = "your_password";
```

**⚠️ Security Note**: Store sensitive credentials in environment variables or secure vaults in production environments.

### Admin Credentials

Update admin credentials in `src/test/java/requestBuilder/AdminRequestBuilder.java`:

```java
static public String adminUsername = "admin@gmail.com";
static public String adminPassword = "@12345678";
```

### Group ID Configuration

Update the group ID in `src/test/java/userTests/userRegistrationTest.java`:

```java
groupId = "0d4364c2-3476-44dc-abfb-cc901b254ef2";
```

## 🧪 Running Tests

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=userRegistrationTest
```

### Run Specific Test Method

```bash
mvn test -Dtest=UserLoginTest#testUserLogin
```

### Run Tests with Maven Verbose Output

```bash
mvn test -X
```

### Run Tests with Detailed Logging

Tests are configured to log all requests and responses:
- Request headers, body, and method
- Response status, headers, and body
- Execution time

## 📝 Test Cases

### 1. User Registration Test (`userRegistrationTest.java`)

Complete user registration workflow with admin approval:

**Test Flow:**
1. Generate random user data (firstName, lastName, email, password)
2. Register a new user via API
3. Admin logs in
4. Admin approves the newly registered user
5. Approved user logs in successfully

**Key Test Cases:**

| Test Name | Priority | Expected Status | Description |
|-----------|----------|-----------------|-------------|
| `userRegistrationTest()` | 1 | 201 Created | Validates successful user registration |
| `testAdminLogin()` | 2 | 200 OK | Validates admin authentication |
| `testUserApproval()` | 3 | 200 OK | Validates user approval workflow |
| `testUserLoginAfterApproval()` | 4 | 200 OK | Validates approved user can login |
| `userRegistrationSchemaValidationTest()` | - | - | Validates response against JSON schema |

**Sample Test Execution:**
```bash
mvn test -Dtest=userRegistrationTest
```

### 2. Basic Login Test (`UserLoginTest.java`)

Simple user authentication workflow:

**Test Flow:**
1. Send login request with email and password
2. Extract authentication token from response
3. Verify login success response

**Test Case:**
- `testUserLogin()` - Validates user authentication and token generation

**Sample Test Execution:**
```bash
mvn test -Dtest=UserLoginTest#testUserLogin
```

## 🔧 Key Components

### Request Builders

Request builders encapsulate API interactions and provide clean interfaces for tests.

#### UserRequestBuilder

Handles all user-related API requests:

```java
// User Registration
Response response = UserRequestBuilder.userRegistration(
    "John",                                    // firstName
    "Doe",                                     // lastName
    "john.doe@example.com",                    // email
    "SecurePassword123!",                      // password
    "0d4364c2-3476-44dc-abfb-cc901b254ef2"    // groupId
);

// User Login
Response response = UserRequestBuilder.userLogin(
    "john.doe@example.com",
    "SecurePassword123!"
);

// Extract user ID from response
String userId = response.jsonPath().getString("data.id");
```

#### AdminRequestBuilder

Handles admin operations:

```java
// Admin Login (uses UserRequestBuilder internally)
Response response = AdminRequestBuilder.adminLogin();

// Get admin token
String adminToken = AdminRequestBuilder.adminToken;

// Approve a user
Response approval = AdminRequestBuilder.approveUser();
```

### Payload Builders

Payload builders construct clean JSON payloads using JSONObject:

#### UserPayload

```java
// User Registration Payload
JSONObject registrationPayload = UserPayload.registerUserPayload(
    "John",
    "Doe",
    "john@example.com",
    "Password123!",
    "group-id"
);
// Result: {"firstName":"John", "lastName":"Doe", "email":"john@example.com", ...}

// User Login Payload
JSONObject loginPayload = UserPayload.userLoginPayload(
    "john@example.com",
    "Password123!"
);
// Result: {"email":"john@example.com", "password":"Password123!"}
```

### Database Utilities

Database utilities provide MySQL connectivity for data verification:

#### DatabaseConnection

```java
// Connect to database and fetch credentials
DatabaseConnection.dbConnection("admin@gmail.com");

// Access fetched credentials
String email = DatabaseConnection.getEmailAddress;
String password = DatabaseConnection.getPassword;

// Use in login
UserRequestBuilder.userLogin(email, password);
```

**Database Query:**
```sql
SELECT * FROM RestAssuredLogins WHERE email = 'admin@gmail.com'
```

## 📊 Test Reporting

### Generate Allure Reports

Generate interactive HTML reports with execution history:

```bash
# Run tests
mvn test

# Generate and serve Allure report
mvn allure:serve
```

This opens an interactive Allure report in your browser showing:
- **Overview**: Pass/fail statistics and execution timeline
- **Tests**: Detailed results for each test case
- **Behaviors**: Test categorization and grouping
- **Packages**: Package-level statistics
- **Graphs**: Execution trends and duration analysis

### Accessing Reports

Test results are generated in: `allure-results/`

Reports include:
- Detailed logs for each test
- Request/response snapshots
- Execution duration
- Screenshots (if configured)
- Failure reasons and stack traces

## 💾 Database Integration

### Features

The project includes direct MySQL database connectivity for:
- **Data Verification**: Validate test data was correctly stored
- **Credential Retrieval**: Fetch user credentials for login tests
- **Query Execution**: Run custom SQL queries against test database

### Database Configuration

Connection details configured in `commons/Paths.java`:
- Database URL
- Username
- Password
- Database name

### Example Usage

```java
// Setup database connection with user email
DatabaseConnection.dbConnection("test@example.com");

// Retrieve stored credentials
String emailFromDB = DatabaseConnection.getEmailAddress;
String passwordFromDB = DatabaseConnection.getPassword;

// Use credentials for login test
Response loginResponse = UserRequestBuilder.userLogin(emailFromDB, passwordFromDB);
```

### Database Table Structure

**Table**: RestAssuredLogins

| Column | Type | Description |
|--------|------|-------------|
| email | VARCHAR(255) | User email address |
| password | VARCHAR(255) | User password |

## 🌐 API Endpoints

### User Management

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| POST | `/APIDEV/register` | Register new user | firstName, lastName, email, password, confirmPassword, groupId | User object with ID |
| POST | `/APIDEV/login` | User authentication | email, password | Token and user data |

### Admin Operations

| Method | Endpoint | Description | Headers | Response |
|--------|----------|-------------|---------|----------|
| POST | `/APIDEV/login` | Admin login | Content-Type: application/json | Admin token |
| PUT | `/APIDEV/admin/users/{userId}/approve` | Approve user | Authorization: Bearer {token} | Success message |

### Response Format

All API responses follow this format:

```json
{
  "success": true,
  "message": "Operation successful",
  "data": {
    "id": "uuid",
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "groupId": "group-uuid",
    "groupName": "Group Name",
    "approvalStatus": "pending",
    "createdAt": "2026-07-23T18:07:59"
  }
}
```

## 📌 Best Practices Implemented

### 1. DRY Principle (Don't Repeat Yourself)
- Reusable request builders
- Centralized payload construction
- Shared configuration

### 2. Builder Pattern
- Request builders encapsulate API logic
- Clean, readable test code
- Easy maintenance and updates

### 3. Centralized Configuration
- Single source of truth in `Paths.java`
- Easy environment switching
- Simplified credential management

### 4. Test Data Generation
- Java Faker for realistic test data
- Unique email generation for each run
- Random firstName and lastName

### 5. Comprehensive Logging
- Full request/response logging with `.log().all()`
- Response content captured for debugging
- Easy issue identification

### 6. Error Handling
- Try-catch blocks for database operations
- Graceful connection handling
- Clear error messages

### 7. Test Organization
- Logical test grouping by functionality
- Priority-based execution with `@Test(priority = n)`
- Clear test naming conventions

### 8. Schema Validation
- Contract testing with JSON schemas
- Response structure validation
- Early detection of API changes

### 9. Separation of Concerns
- Controllers (RequestBuilders)
- Models (PayloadBuilders)
- Utilities (DatabaseConnection)
- Configuration (Paths)

## 🧠 Testing Scenarios

### Scenario 1: Complete User Registration Flow

```java
// 1. Register user
Response registration = UserRequestBuilder.userRegistration(
    firstName, lastName, email, password, groupId
);
Assert.assertEquals(registration.getStatusCode(), 201);

// 2. Admin approves user
AdminRequestBuilder.adminLogin();
Response approval = AdminRequestBuilder.approveUser();
Assert.assertTrue(approval.jsonPath().getBoolean("success"));

// 3. Approved user logs in
Response login = UserRequestBuilder.userLogin(email, password);
Assert.assertEquals(login.getStatusCode(), 200);
String token = login.jsonPath().getString("data.token");
```

### Scenario 2: Schema Validation

```java
// Register user
Response response = UserRequestBuilder.userRegistration(
    firstName, lastName, email, password, groupId
);

// Validate against schema
String schemaPath = Paths.JSON_SCHEMA_PATH + "register_user_schema.json";
response.then()
    .assertThat()
    .body(JsonSchemaValidator.matchesJsonSchema(new java.io.File(schemaPath)));
```

### Scenario 3: Database Verification

```java
// Register user
UserRequestBuilder.userRegistration(firstName, lastName, email, password, groupId);

// Verify in database
DatabaseConnection.dbConnection(email);
Assert.assertEquals(DatabaseConnection.getEmailAddress, email);
```

## 🐛 Troubleshooting

### Common Issues

#### 1. Database Connection Failed

**Error**: `java.sql.SQLException: Cannot get a connection, pool error`

**Solution**:
- Verify MySQL server is running
- Check database credentials in `Paths.java`
- Verify database and table exist
- Test connection manually: `mysql -h HOST -u USER -p DATABASE`

#### 2. Test Fails with 401 Unauthorized

**Error**: `Expected status code <200> but was <401>`

**Solution**:
- Verify admin credentials in `AdminRequestBuilder.java`
- Check if authorization token is properly extracted
- Verify API endpoint is correct in `Paths.java`

#### 3. Test Data Not Unique

**Error**: `Response status is <400>, expected <201>`

**Solution**:
- Email already exists in database
- Use Faker to generate unique emails
- Clear test data before running tests

#### 4. JSON Schema Validation Fails

**Error**: `Schema validation failed`

**Solution**:
- Verify schema file exists at `src/test/resources/schemas/`
- Check schema format is valid JSON
- Compare actual response with schema definition

#### 5. Maven Dependency Issues

**Error**: `Could not find artifact`

**Solution**:
```bash
mvn clean install -U  # Force update of dependencies
mvn dependency:resolve  # Resolve all dependencies
```

### Enable Debug Logging

Add to your test class:
```java
RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
```

## 🚦 CI/CD Integration

### GitHub Actions Example

```yaml
name: API Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up Java
        uses: actions/setup-java@v2
        with:
          java-version: '21'
      - name: Run tests
        run: mvn clean test
      - name: Generate Allure Report
        run: mvn allure:report
```

## 📚 Additional Resources

- [REST Assured Documentation](https://rest-assured.io/)
- [TestNG Documentation](https://testng.org/)
- [Allure Framework](https://docs.qameta.io/allure/)
- [JSON Schema Validator](https://everymansoftware.com/java-json-schema-validator/)

## 📧 Support

For questions, issues, or contributions:
1. Check existing GitHub issues
2. Create a new issue with detailed description
3. Include test logs and error messages
4. Provide steps to reproduce

## 📄 License

This project is part of the Group 3 automation testing initiative.

---

**Last Updated**: July 23, 2026  
**Project Version**: 1.0-SNAPSHOT  
**Maintained By**: Automation Team  
**Repository**: https://github.com/Nkosikk/restAssured3rdGroup2026
