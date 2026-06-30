# DN5-JavaFSE-Solutions

Solutions for Cognizant's **Digital Nurture 5.0 – Deep Skilling Program**  
**Track:** Java Full Stack Engineer (FSE)

---

## About

This repository contains my hands-on exercise submissions for the **Cognizant Digital Nurture 5.0 (DN 5.0)** Java Full Stack Engineer Program.

The program covers 16 modules over 7 weeks, including Design Patterns, Data Structures & Algorithms, PL/SQL, Spring Boot, REST APIs, Microservices, React, DevOps, Docker, Cloud, and Generative AI.

- **Name:** Amit Bhardwaj
- **University:** Lovely Professional University
- **Program:** B.Tech Computer Science and Engineering (2023–2027)
- **GitHub:** [Amitbhardwaj001](https://github.com/Amitbhardwaj001)

---

# Repository Structure

```text
DN5-JavaFSE-Solutions/
│
├── Week1_Engineering_Concepts/
│   ├── DesignPatterns/
│   │   ├── SingletonPattern/
│   │   └── FactoryMethodPattern/
│   │
│   └── DSA/
│       ├── EcommercePlatformSearch/
│       └── FinancialForecasting/
│
├── Week2_Programming_Languages/
│
├── Week3_Products_Frameworks/
│
├── Week4_Spring_REST/
│
├── Week5_Microservices/
│
├── Week6_React/
│
└── Week7_Platforms_GenAI/
```

---

# Week 1 – Engineering Concepts

## Module 1: Design Patterns and Principles

### Exercise 1 – Singleton Pattern

**Scenario**

Ensure a Logger class has only one instance throughout the application lifecycle using the Singleton Design Pattern.

| File | Description |
|------|-------------|
| `Logger.java` | Singleton class with private constructor and static `getInstance()` method |
| `SingletonTest.java` | Tests Singleton implementation |

**Concepts Covered**

- Singleton Design Pattern
- Lazy Initialization
- Private Constructor
- Static Instance

---

### Exercise 2 – Factory Method Pattern

**Scenario**

Implement a document management system that creates different document types using the Factory Method Design Pattern.

| File | Description |
|------|-------------|
| `Document.java` | Document Interface |
| `WordDocument.java` | Word Document |
| `PdfDocument.java` | PDF Document |
| `ExcelDocument.java` | Excel Document |
| `DocumentFactory.java` | Abstract Factory |
| `WordDocumentFactory.java` | Creates Word Document |
| `PdfDocumentFactory.java` | Creates PDF Document |
| `ExcelDocumentFactory.java` | Creates Excel Document |
| `FactoryMethodTest.java` | Test Class |

**Concepts Covered**

- Factory Method Pattern
- Abstraction
- Loose Coupling
- Open/Closed Principle

---

## Module 2: Data Structures & Algorithms

### Exercise 2 – E-commerce Platform Search

**Scenario**

Implement and compare Linear Search and Binary Search algorithms for an e-commerce product catalogue.

| File | Description |
|------|-------------|
| `Product.java` | Product Model |
| `ProductSearch.java` | Search Algorithms |
| `ProductSearchTest.java` | Test Cases |

### Complexity

| Algorithm | Time Complexity |
|-----------|-----------------|
| Linear Search | O(n) |
| Binary Search | O(log n) |

---

### Exercise 7 – Financial Forecasting

**Scenario**

Predict future investment values using recursion.

| File | Description |
|------|-------------|
| `FinancialForecaster.java` | Recursive & Memoized Solution |
| `FinancialForecastingTest.java` | Test Cases |

### Recursive Formula

```text
futureValue(value, rate, 0) = value

futureValue(value, rate, n)
= futureValue(value, rate, n-1) × (1 + rate)
```

---

# How to Run

Compile

```bash
javac -d out src/**/*.java
```

Run

```bash
java -cp out package.Main
```

**Recommended IDE**

- IntelliJ IDEA
- Eclipse
- VS Code

**Java Version**

- Java 17+

---

# Progress Tracker

| Week | Module | Status |
|------|--------|--------|
| Week 1 | Design Patterns & Principles | ✅ Completed |
| Week 1 | Data Structures & Algorithms | ✅ Completed |
| Week 2 | PL/SQL Programming | ✅ Completed  |
| Week 2 | TDD & Logging Framework | ✅ Completed  |
| Week 3 | Spring Core & Maven | 🔄 In Progress|
| Week 3 | Spring Data JPA & Hibernate | ⏳ Pending |
| Week 4 | Spring REST using Spring Boot | ⏳ Pending |
| Week 5 | Microservices with Spring Cloud | ⏳ Pending |
| Week 6 | React | ⏳ Pending |
| Week 7 | Git, Docker, Cloud & GenAI | ⏳ Pending |

---

# Technologies Used

- Java
- PL/SQL
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- REST APIs
- Microservices
- React
- Git
- Docker

---

# Author

**Amit Bhardwaj**

- GitHub: https://github.com/Amitbhardwaj001

---

# License

This repository contains my solutions for the Cognizant Digital Nurture 5.0 Java Full Stack Engineer Program and is intended for educational and learning purposes only.
