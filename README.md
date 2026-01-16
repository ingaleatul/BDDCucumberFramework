# Automation Framework

This is a test automation framework for the OrangeHRM website.

## Getting Started

These instructions will get you a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

*   Java Development Kit (JDK) 8 or higher
*   Maven

### Installing

1.  Clone the repository:

    ```bash
    git clone https://github.com/your-username/automation-framework.git
    ```

2.  Navigate to the project directory:

    ```bash
    cd automation-framework
    ```

3.  Install the dependencies:

    ```bash
    mvn install
    ```

## Running the tests

To run the tests, execute the following command:

```bash
mvn test
```

This will run the tests defined in the `testng.xml` file and generate the Allure and Extent reports.

## Viewing the Reports

### Allure Report

To view the Allure report, run the following command after the tests have finished:

```bash
mvn allure:serve
```

This will generate and open the Allure report in your default web browser.

### Extent Report

The Extent report is generated automatically at the following location:

`test-output/SparkReport/Spark.html`

You can open this file in your web browser to view the report.

## Built With

*   [Selenium](https://www.selenium.dev/) - Web Browser Automation
*   [TestNG](https://testng.org/) - Testing Framework
*   [Cucumber](https://cucumber.io/) - Behavior-Driven Development
*   [Maven](https://maven.apache.org/) - Dependency Management
*   [Allure](https://qameta.io/allure-framework/) - Test Reporting
*   [ExtentReports](https://extentreports.com/) - Test Reporting

