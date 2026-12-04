package Setup;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public class Base {

    protected static ExtentReports extent;
    protected static ExtentTest test;
    protected static AndroidDriver driver;
    private static final Logger LOGGER = Logger.getLogger(Base.class.getName());

    private static final String SCREENSHOT_DIR = "./screenshots/";
    private static final String REPORT_DIR = "./test-reports/";
    private static final String REPORT_NAME = "Android_Test_Report.html";

    private static final String DEFAULT_APPIUM_URL = "http://127.0.0.1:4723";
    private static final long APPIUM_START_TIMEOUT_MS = 30_000L;
    private static final long APPIUM_POLL_INTERVAL_MS = 500L;
    private static final String FALLBACK_EMULATOR_PATH =
            "D:\\Android Mobile Automation\\commandlinetools-win-11076708_latest\\emulator\\emulator.exe";
    private static final long EMULATOR_BOOT_TIMEOUT_MS = 120_000L;
    private static final long EMULATOR_POLL_INTERVAL_MS = 2_000L;
    private static final String APP_PACKAGE = "com.affairscloud";
    private static final String APP_ACTIVITY = "com.affairscloud.SplashScreenActivity";

    private static Process appiumProcess;

    @BeforeSuite
    public void setupReport() {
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
        extent.setSystemInfo("Device", resolveDeviceUdid() != null ? resolveDeviceUdid() : "Auto-detected");
        extent.setSystemInfo("App", "CareersCloud");
        extent.setSystemInfo("Version", "2.3");

        LOGGER.info("Extent Reports initialized successfully.");

        String appiumUrl = System.getProperty("appiumUrl", DEFAULT_APPIUM_URL);
        ensureAppiumRunning(appiumUrl);
    }

    @BeforeTest
    public void initializeDriver() {
        String appiumUrl = System.getProperty("appiumUrl", DEFAULT_APPIUM_URL);
        ensureAppiumRunning(appiumUrl);
        String udid = ensureDeviceConnected();
        String appPath = System.getProperty("appPath", "").trim();
        boolean noReset = Boolean.parseBoolean(System.getProperty("noReset", "true"));

        try {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")
                    .setAppPackage(APP_PACKAGE)
                    .setAppActivity(APP_ACTIVITY)
                    .setAutoGrantPermissions(true)
                    .setNoReset(noReset)
                    .setNewCommandTimeout(Duration.ofSeconds(120));

            options.setCapability("appium:ensureWebviewsHavePages", true);
            options.setCapability("appium:nativeWebScreenshot", true);

            if (udid != null && !udid.isEmpty()) {
                options.setUdid(udid);
                options.setDeviceName(udid);
            } else {
                options.setDeviceName("Android Emulator");
            }

            if (!appPath.isEmpty()) {
                options.setApp(appPath);
            }

            URL url = URI.create(appiumUrl).toURL();
            driver = new AndroidDriver(url, options);
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            driver.setSetting("enforceXPath1", true);

            LOGGER.info("Android driver initialized successfully on device: " + (udid != null ? udid : "auto"));
        } catch (Exception e) {
            LOGGER.severe("Driver initialization failed: " + e.getMessage());
            throw new RuntimeException("Failed to initialize Appium driver: " + e.getMessage(), e);
        }
    }

    @AfterMethod
    public void captureTestResult(ITestResult result) {
        try {
            if (test == null && extent != null) {
                test = extent.createTest(result.getName());
            }
            if (test != null) {
                String screenshotBase64 = captureScreenshot(result.getName() + "_final");
                if (result.getStatus() == ITestResult.SUCCESS) {
                    logStep(Status.PASS, "Test Passed", screenshotBase64);
                } else if (result.getStatus() == ITestResult.FAILURE) {
                    String errorMsg = result.getThrowable() != null ? result.getThrowable().getMessage() : "Test Failed";
                    logStep(Status.FAIL, errorMsg, screenshotBase64);
                } else if (result.getStatus() == ITestResult.SKIP) {
                    test.skip("Test Skipped");
                }
            }
        } catch (Exception e) {
            LOGGER.warning("Failed to capture test result: " + e.getMessage());
        } finally {
            test = null;
            if (extent != null) {
                extent.flush();
            }
        }
    }

    @AfterSuite(alwaysRun = true)
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
                driver = null;
                LOGGER.info("Driver closed successfully.");
            }
        } catch (Exception e) {
            LOGGER.warning("Failed to close driver: " + e.getMessage());
        } finally {
            stopAppiumServer();
            if (extent != null) {
                extent.flush();
            }
        }
    }

    protected void logStep(Status status, String message, String screenshotBase64) {
        if (test == null) {
            return;
        }
        if (screenshotBase64 != null && !screenshotBase64.isEmpty()) {
            test.log(status, message, MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
        } else {
            test.log(status, message);
        }
    }

    protected String captureScreenshot(String testName) {
        if (driver == null) {
            return null;
        }
        try {
            String screenshotBase64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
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

    private static synchronized void ensureAppiumRunning(String appiumUrl) {
        if (isAppiumListening(appiumUrl)) {
            LOGGER.info("Appium server is already running at " + appiumUrl);
            return;
        }

        URI uri = URI.create(appiumUrl);
        String host = uri.getHost() != null ? uri.getHost() : "127.0.0.1";
        int port = uri.getPort() != -1 ? uri.getPort() : 4723;

        boolean isLocal = "127.0.0.1".equals(host)
                || "localhost".equalsIgnoreCase(host)
                || "0.0.0.0".equals(host);
        if (!isLocal) {
            throw new IllegalStateException("Appium server is not reachable at remote URL: " + appiumUrl);
        }

        LOGGER.info("Appium server not detected at " + appiumUrl + ". Starting Appium automatically...");
        try {
            Files.createDirectories(Paths.get(REPORT_DIR));
            List<String> command = new ArrayList<>();
            String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
            if (os.contains("win")) {
                command.add("cmd.exe");
                command.add("/c");
            }
            command.add("appium");
            command.add("--address");
            command.add(host);
            command.add("--port");
            command.add(String.valueOf(port));

            ProcessBuilder pb = new ProcessBuilder(command);
            pb.redirectErrorStream(true);
            pb.redirectOutput(new File(REPORT_DIR, "appium-server.log"));
            appiumProcess = pb.start();

            long deadline = System.currentTimeMillis() + APPIUM_START_TIMEOUT_MS;
            while (System.currentTimeMillis() < deadline) {
                if (isAppiumListening(appiumUrl)) {
                    LOGGER.info("Appium server started successfully at " + appiumUrl);
                    return;
                }
                if (!appiumProcess.isAlive()) {
                    int exitCode = appiumProcess.exitValue();
                    appiumProcess = null;
                    throw new RuntimeException("Appium server process exited unexpectedly with code " + exitCode);
                }
                Thread.sleep(APPIUM_POLL_INTERVAL_MS);
            }

            stopAppiumServer();
            throw new RuntimeException("Timed out waiting for Appium server to become ready at " + appiumUrl);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            stopAppiumServer();
            throw new RuntimeException("Interrupted while waiting for Appium server startup", e);
        } catch (IOException e) {
            stopAppiumServer();
            throw new RuntimeException("Failed to start Appium server: " + e.getMessage(), e);
        }
    }

    private static boolean isAppiumListening(String appiumUrl) {
        HttpURLConnection connection = null;
        try {
            String normalized = appiumUrl.endsWith("/") ? appiumUrl.substring(0, appiumUrl.length() - 1) : appiumUrl;
            URL statusUrl = URI.create(normalized + "/status").toURL();
            connection = (HttpURLConnection) statusUrl.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(1500);
            connection.setReadTimeout(1500);
            int responseCode = connection.getResponseCode();
            return responseCode >= 200 && responseCode < 300;
        } catch (Exception e) {
            return false;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private static synchronized void stopAppiumServer() {
        if (appiumProcess == null) {
            return;
        }
        try {
            appiumProcess.descendants().forEach(ProcessHandle::destroy);
            appiumProcess.destroy();
            if (!appiumProcess.waitFor(5, TimeUnit.SECONDS)) {
                appiumProcess.descendants().forEach(ProcessHandle::destroyForcibly);
                appiumProcess.destroyForcibly();
            }
            LOGGER.info("Appium server stopped successfully.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            appiumProcess.descendants().forEach(ProcessHandle::destroyForcibly);
            appiumProcess.destroyForcibly();
        } catch (Exception e) {
            LOGGER.warning("Failed to stop Appium server: " + e.getMessage());
        } finally {
            appiumProcess = null;
        }
    }

    private static synchronized String ensureDeviceConnected() {
        String udid = resolveDeviceUdid();
        if (udid != null && !udid.isEmpty()) {
            return udid;
        }

        String emulatorExecutable = resolveEmulatorExecutable();
        String avdName = resolveAvdName(emulatorExecutable);
        LOGGER.info("No ADB device/emulator detected. Starting emulator AVD '" + avdName + "' using " + emulatorExecutable);

        try {
            Files.createDirectories(Paths.get(REPORT_DIR));
            ProcessBuilder pb = new ProcessBuilder(emulatorExecutable, "-avd", avdName, "-no-audio");
            pb.redirectErrorStream(true);
            pb.redirectOutput(new File(REPORT_DIR, "emulator.log"));
            Process emulatorProcess = pb.start();

            long deadline = System.currentTimeMillis() + EMULATOR_BOOT_TIMEOUT_MS;
            while (System.currentTimeMillis() < deadline) {
                String detectedUdid = detectConnectedAdbDevice();
                if (detectedUdid != null && isBootCompleted(detectedUdid)) {
                    LOGGER.info("Android emulator booted and ready: " + detectedUdid);
                    return detectedUdid;
                }
                if (!emulatorProcess.isAlive() && detectedUdid == null) {
                    throw new RuntimeException(
                            "Emulator process exited unexpectedly with code " + emulatorProcess.exitValue());
                }
                Thread.sleep(EMULATOR_POLL_INTERVAL_MS);
            }

            throw new RuntimeException(
                    "Timed out waiting for Android emulator '" + avdName + "' to boot within "
                            + (EMULATOR_BOOT_TIMEOUT_MS / 1000) + "s");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while waiting for Android emulator startup", e);
        } catch (IOException e) {
            throw new RuntimeException("Failed to start Android emulator: " + e.getMessage(), e);
        }
    }

    private static String resolveEmulatorExecutable() {
        boolean isWindows = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
        String exeName = isWindows ? "emulator.exe" : "emulator";

        String[] sdkEnvVars = {System.getenv("ANDROID_HOME"), System.getenv("ANDROID_SDK_ROOT")};
        for (String sdkRoot : sdkEnvVars) {
            if (sdkRoot != null && !sdkRoot.trim().isEmpty()) {
                Path candidate = Paths.get(sdkRoot.trim(), "emulator", exeName);
                if (Files.isRegularFile(candidate)) {
                    return candidate.toString();
                }
            }
        }

        Path fallback = Paths.get(FALLBACK_EMULATOR_PATH);
        if (Files.isRegularFile(fallback)) {
            return fallback.toString();
        }

        return exeName;
    }

    private static String resolveAvdName(String emulatorExecutable) {
        String configured = System.getProperty("avdName", System.getenv("ANDROID_AVD"));
        if (configured != null && !configured.trim().isEmpty()) {
            return configured.trim();
        }
        try {
            Process process = new ProcessBuilder(emulatorExecutable, "-list-avds")
                    .redirectErrorStream(true)
                    .start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty() && !line.startsWith("INFO") && !line.startsWith("WARNING")) {
                        return line;
                    }
                }
            }
            process.waitFor();
        } catch (Exception e) {
            LOGGER.warning("Could not list AVDs using " + emulatorExecutable + ": " + e.getMessage());
        }
        throw new RuntimeException("No Android AVD found. Set -DavdName or ANDROID_AVD.");
    }

    private static boolean isBootCompleted(String udid) {
        try {
            Process process = new ProcessBuilder("adb", "-s", udid, "shell", "getprop", "sys.boot_completed")
                    .redirectErrorStream(true)
                    .start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line = reader.readLine();
                process.waitFor();
                return line != null && "1".equals(line.trim());
            }
        } catch (Exception e) {
            return false;
        }
    }

    private static String resolveDeviceUdid() {
        String configured = System.getProperty("udid", System.getenv("ANDROID_UDID"));
        if (configured != null && !configured.trim().isEmpty()) {
            return configured.trim();
        }
        return detectConnectedAdbDevice();
    }

    private static String detectConnectedAdbDevice() {
        try {
            Process process = new ProcessBuilder("adb", "devices").redirectErrorStream(true).start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.endsWith("\tdevice") || line.matches("^\\S+\\s+device$")) {
                        return line.split("\\s+")[0];
                    }
                }
            }
            process.waitFor();
        } catch (Exception e) {
            LOGGER.warning("Could not auto-detect ADB device: " + e.getMessage());
        }
        return null;
    }

    private void createDirectory(String path) {
        try {
            Files.createDirectories(Paths.get(path));
        } catch (IOException e) {
            LOGGER.warning("Failed to create directory: " + path);
        }
    }

    public AndroidDriver getDriver() {
        return driver;
    }
}
