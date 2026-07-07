# 🚀 Wipro JFD Talent Next Program

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Wipro](https://img.shields.io/badge/Wipro-Training-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-In%20Progress-yellow?style=for-the-badge)

A collection of Java exercises, practice solutions, and mini-projects completed as part of the **Wipro JFD (Java Full Stack Developer) Talent Next Program** training.

---

## 📁 Repository Structure

```
Wipro/
└── Milestone-1/
    └── 01_Java Fundamentals/
        ├── Topics to learn/
        │   ├── Language Basics/        # Core Java syntax & fundamentals (3 solutions)
        │   ├── Flow Control Statements/ # if-else, loops, switch (17 solutions)
        │   └── Arrays/                 # Array operations & manipulations (14 solutions)
        └── Mini - Project/
            └── Project.java            # Employee Management System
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

**File:** `Milestone-1/01_Java Fundamentals/Mini - Project/Project.java`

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
   cd "Milestone-1/01_Java Fundamentals/Topics to learn/Arrays"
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
- [ ] Milestone 2 *(Coming Soon)*
- [ ] Milestone 3 *(Coming Soon)*

---

## 👤 Author

**Nilesh** — Wipro JFD Talent Next Program Trainee

---

## 📄 License

This repository is for **educational purposes** as part of the Wipro training program.
