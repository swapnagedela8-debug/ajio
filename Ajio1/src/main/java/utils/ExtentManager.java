package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            // Report file name and path
            ExtentSparkReporter reporter = new ExtentSparkReporter("AjioTestReport.html");
            reporter.config().setReportName("Ajio Automation Report");
            reporter.config().setDocumentTitle("Ajio App Automation");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Platform", "Android");
            extent.setSystemInfo("Tester", "Your Name");
        }
        return extent;
    }
}

