package Setup;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import config.ConfigLoader;
import core.AppiumServerManager;
import core.DriverManager;
import core.SdkManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import reporting.ReportManager;

import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.logging.Logger;

public class Base {

    protected static final String APP_PACKAGE = ConfigLoader.get("appPackage", "com.affairscloud");
    private static final String APP_ACTIVITY = ConfigLoader.get("appActivity", "com.affairscloud.SplashScreenActivity");
    private static final String DEFAULT_APPIUM_URL = ConfigLoader.get("appiumUrl", "http://127.0.0.1:4723");
    private static final Logger LOGGER = Logger.getLogger(Base.class.getName());

    protected static ExtentReports extent;

    protected ExtentTest test;
    protected AndroidDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void setupReport() {
        extent = ReportManager.initReports();
    }

    @Parameters({"udid", "appiumUrl", "systemPort", "avdName"})
    @BeforeTest(alwaysRun = true)
    public void initializeDriver(
            @Optional("") String udidParam,
            @Optional("") String appiumUrlParam,
            @Optional("") String systemPortParam,
            @Optional("") String avdNameParam) {
        String appiumUrl = !SdkEnvironment.isBlank(appiumUrlParam)
                ? appiumUrlParam.trim()
                : ConfigLoader.get("appiumUrl", DEFAULT_APPIUM_URL);
        String effectiveAvdName = !SdkEnvironment.isBlank(avdNameParam)
                ? avdNameParam.trim()
                : ConfigLoader.get("avdName", "");

        AppiumServerManager.ensureRunning(appiumUrl);
        String udid = SdkManager.ensureDeviceConnected(udidParam, effectiveAvdName);
        if (extent != null) {
            extent.setSystemInfo("Device", !SdkEnvironment.isBlank(udid) ? udid : "Auto-detected");
        }

        String appPath = ConfigLoader.get("appPath", "");
        boolean noReset = ConfigLoader.getBoolean("noReset", true);

        try {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")
                    .setAppPackage(APP_PACKAGE)
                    .setAppActivity(APP_ACTIVITY)
                    .setAutoGrantPermissions(true)
                    .setNoReset(noReset)
                    .setDisableWindowAnimation(true)
                    .setNewCommandTimeout(Duration.ofSeconds(120));

            if (noReset) {
                options.setSkipDeviceInitialization(true);
            }

            options.setCapability("appium:ensureWebviewsHavePages", true);
            options.setCapability("appium:nativeWebScreenshot", true);

            String sysPort = !SdkEnvironment.isBlank(systemPortParam)
                    ? systemPortParam.trim()
                    : System.getProperty("systemPort", "").trim();
            if (!sysPort.isEmpty()) {
                options.setSystemPort(Integer.parseInt(sysPort));
            }

            if (!SdkEnvironment.isBlank(udid)) {
                options.setUdid(udid);
                options.setDeviceName(udid);
            } else {
                options.setDeviceName("Android Emulator");
            }

            if (!appPath.isEmpty()) {
                options.setApp(appPath);
            }

            URL url = URI.create(appiumUrl).toURL();
            AndroidDriver createdDriver = new AndroidDriver(url, options);
            createdDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
            createdDriver.setSetting("enforceXPath1", true);
            setDriver(createdDriver);

            LOGGER.info("Android driver initialized successfully on device: "
                    + (!SdkEnvironment.isBlank(udid) ? udid : "auto") + " via " + appiumUrl);
        } catch (Exception e) {
            LOGGER.severe("Driver initialization failed: " + e.getMessage());
            throw new RuntimeException("Failed to initialize Appium driver: " + e.getMessage(), e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void captureTestResult(ITestResult result) {
        try {
            ExtentTest currentTest = getTest();
            if (currentTest == null && extent != null) {
                currentTest = extent.createTest(result.getName());
                setTest(currentTest);
            }
            if (currentTest != null) {
                if (result.getStatus() == ITestResult.SUCCESS) {
                    String screenshotBase64 = isScreenshotOnPass() ? captureScreenshot(result.getName() + "_final") : null;
                    logStep(Status.PASS, "Test Passed", screenshotBase64);
                } else if (result.getStatus() == ITestResult.FAILURE) {
                    String screenshotBase64 = captureScreenshot(result.getName() + "_final");
                    String errorMsg = result.getThrowable() != null ? result.getThrowable().getMessage() : "Test Failed";
                    logStep(Status.FAIL, errorMsg, screenshotBase64);
                } else if (result.getStatus() == ITestResult.SKIP) {
                    currentTest.skip("Test Skipped");
                }
            }
            recoverAppIfNeeded(result);
        } catch (Exception e) {
            LOGGER.warning("Failed to capture test result: " + e.getMessage());
        } finally {
            ReportManager.clearTest();
            this.test = null;
            ReportManager.flush();
        }
    }

    @AfterTest(alwaysRun = true)
    public void quitDriver() {
        try {
            DriverManager.quitDriver();
            LOGGER.info("Driver closed successfully.");
        } catch (Exception e) {
            LOGGER.warning("Failed to close driver: " + e.getMessage());
        } finally {
            this.driver = null;
        }
    }

    @AfterSuite(alwaysRun = true)
    public void tearDown() {
        try {
            quitDriver();
        } finally {
            AppiumServerManager.stopAll();
            ReportManager.flush();
        }
    }

    protected void recoverAppIfNeeded(ITestResult result) {
        AndroidDriver currentDriver = getDriver();
        if (currentDriver == null) {
            return;
        }
        try {
            String currentPkg = currentDriver.getCurrentPackage();
            boolean outsideApp = currentPkg != null && !APP_PACKAGE.equals(currentPkg);
            boolean failed = result.getStatus() == ITestResult.FAILURE;
            if (!failed && !outsideApp) {
                return;
            }

            if (outsideApp) {
                LOGGER.info("App left " + APP_PACKAGE + " (current: " + currentPkg + "). Reactivating " + APP_PACKAGE + ".");
                currentDriver.activateApp(APP_PACKAGE);
            }

            By homeMenuBtn = By.id(APP_PACKAGE + ":id/menu_btn");
            for (int attempt = 0; attempt < 4; attempt++) {
                if (!currentDriver.findElements(homeMenuBtn).isEmpty()) {
                    return;
                }
                currentDriver.navigate().back();
                String pkgAfterBack = currentDriver.getCurrentPackage();
                if (pkgAfterBack != null && !APP_PACKAGE.equals(pkgAfterBack)) {
                    currentDriver.activateApp(APP_PACKAGE);
                    return;
                }
            }
        } catch (Exception e) {
            LOGGER.warning("App recovery in @AfterMethod failed: " + e.getMessage());
        }
    }

    protected static boolean isScreenshotOnPass() {
        return ReportManager.isScreenshotOnPass();
    }

    protected void logStep(Status status, String message, String screenshotBase64) {
        ReportManager.logStep(status, message, screenshotBase64);
    }

    protected String captureScreenshot(String testName) {
        return ReportManager.captureScreenshot(testName);
    }

    public AndroidDriver getDriver() {
        AndroidDriver tlDriver = DriverManager.getDriver();
        return tlDriver != null ? tlDriver : this.driver;
    }

    protected void setDriver(AndroidDriver driver) {
        this.driver = driver;
        DriverManager.setDriver(driver);
    }

    protected ExtentTest getTest() {
        ExtentTest tlTest = ReportManager.getTest();
        return tlTest != null ? tlTest : this.test;
    }

    protected void setTest(ExtentTest test) {
        this.test = test;
        ReportManager.setTest(test);
    }

    protected synchronized ExtentTest startTest(String name, String description) {
        ExtentTest created = ReportManager.startTest(name, description);
        this.test = created;
        return created;
    }
}
