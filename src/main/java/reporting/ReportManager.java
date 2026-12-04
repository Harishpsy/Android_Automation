package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import config.ConfigLoader;
import core.DriverManager;
import core.SdkManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.logging.Logger;

/**
 * Thread-safe ExtentReports and screenshot manager for single and parallel test runs.
 */
public final class ReportManager {

    private static final Logger LOGGER = Logger.getLogger(ReportManager.class.getName());
    private static final String SCREENSHOT_DIR = "./screenshots/";
    private static final String REPORT_DIR = "./test-reports/";
    private static final String REPORT_NAME = "Android_Test_Report.html";

    private static final ThreadLocal<ExtentTest> TEST_TL = new ThreadLocal<>();
    private static ExtentReports extent;

    private ReportManager() {
    }

    public static synchronized ExtentReports initReports() {
        if (extent != null) {
            return extent;
        }
        createDirectory(REPORT_DIR);
        createDirectory(SCREENSHOT_DIR);

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_DIR + REPORT_NAME);
        sparkReporter.config().setCss(".r-img { width: 100%; }");
        sparkReporter.config().setDocumentTitle("Appium Automation Report");
        sparkReporter.config().setReportName("Android Test Execution");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setEncoding("utf-8");
        sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("OS", "Android");
        String detected = SdkManager.resolveDeviceUdid();
        extent.setSystemInfo("Device", detected != null ? detected : "Auto-detected");
        extent.setSystemInfo("App", "CareersCloud");
        extent.setSystemInfo("Version", "2.3");

        LOGGER.info("Extent Reports initialized successfully.");
        return extent;
    }

    public static synchronized ExtentReports getExtent() {
        return extent != null ? extent : initReports();
    }

    public static ExtentTest getTest() {
        return TEST_TL.get();
    }

    public static void setTest(ExtentTest test) {
        if (test == null) {
            TEST_TL.remove();
        } else {
            TEST_TL.set(test);
        }
    }

    public static synchronized ExtentTest startTest(String name, String description) {
        ExtentTest created = getExtent().createTest(name, description);
        TEST_TL.set(created);
        return created;
    }

    public static void clearTest() {
        TEST_TL.remove();
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static boolean isScreenshotOnPass() {
        return ConfigLoader.getBoolean("screenshotOnPass", false);
    }

    public static void logStep(Status status, String message, String screenshotBase64) {
        ExtentTest currentTest = TEST_TL.get();
        if (currentTest == null) {
            return;
        }
        if (screenshotBase64 != null && !screenshotBase64.isEmpty()) {
            currentTest.log(status, message, MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
        } else {
            currentTest.log(status, message);
        }
    }

    public static String captureScreenshot(String testName) {
        AndroidDriver currentDriver = DriverManager.getDriver();
        if (currentDriver == null) {
            return null;
        }
        try {
            String screenshotBase64 = ((TakesScreenshot) currentDriver).getScreenshotAs(OutputType.BASE64);
            String safeName = sanitizeFileName(testName);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = safeName + "_" + timestamp + ".png";
            Path screenshotPath = Paths.get(SCREENSHOT_DIR, fileName);
            Files.createDirectories(Paths.get(SCREENSHOT_DIR));
            byte[] screenshotBytes = Base64.getDecoder().decode(screenshotBase64);
            Files.write(screenshotPath, screenshotBytes);
            return screenshotBase64;
        } catch (Exception e) {
            LOGGER.warning("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    private static String sanitizeFileName(String name) {
        if (name == null || name.isBlank()) {
            return "screenshot";
        }
        String sanitized = name.replaceAll("[^a-zA-Z0-9._-]", "_");
        return sanitized.length() > 80 ? sanitized.substring(0, 80) : sanitized;
    }

    private static void createDirectory(String path) {
        try {
            Files.createDirectories(Paths.get(path));
        } catch (IOException e) {
            LOGGER.warning("Failed to create directory: " + path);
        }
    }
}
