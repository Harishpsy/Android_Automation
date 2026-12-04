package Setup;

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
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/**
 * Manages local Appium server and Android SDK emulator lifecycle without requiring Android Studio.
 */
final class SdkEnvironment {

    private static final Logger LOGGER = Logger.getLogger(SdkEnvironment.class.getName());
    private static final long APPIUM_START_TIMEOUT_MS = 30_000L;
    private static final long APPIUM_POLL_INTERVAL_MS = 500L;
    private static final long EMULATOR_BOOT_TIMEOUT_MS = 120_000L;
    private static final long EMULATOR_POLL_INTERVAL_MS = 2_000L;
    private static final String FALLBACK_EMULATOR_PATH =
            "D:\\Android Mobile Automation\\commandlinetools-win-11076708_latest\\emulator\\emulator.exe";

    private static final List<Process> APPIUM_PROCESSES = new ArrayList<>();

    private SdkEnvironment() {
    }

    static synchronized void ensureAppiumRunning(String appiumUrl, String reportDir) {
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
            Files.createDirectories(Paths.get(reportDir));
            List<String> command = new ArrayList<>();
            if (isWindows()) {
                command.add("cmd.exe");
                command.add("/c");
            }
            command.add("appium");
            command.add("--address");
            command.add(host);
            command.add("--port");
            command.add(String.valueOf(port));

            Process startedProcess = new ProcessBuilder(command)
                    .redirectErrorStream(true)
                    .redirectOutput(new File(reportDir, "appium-server-" + port + ".log"))
                    .start();
            APPIUM_PROCESSES.add(startedProcess);

            long deadline = System.currentTimeMillis() + APPIUM_START_TIMEOUT_MS;
            while (System.currentTimeMillis() < deadline) {
                if (isAppiumListening(appiumUrl)) {
                    LOGGER.info("Appium server started successfully at " + appiumUrl);
                    return;
                }
                if (!startedProcess.isAlive()) {
                    APPIUM_PROCESSES.remove(startedProcess);
                    throw new RuntimeException("Appium server exited with code " + startedProcess.exitValue());
                }
                Thread.sleep(APPIUM_POLL_INTERVAL_MS);
            }

            stopProcessTree(startedProcess);
            APPIUM_PROCESSES.remove(startedProcess);
            throw new RuntimeException("Timed out waiting for Appium server at " + appiumUrl);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while waiting for Appium server startup", e);
        } catch (IOException e) {
            throw new RuntimeException("Failed to start Appium server: " + e.getMessage(), e);
        }
    }

    static synchronized void stopAppiumServers() {
        if (APPIUM_PROCESSES.isEmpty()) {
            return;
        }
        APPIUM_PROCESSES.forEach(SdkEnvironment::stopProcessTree);
        APPIUM_PROCESSES.clear();
        LOGGER.info("All Appium servers stopped successfully.");
    }

    static synchronized String ensureDeviceConnected(String udidParam, String avdNameParam, String reportDir) {
        if (!isBlank(udidParam)) {
            return udidParam.trim();
        }

        String udid = resolveDeviceUdid();
        if (!isBlank(udid) && isBlank(avdNameParam)) {
            return udid;
        }

        String emulatorExe = resolveEmulatorExecutable();
        String avdName = !isBlank(avdNameParam) ? avdNameParam.trim() : resolveAvdName(emulatorExe);
        LOGGER.info("Starting emulator AVD '" + avdName + "' using " + emulatorExe);

        try {
            Files.createDirectories(Paths.get(reportDir));
            Process emulatorProcess = new ProcessBuilder(emulatorExe, "-avd", avdName, "-no-audio")
                    .redirectErrorStream(true)
                    .redirectOutput(new File(reportDir, "emulator.log"))
                    .start();

            long deadline = System.currentTimeMillis() + EMULATOR_BOOT_TIMEOUT_MS;
            while (System.currentTimeMillis() < deadline) {
                String detectedUdid = detectConnectedAdbDevice();
                if (detectedUdid != null && isBootCompleted(detectedUdid)) {
                    LOGGER.info("Android emulator booted and ready: " + detectedUdid);
                    return detectedUdid;
                }
                if (!emulatorProcess.isAlive() && detectedUdid == null) {
                    throw new RuntimeException("Emulator exited with code " + emulatorProcess.exitValue());
                }
                Thread.sleep(EMULATOR_POLL_INTERVAL_MS);
            }

            throw new RuntimeException("Timed out waiting for Android emulator '" + avdName + "' to boot");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while waiting for Android emulator startup", e);
        } catch (IOException e) {
            throw new RuntimeException("Failed to start Android emulator: " + e.getMessage(), e);
        }
    }

    static String resolveDeviceUdid() {
        String configured = System.getProperty("udid", System.getenv("ANDROID_UDID"));
        return !isBlank(configured) ? configured.trim() : detectConnectedAdbDevice();
    }

    static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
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
            int code = connection.getResponseCode();
            return code >= 200 && code < 300;
        } catch (Exception e) {
            return false;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private static void stopProcessTree(Process process) {
        if (process == null) {
            return;
        }
        try {
            process.descendants().forEach(ProcessHandle::destroy);
            process.destroy();
            if (!process.waitFor(5, TimeUnit.SECONDS)) {
                process.descendants().forEach(ProcessHandle::destroyForcibly);
                process.destroyForcibly();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            process.descendants().forEach(ProcessHandle::destroyForcibly);
            process.destroyForcibly();
        } catch (Exception e) {
            LOGGER.warning("Failed to stop Appium server: " + e.getMessage());
        }
    }

    private static String resolveEmulatorExecutable() {
        String exeName = isWindows() ? "emulator.exe" : "emulator";
        for (String sdkRoot : new String[]{System.getenv("ANDROID_HOME"), System.getenv("ANDROID_SDK_ROOT")}) {
            if (!isBlank(sdkRoot)) {
                Path candidate = Paths.get(sdkRoot.trim(), "emulator", exeName);
                if (Files.isRegularFile(candidate)) {
                    return candidate.toString();
                }
            }
        }
        Path fallback = Paths.get(FALLBACK_EMULATOR_PATH);
        return Files.isRegularFile(fallback) ? fallback.toString() : exeName;
    }

    private static String resolveAvdName(String emulatorExecutable) {
        String configured = System.getProperty("avdName", System.getenv("ANDROID_AVD"));
        if (!isBlank(configured)) {
            return configured.trim();
        }
        try {
            Process process = new ProcessBuilder(emulatorExecutable, "-list-avds").redirectErrorStream(true).start();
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
                    .redirectErrorStream(true).start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line = reader.readLine();
                process.waitFor();
                return line != null && "1".equals(line.trim());
            }
        } catch (Exception e) {
            return false;
        }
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

    private static boolean isWindows() {
        return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
    }
}
