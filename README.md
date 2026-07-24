# 🚀 Wipro JFD Talent Next Program

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Wipro](https://img.shields.io/badge/Wipro-Training-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-In%20Progress-yellow?style=for-the-badge)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![MySQL](https://img.shields.io/badge/Oracle-SQL-F80000?style=for-the-badge&logo=oracle&logoColor=white)

A collection of Java exercises, practice solutions, and mini-projects completed as part of the **Wipro JFD (Java Full Stack Developer) Talent Next Program** training.

---

## 📁 Repository Structure

```
Wipro/
├── Milestone_1/
│   ├── 01_Java Fundamentals/
│   │   ├── Topics to learn/
│   │   │   ├── Language Basics/              # Core Java syntax & fundamentals (3 solutions)
│   │   │   ├── Flow Control Statements/      # if-else, loops, switch (17 solutions)
│   │   │   └── Arrays/                       # Array operations & manipulations (14 solutions)
│   │   └── Mini - Project/
│   │       └── Project.java                  # Employee Management System
│   ├── 03_OOPS_Inheritance/
│   │   ├── Assignments/
│   │   │   ├── Classes and Objects/          # OOP basics: classes, constructors (2 solutions)
│   │   │   ├── Encapsulation_Abstraction/    # Encapsulation & abstraction (Author, Book, Solution1)
│   │   │   ├── Inheritance/                  # Inheritance hierarchy (Person → Employee) (4 files)
│   │   │   ├── Polymorphism/                 # Method overloading & overriding (2 solutions)
│   │   │   ├── String StringBuffer/          # String & StringBuffer operations (10 solutions)
│   │   │   ├── StringJoiner class/           # StringJoiner utility class (2 solutions)
│   │   │   └── Optional class/               # Java Optional API (3 solutions)
│   │   └── Mini Project/
│   │       ├── Video.java                    # Video entity class
│   │       ├── VideoStore.java               # Store logic & inventory management
│   │       └── VideoLauncher.java            # CLI launcher / main entry point
│   ├── 05_Abstraction_Packages_Exception Handling/
│   │   ├── Topics to learn/
│   │   │   ├── Abstract Classes/             # Abstract class design (1 solution)
│   │   │   ├── interfaces/                   # Interface implementation with packages (4 solutions)
│   │   │   ├── Interfaces-new features/      # Default & static interface methods (2 solutions)
│   │   │   ├── packages/                     # Java package structure (4 solutions)
│   │   │   └── Exception Handling/           # try-catch, custom exceptions (5 solutions)
│   │   └── Mini Project/
│   │       └── src/com/mile1/               # Student management with packages & exceptions
│   │           ├── bean/Student.java
│   │           ├── service/
│   │           ├── exception/
│   │           └── main/StudentMain.java
│   ├── 06_Wrapper Classes/
│   │   └── Topics to learn/
│   │       └── Solution1.java – Solution4.java  # Autoboxing, unboxing, parsing (4 solutions)
│   ├── 07_IO Streams/
│   │   ├── Topics to learn/
│   │   │   ├── IO Operations/                # File read/write with streams (3 solutions)
│   │   │   └── Object Serialization/         # Object serialization & deserialization (1 solution)
│   │   └── Mini Project/
│   │       └── EmployeeManagementSystem.java # File-based employee CRUD
│   └── 08_Collection/
│       ├── Topics to learn/
│       │   ├── List/                         # ArrayList operations (7 solutions)
│       │   ├── Set/                          # HashSet, TreeSet (4 solutions)
│       │   ├── Map/                          # HashMap, TreeMap (6 solutions)
│       │   ├── Lambda Expressions/           # Lambda syntax & usage (4 solutions)
│       │   ├── Functional Interface/         # Predicate, Function, Consumer (8 solutions)
│       │   ├── Method Reference/             # Static & instance method refs (3 solutions)
│       │   ├── Stream API/                   # filter, map, reduce, collect (3 solutions)
│       │   └── Date Time API/               # LocalDate, LocalTime, Period (6 solutions)
│       └── Mini Project/
│           ├── Collect_Unique_Symbols_From_Set_of_Cards.java
│           ├── Collect_and_Group_Cards.java
│           ├── Manage_Employee_Details.java
│           ├── Set_of_Boxes.java
│           ├── String_Operations.java
│           └── String_Operations_With_ArrayList.java
└── Milestone_2/
    ├── 01_JUnit/
    │   ├── Topics to learn/
    │   │   ├── Assert methods and annotations/ # Assert methods & JUnit annotations (Maven project)
    │   │   ├── Junit with Eclipse/             # JUnit setup with Eclipse (Maven project)
    │   │   └── Test Suite/                     # Test suites & grouped test execution (Maven project)
    │   └── Mini - Project/
    │       └── src/                            # Student Grade Calculator with JUnit tests
    │           ├── main/.../model/             # Student.java, GradeCalculator.java
    │           ├── main/.../exception/         # Custom exceptions (NullMarks, NullName, NullStudent)
    │           └── test/.../test/              # StudentGradeTest.java
    ├── 02_Multithreading I II/
    │   ├── Topics to learn/
    │   │   ├── Thread Creation/                # Thread creation via Thread class (2 solutions)
    │   │   └── Thread Control And Priorites/   # Thread priorities, sleep, join (3 solutions)
    │   └── Mini Project/
    │       └── HareTortoiseRace.java           # Hare & Tortoise race simulation with threads
    └── 03_RDBMS  SQL  JDBC/
        ├── Topics to learn/
        │   ├── DDL/                            # CREATE, ALTER, DROP statements (3 scripts)
        │   ├── DML/                            # INSERT, UPDATE, DELETE operations (9 scripts)
        │   ├── Select Statement/               # SELECT queries & projections (4 scripts)
        │   ├── Restricting and Sorting Data/   # WHERE, ORDER BY, BETWEEN, LIKE (14 scripts)
        │   ├── Establishing Connection/        # JDBC connection setup (2 solutions)
        │   ├── Executing Query & Processing Results/  # Statement & ResultSet (2 solutions)
        │   ├── Using PreparedStatement & MetaData objects/  # PreparedStatement & metadata (5 solutions)
        │   └── Using CallableStatement and Transactions/    # Stored procedures & transactions (2 files)
        └── Mini project/
            ├── sql/create_table.sql            # UserDetails table DDL + seed data
            └── src/com/wipro/jdbc/            # JDBC CRUD operations (11 scenarios)
                ├── DBConnection.java          # Connection utility
                ├── UserBean.java              # POJO entity
                └── Scenario1.java – Scenario11.java  # Query, update, insert operations
```

---

## 🗂️ Milestone 1 — Java Fundamentals

### 📌 Topics Covered

| Topic | Files | Description |
|-------|-------|-------------|
| Language Basics | `Solution1.java` – `Solution3.java` | Variables, data types, operators, type casting |
| Flow Control Statements | `Solution1.java` – `Solution17.java` | if-else, switch, for, while, do-while loops |
| Arrays | `Solution1.java` – `Solution14.java` | 1D arrays, searching, sorting, traversal |

---

### 🏆 Mini Project — Employee Management System

**File:** `Milestone_1/01_Java Fundamentals/Mini - Project/Project.java`

A command-line Java application that retrieves and displays employee information based on an **Employee ID** passed as a command-line argument.

#### Features
- 👤 Lookup employee by Employee Number
- 📋 Displays: Employee Name, Department, Designation, and Net Salary
- 💰 Calculates **Net Salary** = Basic + HRA + DA − Income Tax
- 🏷️ Resolves designation from character codes (`e`, `c`, `k`, `r`, `m`)
- 🔢 Calculates **DA** (Dearness Allowance) based on designation level

#### Employee Data
| Designation Code | Role | DA |
|---|---|---|
| `e` | Engineer | ₹20,000 |
| `c` | Consultant | ₹32,000 |
| `k` | Clerk | ₹12,000 |
| `r` | Receptionist | ₹15,000 |
| `m` | Manager | ₹40,000 |

#### How to Run
```bash
javac Project.java
java Project 1001
```

#### Sample Output
```
Emp No.    Emp Name        Department      Designation     Salary
1001       Ashish          R&D             Engineer        45000
```

---

## 🗂️ Milestone 1 — OOPS & Inheritance

### 📌 Topics Covered

| Topic | Files | Description |
|-------|-------|-------------|
| Classes and Objects | `Solution1.java` – `Solution2.java` | Class design, constructors, object instantiation |
| Encapsulation & Abstraction | `Author.java`, `Book.java`, `Solution1.java` | Getters/setters, access modifiers, abstract classes |
| Inheritance | `Person.java`, `Employee.java`, `Solution1.java`, `TestEmployee.java` | Single & multilevel inheritance, `super` keyword |
| Polymorphism | `Solution1.java` – `Solution2.java` | Method overloading & runtime polymorphism |
| String & StringBuffer | `Solution1.java` – `Solution10.java` | String manipulation, StringBuilder, StringBuffer |
| StringJoiner Class | `Solution1.java` – `Solution2.java` | Delimiter-based string joining with `StringJoiner` |
| Optional Class | `solution1.java` – `solution3.java` | Null-safe value handling with `Optional<T>` |

---

### 🏆 Mini Project — Video Store Management System

**Files:** `Milestone_1/03_OOPS_Inheritance/Mini Project/`

A command-line Video Store application built using OOP principles — demonstrating classes, encapsulation, and object composition.

#### Features
- 📼 Add videos to the store inventory
- 📤 Check out a video by name
- 📥 Return a checked-out video
- ⭐ Rate a video (1–5 stars)
- 📋 List all videos with their availability and ratings

#### How to Run
```bash
cd "Milestone_1/03_OOPS_Inheritance/Mini Project"
javac Video.java VideoStore.java VideoLauncher.java
java VideoLauncher
```

#### Sample Menu
```
MAIN MENU
===================================
1. Add Video
2. Check Out Video
3. Return Video
4. Receive Rating
5. List Inventory
6. Exit
===================================
Enter your choice (1..6):
```

---

## 🗂️ Milestone 1 — Abstraction, Packages & Exception Handling

### 📌 Topics Covered

| Topic | Files | Description |
|-------|-------|-------------|
| Abstract Classes | `TestCompartment.java` | Abstract class & concrete subclass design |
| Interfaces | `live/`, `music/` packages | Interface implementation across packages |
| Interfaces — New Features | `Solution1.java` – `Solution2.java` | Default & static interface methods (Java 8+) |
| Packages | `solution1/` – `solution4/` | Organizing code using Java packages |
| Exception Handling | `Solution1.java` – `Solution5.java` | try-catch-finally, custom exceptions, multi-catch |

---

### 🏆 Mini Project — Student Management System

**Files:** `Milestone_1/05_Abstraction_Packages _Exception Handling/Mini Project/src/com/mile1/`

A structured Java application demonstrating **package architecture**, **custom exceptions**, and **service-layer design**.

#### Package Structure
```
com.mile1
├── bean/       → Student.java (POJO / entity)
├── service/    → Business logic layer
├── exception/  → Custom exception classes
└── main/       → StudentMain.java (entry point)
```

#### Features
- 🎓 Student entity with encapsulated fields
- 🔒 Custom exceptions for validation
- 📦 Proper Java package organization
- 🧩 Separation of concerns (bean / service / exception / main)

#### How to Run
```bash
cd "Milestone_1/05_Abstraction_Packages _Exception Handling/Mini Project"
javac -sourcepath src -d out src/com/mile1/main/StudentMain.java
java -cp out com.mile1.main.StudentMain
```

---

## 🗂️ Milestone 1 — Wrapper Classes

### 📌 Topics Covered

| Topic | Files | Description |
|-------|-------|-------------|
| Wrapper Classes | `Solution1.java` – `Solution4.java` | Autoboxing, unboxing, `Integer`/`Double` parsing, `Character` utilities |

---

## 🗂️ Milestone 1 — IO Streams

### 📌 Topics Covered

| Topic | Files | Description |
|-------|-------|-------------|
| IO Operations | `Solution1.java` – `Solution3.java` | File read/write using `FileReader`, `FileWriter`, `BufferedReader` |
| Object Serialization | `Solution1.java` | Serializing & deserializing objects with `ObjectOutputStream` |

---

### 🏆 Mini Project — Employee Management System (File-Based)

**File:** `Milestone_1/07_IO Streams/Mini Project/EmployeeManagementSystem.java`

A file-based employee management system using Java IO Streams for persistent data storage.

#### Features
- 💾 Persist employee records to a file
- 📖 Read and display employee data from file
- 🔄 Object serialization for saving/loading employee objects

#### How to Run
```bash
cd "Milestone_1/07_IO Streams/Mini Project"
javac EmployeeManagementSystem.java
java EmployeeManagementSystem
```

---

## 🗂️ Milestone 1 — Collections, Lambdas & Stream API

### 📌 Topics Covered

| Topic | Files | Description |
|-------|-------|-------------|
| List | `Solution1.java` – `Solution7.java` | `ArrayList`, `LinkedList`, sorting, iterating |
| Set | `Solution1.java` – `Solution4.java` | `HashSet`, `TreeSet`, uniqueness, set operations |
| Map | `Solution1.java` – `Solution6.java` | `HashMap`, `TreeMap`, key-value operations |
| Lambda Expressions | `solution1.java` – `solution4.java` | Lambda syntax, `Comparator`, inline logic |
| Functional Interface | `solution1.java` – `solution8.java` | `Predicate`, `Function`, `Consumer`, `Supplier` |
| Method Reference | `solution1.java` – `solution3.java` | Static, instance & constructor method references |
| Stream API | `solution1.java` – `solution3.java` | `filter`, `map`, `reduce`, `collect`, `sorted` |
| Date & Time API | `solution1.java` – `solution6.java` | `LocalDate`, `LocalTime`, `LocalDateTime`, `Period`, `Duration` |

---

### 🏆 Mini Projects — Collections Showcase

**Files:** `Milestone_1/08_Collection/Mini Project/`

A set of mini-programs demonstrating real-world use of Collections, Streams, and Lambdas.

| File | Description |
|------|-------------|
| `Collect_Unique_Symbols_From_Set_of_Cards.java` | Extract unique symbols from a card deck using `Set` |
| `Collect_and_Group_Cards.java` | Group cards by suit using `Map` and `Collectors.groupingBy` |
| `Manage_Employee_Details.java` | Filter & sort employees using Stream API |
| `Set_of_Boxes.java` | Manage a collection of boxes with custom sorting |
| `String_Operations.java` | String transformations using Stream API |
| `String_Operations_With_ArrayList.java` | ArrayList-based string processing with lambdas |

---

## 🗂️ Milestone 2 — JUnit Testing

### 📌 Topics Covered

| Topic | Type | Description |
|-------|------|-------------|
| JUnit with Eclipse | Maven project | JUnit 5 setup, basic test creation & execution in Eclipse |
| Assert Methods & Annotations | Maven project | `assertEquals`, `assertArrayEquals`, `@Test`, `@BeforeEach`, `@AfterEach` |
| Test Suite | Maven project | Grouping tests with `@Suite`, `@SelectClasses`, running multiple test classes |

---

### 🏆 Mini Project — Student Grade Calculator

**Files:** `Milestone_2/01_JUnit/Mini - Project/`

A Maven-based project that calculates student grades with comprehensive JUnit 5 test coverage, demonstrating **test-driven development** principles.

#### Package Structure
```
com.mile1
├── model/       → Student.java, GradeCalculator.java
├── exception/   → NullMarksArrayException, NullNameException, NullStudentException
└── test/        → StudentGradeTest.java
```

#### Features
- 🎓 Grade calculation based on student marks
- 🧪 Custom exception handling for null inputs
- ✅ JUnit 5 test cases for validation
- 📦 Maven project structure with `pom.xml`

#### How to Run
```bash
cd "Milestone_2/01_JUnit/Mini - Project"
mvn test
```

---

## 🗂️ Milestone 2 — Multithreading

### 📌 Topics Covered

| Topic | Files | Description |
|-------|-------|-------------|
| Thread Creation | `RandomColour.java`, `ThreadNames.java` | Creating threads by extending `Thread`, overriding `run()` |
| Thread Control & Priorities | `DelayThread.java`, `EvenOddThread.java`, `ThreadPriorityDemo.java` | `sleep()`, `setPriority()`, `MIN_PRIORITY` / `MAX_PRIORITY`, synchronized output |

---

### 🏆 Mini Project — Hare & Tortoise Race Simulation

**File:** `Milestone_2/02_Multithreading I II/Mini Project/HareTortoiseRace.java`

A multithreaded simulation of the classic Hare and Tortoise race, demonstrating **thread creation**, **priority management**, and **volatile shared state**.

#### Features
- 🐇 Hare thread with `MAX_PRIORITY` — sleeps after 60 meters
- 🐢 Tortoise thread with `MIN_PRIORITY` — steady progress
- 🏁 Race ends when either reaches 100 meters
- ⚡ Uses `volatile` boolean for thread-safe race completion

#### How to Run
```bash
cd "Milestone_2/02_Multithreading I II/Mini Project"
javac HareTortoiseRace.java
java HareTortoiseRace
```

#### Sample Output
```
Race Started...

Hare ran 1 meters
Tortoise ran 1 meters
...
Hare is sleeping for 1000 milliseconds...
Tortoise ran 61 meters
...
Tortoise wins the race!
```

---

## 🗂️ Milestone 2 — RDBMS, SQL & JDBC

### 📌 Topics Covered

#### SQL Topics

| Topic | Files | Description |
|-------|-------|-------------|
| DDL | `1.sql` – `3.sql` | `CREATE TABLE`, `ALTER TABLE`, `DROP TABLE` |
| DML | `1.sql` – `9.sql` | `INSERT`, `UPDATE`, `DELETE` operations |
| SELECT Statement | `1.sql` – `4.sql` | Basic `SELECT`, column aliases, expressions |
| Restricting & Sorting Data | `1.sql` – `14.sql` | `WHERE`, `ORDER BY`, `BETWEEN`, `LIKE`, `IN`, `AND/OR` |

#### JDBC Topics

| Topic | Files | Description |
|-------|-------|-------------|
| Establishing Connection | `Solution1.java` – `Solution2.java` | JDBC `DriverManager`, `Connection` setup with Oracle |
| Executing Query & Processing Results | `Solution1.java` – `Solution2.java` | `Statement`, `ResultSet`, query execution |
| PreparedStatement & MetaData | `1.java` – `5.java` | Parameterized queries, `DatabaseMetaData`, `ResultSetMetaData` |
| CallableStatement & Transactions | `CalculateNetSalary.sql`, `EmployeeNetSalary.java` | Stored procedures, transaction management |

---

### 🏆 Mini Project — Basic JDBC Operations

**Files:** `Milestone_2/03_RDBMS  SQL  JDBC/Mini project/`

A comprehensive JDBC project with **11 scenarios** demonstrating real-world database operations against an Oracle `UserDetails` table.

#### Project Structure
```
Mini project/
├── sql/
│   └── create_table.sql       ← DDL + seed data (run first)
└── src/com/wipro/jdbc/
    ├── DBConnection.java      ← JDBC connection utility
    ├── UserBean.java          ← POJO entity
    └── Scenario1–11.java      ← Individual CRUD scenarios
```

#### Scenario Summary

| # | Method | Operation |
|---|--------|-----------|
| 1 | `getUserType(userID)` | SELECT UserType by ID |
| 2 | `getIncorrectAttempts(userID)` | SELECT & classify login attempts |
| 3 | `changeUserType(userID)` | UPDATE UserType to Admin |
| 4 | `getLockStatus()` | COUNT unlocked accounts |
| 5 | `changeName(id, name)` | UPDATE Name by ID |
| 6 | `changePassword(password)` | UPDATE Password for all Admins |
| 7 | `addUser_1(bean)` | INSERT new user record |
| 8 | `addUser_2(bean)` | Conditional INSERT (if unlocked) |
| 9 | `getUsers(userType)` | SELECT users by type into `ArrayList` |
| 10 | `storeAllRecords()` | SELECT all records into `ArrayList` |
| 11 | `getNames()` | SELECT all names into `String[]` |

#### How to Run
```bash
# 1. Set up database
sqlplus system/manager@localhost:1521/xe @sql/create_table.sql

# 2. Compile
javac -cp .;ojdbc8.jar src/com/wipro/jdbc/*.java -d out/

# 3. Run any scenario
java -cp out;ojdbc8.jar com.wipro.jdbc.Scenario1
```

---

## 🛠️ Prerequisites

- **Java JDK 17+** (uses switch expressions with arrow syntax, records, text blocks)
- **Apache Maven 3.6+** (for JUnit projects in Milestone 2)
- **Oracle Database** (XE or higher — for JDBC projects)
- **Oracle JDBC Driver** (`ojdbc8.jar`) on the classpath
- Any IDE (IntelliJ IDEA, Eclipse, VS Code) or terminal

---

## 🚀 Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/nileshh2005/Wipro-JFD-Talent-Next-Program.git
   cd Wipro-JFD-Talent-Next-Program
   ```

2. **Navigate to any topic folder**
   ```bash
   cd "Milestone_1/01_Java Fundamentals/Topics to learn/Arrays"
   ```

3. **Compile and run any solution**
   ```bash
   javac Solution1.java
   java Solution1
   ```

---

## 📈 Progress Tracker

- [x] **Milestone 1 — Java Fundamentals**
  - [x] Language Basics
  - [x] Flow Control Statements
  - [x] Arrays
  - [x] Mini Project — Employee Management System
- [x] **Milestone 1 — OOPS & Inheritance**
  - [x] Classes and Objects
  - [x] Encapsulation & Abstraction
  - [x] Inheritance
  - [x] Polymorphism
  - [x] String & StringBuffer
  - [x] StringJoiner Class
  - [x] Optional Class
  - [x] Mini Project — Video Store Management System
- [x] **Milestone 1 — Abstraction, Packages & Exception Handling**
  - [x] Abstract Classes
  - [x] Interfaces
  - [x] Interfaces — New Features
  - [x] Packages
  - [x] Exception Handling
  - [x] Mini Project — Student Management System
- [x] **Milestone 1 — Wrapper Classes**
  - [x] Autoboxing, Unboxing & Parsing (4 solutions)
- [x] **Milestone 1 — IO Streams**
  - [x] IO Operations
  - [x] Object Serialization
  - [x] Mini Project — Employee Management System (File-Based)
- [x] **Milestone 1 — Collections, Lambdas & Stream API**
  - [x] List
  - [x] Set
  - [x] Map
  - [x] Lambda Expressions
  - [x] Functional Interface
  - [x] Method Reference
  - [x] Stream API
  - [x] Date & Time API
  - [x] Mini Projects — Collections Showcase
- [x] **Milestone 2 — JUnit Testing**
  - [x] JUnit with Eclipse
  - [x] Assert Methods & Annotations
  - [x] Test Suite
  - [x] Mini Project — Student Grade Calculator
- [x] **Milestone 2 — Multithreading**
  - [x] Thread Creation
  - [x] Thread Control & Priorities
  - [x] Mini Project — Hare & Tortoise Race Simulation
- [x] **Milestone 2 — RDBMS, SQL & JDBC**
  - [x] DDL
  - [x] DML
  - [x] SELECT Statements
  - [x] Restricting & Sorting Data
  - [x] Establishing Connection
  - [x] Executing Query & Processing Results
  - [x] PreparedStatement & MetaData
  - [x] CallableStatement & Transactions
  - [x] Mini Project — Basic JDBC Operations
- [ ] Milestone 3 *(Coming Soon)*

---

## 👤 Author

**Nilesh** — Wipro JFD Talent Next Program Trainee

---

## 📄 License

This repository is for **educational purposes** as part of the Wipro training program.
