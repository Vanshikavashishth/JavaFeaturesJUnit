# Java 8 Features + JUnit 5 Assignment
This repository contains solutions and unit tests for ~~Java 8~~ Java 21 feature-based using **Streams, Lambda Expressions, Optional, and JUnit 5**.
The project follows a modular structure with proper separation of **model**, **service**, and **test** layers.

<img width="93" height="28" alt="image" src="https://github.com/user-attachments/assets/f9b3c371-f791-45d6-9494-8e4934a9257d" /><img width="77" height="28" alt="image" src="https://github.com/user-attachments/assets/53526e9f-54bc-4554-8b3b-724ab7e1a53e" />


### Technology Used
- ~~Java 8~~ Java 21 _(because Java 8 is way too old)_
- Maven _(for simpler projects `gradle` is better since it is lightweight)_
- JUnit 5
- Stream API
- Lambda Expressions
- Functional Interfaces
- Optional

### Folder Structure
```bash
├── pom.xml
├── src
│   ├── main
│   │   └── java
│   │       └── org
│   │           └── example
│   │               ├── model
│   │               │   ├── Employee.java
│   │               │   ├── Order.java
│   │               │   ├── Product.java
│   │               │   └── User.java
│   │               └── service
│   │                   ├── EmployeeService.java
│   │                   ├── OrderService.java
│   │                   ├── ProductService.java
│   │                   └── UserRepository.java
│   └── test
│       └── java
│           └── org
│               └── example
│                   └── service
│                       ├── EmployeeServiceTest.java
│                       ├── OrderServiceTest.java
│                       ├── ProductServiceTest.java
│                       └── UserRepositoryTest.java
└── target
    ├── classes
    │   └── org
    │       └── example
    │           ├── model
    │           │   ├── Employee.class
    │           │   ├── Order.class
    │           │   ├── Product.class
    │           │   └── User.class
    │           └── service
    │               ├── EmployeeService.class
    │               ├── OrderService.class
    │               ├── ProductService.class
    │               └── UserRepository.class
    ├── generated-sources
    │   └── annotations
    ├── generated-test-sources
    │   └── test-annotations
    ├── maven-status
    │   └── maven-compiler-plugin
    │       ├── compile
    │       │   └── default-compile
    │       │       ├── createdFiles.lst
    │       │       └── inputFiles.lst
    │       └── testCompile
    │           └── default-testCompile
    │               ├── createdFiles.lst
    │               └── inputFiles.lst
    ├── surefire-reports
    │   ├── org.example.service.EmployeeServiceTest.txt
    │   ├── org.example.service.OrderServiceTest.txt
    │   ├── org.example.service.ProductServiceTest.txt
    │   ├── org.example.service.UserRepositoryTest.txt
    │   ├── TEST-org.example.service.EmployeeServiceTest.xml
    │   ├── TEST-org.example.service.OrderServiceTest.xml
    │   ├── TEST-org.example.service.ProductServiceTest.xml
    │   └── TEST-org.example.service.UserRepositoryTest.xml
    └── test-classes
        └── org
            └── example
                └── service
                    ├── EmployeeServiceTest.class
                    ├── OrderServiceTest.class
                    ├── ProductServiceTest.class
                    └── UserRepositoryTest.class

34 directories, 37 files
```

### Module Functionality
This project is organized into two main layers:
- **model** -> Represents data structures (POJO classes)
- **service** -> Contains business logic using Java Streams, Lambda, and Optional
Each module implements a specific Java feature.


#### 1. Employee Module
Related files are
```
model/Employee.java  
service/EmployeeService.java  
service/EmployeeServiceTest.java
```
**Purpose:** Demonstrates the use of _Stream API_ for filtering and mapping data.
Functionalities
- Stores employee name and salary
- Filters employees with salary greater than ₹50,000
- Converts filtered employees into a list of names

#### 2. Product Module
Related files are
```
model/Product.java  
service/ProductService.java  
service/ProductServiceTest.java
```
**Purpose:** Demonstrates the use of _Lambda Expressions_ and _Functional interfaces_
Functionalities
- Stores product anme and price
- Applies discount using a dynamic lambda function
- Supports configurable discount logic

#### 3. User Module
Related files are
```
model/User.java  
service/UserRepository.java  
service/UserRepositoryTest.java
```
**Purpose:** Demonstrate safe object handling using _Optional_
Functionalities
- Stores users in memory using HashMap
- Retrieves user by ID
- Returns `Optional<User>` to avoid null pointer exceptions

#### 4. Order Module
Related files are
```bash
model/Order.java  
service/OrderService.java  
service/OrderServiceTest.java
```
**Purpose:** Demonstrates aggregation and filtering using _Streams_
Functionalities
- Stores order ID and price
- Calculates total order value
- Filters orders above a specified threshold

## Testing
Each service is fully tested using **JUnit 5**.
Test coverage includes:
- Normal cases
- Edge Cases
- Exception Handling
- Empty input handling

Example test:
```java
assertEquals(54000, result.get(0));
```

#### Running the tests
Clone the repository and just run

```
mvn clean install
mvn clean test
```

This project marks the completion of part 1/2 of the assignments related to JUnit
