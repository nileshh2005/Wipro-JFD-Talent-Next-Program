# 🚀 Wipro JFD Talent Next Program

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Wipro](https://img.shields.io/badge/Wipro-Training-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-In%20Progress-yellow?style=for-the-badge)

A collection of Java exercises, practice solutions, and mini-projects completed as part of the **Wipro JFD (Java Full Stack Developer) Talent Next Program** training.

---

## 📁 Repository Structure

```
Wipro/
└── Milestone_1/
    ├── 01_Java Fundamentals/
    │   ├── Topics to learn/
    │   │   ├── Language Basics/              # Core Java syntax & fundamentals (3 solutions)
    │   │   ├── Flow Control Statements/      # if-else, loops, switch (17 solutions)
    │   │   └── Arrays/                       # Array operations & manipulations (14 solutions)
    │   └── Mini - Project/
    │       └── Project.java                  # Employee Management System
    └── 03_OOPS_Inheritance/
        ├── Assignments/
        │   ├── Classes and Objects/          # OOP basics: classes, constructors (2 solutions)
        │   ├── Encapsulation_Abstraction/    # Encapsulation & abstraction (Author, Book, Solution1)
        │   ├── Inheritance/                  # Inheritance hierarchy (Person → Employee) (4 files)
        │   ├── Polymorphism/                 # Method overloading & overriding (2 solutions)
        │   ├── String StringBuffer/          # String & StringBuffer operations (10 solutions)
        │   ├── StringJoiner class/           # StringJoiner utility class (2 solutions)
        │   └── Optional class/               # Java Optional API (3 solutions)
        └── Mini Project/
            ├── Video.java                    # Video entity class
            ├── VideoStore.java               # Store logic & inventory management
            └── VideoLauncher.java            # CLI launcher / main entry point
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
# Compile
javac Project.java

# Run with Employee ID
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
# Navigate to the Mini Project folder
cd "Milestone_1/03_OOPS_Inheritance/Mini Project"

# Compile all files
javac Video.java VideoStore.java VideoLauncher.java

# Run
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

## 🛠️ Prerequisites

- **Java JDK 17+** (uses switch expressions with arrow syntax)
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
- [ ] **Milestone 1 — More...(Coming Soon)**
- [ ] Milestone 2 *(Coming Soon)*
- [ ] Milestone 3 *(Coming Soon)*

---

## 👤 Author

**Nilesh** — Wipro JFD Talent Next Program Trainee

---

## 📄 License

This repository is for **educational purposes** as part of the Wipro training program.
