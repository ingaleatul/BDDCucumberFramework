# BDD Cucumber Test Automation Framework

A robust test automation framework for OrangeHRM using Selenium WebDriver, TestNG, and Cucumber with BDD approach.

## 🚀 Features

- **Behavior-Driven Development (BDD)** using Cucumber
- **Page Object Model (POM)** design pattern
- **Multi-browser** support (Chrome, Firefox, Edge)
- **Extent Reports** and **Allure** reporting
- **Parallel test execution**
- **Data-driven testing** support
- **Hooks** for setup and teardown
- **Configuration management** for different environments

## 📋 Prerequisites

- Java Development Kit (JDK) 11 or higher
- Maven 3.6.0 or higher
- Chrome/Firefox/Edge browser installed
- Git (for version control)

## 🛠 Project Structure

```
BDDCucumberFramework/
├── src/
│   ├── main/
│   │   └── java/com/orangehrm/
│   │       ├── pages/         # Page Object classes
│   │       └── utils/         # Utility classes and helpers
│   │
│   └── test/
│       └── java/com/orangehrm/
│           ├── hooks/         # Cucumber hooks
│           ├── runners/       # Test runners
│           └── stepdefinitions/ # Step definitions
│       └── resources/
│           └── features/      # Feature files
│
├── target/                   # Compiled classes and test reports
└── pom.xml                  # Maven configuration
```

## 🚀 Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/BDDCucumberFramework.git
   cd BDDCucumberFramework
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

## 🧪 Running Tests

### Run all tests
```bash
mvn test
```

### Run specific feature file
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

### Run tests in parallel
```bash
mvn test -Dcucumber.execution.parallel.enabled=true -Dcucumber.execution.parallel.config.strategy=fixed -Dcucumber.execution.parallel.config.fixed.parallelism=3
```

## 📊 Test Reports

### Allure Report
Generate and serve Allure report:
```bash
mvn allure:serve
```

### Extent Report
Find the Extent report at:
```
test-output/SparkReport/Spark.html
```

## 🛠 Built With

- [Selenium WebDriver](https://www.selenium.dev/) - Browser automation
- [Cucumber](https://cucumber.io/) - BDD framework
- [TestNG](https://testng.org/) - Test framework
- [Maven](https://maven.apache.org/) - Dependency management
- [Allure](https://qameta.io/allure-framework/) - Test reporting
- [ExtentReports](https://extentreports.com/) - HTML reporting
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager) - Automated driver management

## 📝 Best Practices

- Follow **Page Object Model** design pattern
- Use **Gherkin** syntax for feature files
- Implement **data-driven** tests using Scenario Outline
- Use **hooks** for common setup/teardown
- Follow **meaningful naming conventions**
- Add **descriptive assertions**
- Use **explicit waits** instead of thread.sleep()

## 🤝 Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

