package com.orangehrm.utils;

import org.openqa.selenium.WebDriver;

public class BaseTest {
    protected WebDriver driver;

    public void setup() {
        driver = WebDriverSetup.getWebDriver();
        driver.get(ConfigReader.getProperty("url"));
    }

    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
