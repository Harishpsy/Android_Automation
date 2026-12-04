package core;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/**
 * Manages Appium server startup, readiness polling, and shutdown for single and parallel runs.
 */
public final class AppiumServerManager {

    private static final Logger LOGGER = Logger.getLogger(AppiumServerManager.class.getName());
    private static final String REPORT_DIR = "./test-reports/";
    private static final long APPIUM_START_TIMEOUT_MS = 30_000L;
    private static final long APPIUM_POLL_INTERVAL_MS = 500L;
    private static final List<Process> APPIUM_PROCESSES = new ArrayList<>();

    private AppiumServerManager() {
    }

    public static synchronized void ensureRunning(String appiumUrl) {
        if (isListening(appiumUrl)) {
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
            pb.redirectOutput(new File(REPORT_DIR, "appium-server-" + port + ".log"));
            Process startedProcess = pb.start();
            APPIUM_PROCESSES.add(startedProcess);

            long deadline = System.currentTimeMillis() + APPIUM_START_TIMEOUT_MS;
            while (System.currentTimeMillis() < deadline) {
                if (isListening(appiumUrl)) {
                    LOGGER.info("Appium server started successfully at " + appiumUrl);
                    return;
                }
                if (!startedProcess.isAlive()) {
                    int exitCode = startedProcess.exitValue();
                    APPIUM_PROCESSES.remove(startedProcess);
                    throw new RuntimeException("Appium server process exited unexpectedly with code " + exitCode);
                }
                Thread.sleep(APPIUM_POLL_INTERVAL_MS);
            }

            stopProcessTree(startedProcess);
            APPIUM_PROCESSES.remove(startedProcess);
            throw new RuntimeException("Timed out waiting for Appium server to become ready at " + appiumUrl);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while waiting for Appium server startup", e);
        } catch (IOException e) {
            throw new RuntimeException("Failed to start Appium server: " + e.getMessage(), e);
        }
    }

    public static boolean isListening(String appiumUrl) {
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

    public static synchronized void stopAll() {
        if (APPIUM_PROCESSES.isEmpty()) {
            return;
        }
        for (Process process : APPIUM_PROCESSES) {
            stopProcessTree(process);
        }
        APPIUM_PROCESSES.clear();
        LOGGER.info("All Appium servers stopped successfully.");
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
}
