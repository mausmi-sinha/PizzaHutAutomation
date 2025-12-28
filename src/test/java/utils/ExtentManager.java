package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * Singleton class to create and manage ExtentReports instance
 */
public class ExtentManager {

    private static ExtentReports extent;

    /** Get the ExtentReports instance */
    public static ExtentReports getInstance() {
        if (extent == null)
            createInstance("test-output/ExtentReport.html");
        return extent;
    }

    /** Create ExtentReports instance with custom configuration */
    public static ExtentReports createInstance(String fileName) {

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("src/test/resources/pizzahut.xlsx");

        // Optional: customize report
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setDocumentTitle("PizzaHut Automation Report");
        sparkReporter.config().setReportName("PizzaHut Test Execution");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Optional: system info
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Tester", "Your Name");
        extent.setSystemInfo("Browser", "Chrome");

        return extent;
    }
}
