package com.example.base;

import io.qameta.allure.testng.AllureTestNg;
import com.example.config.ConfProperties;
import com.example.pages.MainFormPage;
import com.example.utils.AllureUtils;
import com.example.utils.BrowserDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

@Listeners({AllureTestNg.class})
public abstract class BaseTest {

    protected WebDriver driver;
    protected MainFormPage mainFormPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = BrowserDriver.getDriver();
        driver.get(ConfProperties.getProperty("startpage"));
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        mainFormPage = new MainFormPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void attachArtifactsAndClose(ITestResult result) {
        if (driver != null) {
            String testName = result.getMethod().getMethodName();
            String status = switch (result.getStatus()) {
                case ITestResult.SUCCESS -> "SUCCESS";
                case ITestResult.FAILURE -> "FAILURE";
                case ITestResult.SKIP -> "SKIP";
                default -> "UNKNOWN";
            };

            AllureUtils.attachScreenshot(driver, "Screenshot - " + testName + " [" + status + "]");
            AllureUtils.attachPageSource(driver, "Page Source - " + testName + " [" + status + "]");
            AllureUtils.saveScreenshotToFile(driver, testName, status);

            driver.quit();
        }
    }
}