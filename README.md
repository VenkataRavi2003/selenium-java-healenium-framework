# Selenium Java Healenium Automation Framework

A hybrid Selenium Java automation framework integrating Cucumber BDD, TestNG, Maven, Page Object Model (POM), and Healenium for self-healing locator capabilities.

## Overview

This project demonstrates UI test automation using Selenium WebDriver and Cucumber. It follows the Page Object Model design pattern and integrates Healenium to support locator recovery when web elements change.

## Tech Stack

- **Programming Language:** Java 21
- **UI Automation:** Selenium WebDriver 4.30.0
- **BDD Framework:** Cucumber 7.21.1
- **Test Framework:** TestNG 7.11.0
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Self-Healing:** Healenium Web 3.5.6
- **Reporting:** Extent Reports
- **Containerization:** Docker and Docker Compose
- **Database:** PostgreSQL

## Key Features

- BDD test scenarios using Gherkin syntax
- Page Object Model for maintainable test code
- Reusable step definitions and test hooks
- Explicit waits for element synchronization
- Test execution using Cucumber with TestNG
- Extent Reports integration
- Healenium integration for self-healing locator support
- Docker Compose configuration for Healenium services

## Framework Architecture

```text
Selenium Java Framework
        |
        v
Cucumber Feature Files
        |
        v
Step Definitions
        |
        v
Page Object Model
        |
        v
Selenium WebDriver
        |
        v
Healenium Web
        |
        v
Web Application
```

Healenium services:

- Healenium Backend
- PostgreSQL Database
- Selector Imitator

## Project Structure

```text
selenium-java-healenium-framework/
│
├── db/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── base/
│   │   │   └── pages/
│   │   └── resources/
│   │       └── healenium.properties
│   │
│   └── test/
│       ├── java/
│       │   ├── runner/
│       │   └── stepDefinitions/
│       └── resources/
│           ├── features/
│           └── config.properties
│
├── docker-compose.yaml
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

## Prerequisites

- Java JDK 21
- Maven
- Docker Desktop
- Git
- IntelliJ IDEA (recommended)

## Setup and Execution

### 1. Clone the repository

```bash
git clone https://github.com/VenkataRavi2003/selenium-java-healenium-framework.git
cd selenium-java-healenium-framework
```

### 2. Configure environment variables

Create a local `.env` file using `.env.example` as a reference.

Set a strong PostgreSQL password in the local `.env` file.

Do not commit `.env` or real credentials to GitHub.

### 3. Start Healenium services

```bash
docker compose up -d
```

Check the running containers:

```bash
docker compose ps
```

### 4. Execute automation tests

After configuring the required test credentials and Maven environment:

```bash
mvn clean test
```

### 5. Stop Docker services

```bash
docker compose down
```

## Application Under Test

Demo Web Shop: https://demowebshop.tricentis.com/

## Author

Venkata Ravi

GitHub: https://github.com/VenkataRavi2003