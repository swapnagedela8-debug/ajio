package tests;

import base.BaseTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AjioSearchTest extends BaseTest {

    WebDriverWait wait;
    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setupTest() throws Exception {
        // Initialize Appium
        setup(); // from BaseTest
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Thread.sleep(5000);

        // Initialize Extent Report
        ExtentSparkReporter spark = new ExtentSparkReporter("AjioTestReport.html");
        spark.config().setTheme(Theme.STANDARD);
        spark.config().setReportName("Ajio App Automation Report");
        spark.config().setDocumentTitle("Ajio Automation Results");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Platform", "Android");
        extent.setSystemInfo("Tester", "Mavya");

        test = extent.createTest("Ajio Search Test");
        test.pass("✅ Ajio app launched successfully");
    }

    @Test
    public void searchProductTest() throws InterruptedException {
        try {
            test.pass("Clicking on search icon");
            WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.ril.ajio:id/toolbar_search_img_revamp_ajio\")")
            ));
            searchIcon.click();

            test.pass("Entering search term 'shoes'");
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.ril.ajio:id/search_src_text\")")
            ));
            searchBox.sendKeys("shoes");

            driver.executeScript("mobile: performEditorAction", java.util.Map.of("action", "search"));
            Thread.sleep(5000);

            boolean resultsVisible = driver.getPageSource().contains("Shoes");
            Assert.assertTrue(resultsVisible, "Search results not displayed!");

            test.pass("✅ Search results displayed successfully!");

        } catch (Exception e) {
            test.fail("❌ Test failed due to exception: " + e.getMessage());
            String screenshotPath = takeScreenshot("searchProductTest");
            test.addScreenCaptureFromPath(screenshotPath);
            Assert.fail(e.getMessage());
        }
    }

    @AfterMethod
    public void captureResult(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("❌ Test Failed: " + result.getThrowable());
            String screenshotPath = takeScreenshot(result.getName());
            test.addScreenCaptureFromPath(screenshotPath);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("✅ Test Passed: " + result.getName());
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("⚠️ Test Skipped: " + result.getName());
        }
    }

    @AfterClass
    public void tearDownTest() {
        test.pass("Closing the app...");
        tearDown();
        extent.flush();
    }

    // 📸 Screenshot Method
    public String takeScreenshot(String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = System.getProperty("user.dir") + "/screenshots/" + testName + "_" + timestamp + ".png";
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(filePath);
        destFile.getParentFile().mkdirs(); // create folder if not exist
        try {
            Files.copy(srcFile.toPath(), destFile.toPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return filePath;
    }
}

