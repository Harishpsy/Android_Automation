package core;

import config.ConfigLoader;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.logging.Logger;

/**
 * Manages Android SDK / ADB device detection and automatic Android Emulator startup.
 */
public final class SdkManager {

    private static final Logger LOGGER = Logger.getLogger(SdkManager.class.getName());
    private static final String REPORT_DIR = "./test-reports/";
    private static final String FALLBACK_EMULATOR_PATH =
            "D:\\Android Mobile Automation\\commandlinetools-win-11076708_latest\\emulator\\emulator.exe";
    private static final long EMULATOR_BOOT_TIMEOUT_MS = 120_000L;
    private static final long EMULATOR_POLL_INTERVAL_MS = 2_000L;

    private SdkManager() {
    }

    public static synchronized String ensureDeviceConnected(String udidParam, String avdNameParam) {
        if (!isBlank(udidParam)) {
            return udidParam.trim();
        }

        String udid = resolveDeviceUdid();
        if (udid != null && !udid.isEmpty() && isBlank(avdNameParam)) {
            return udid;
        }

        String emulatorExecutable = resolveEmulatorExecutable();
        String avdName = !isBlank(avdNameParam) ? avdNameParam.trim() : resolveAvdName(emulatorExecutable);
        LOGGER.info("Starting emulator AVD '" + avdName + "' using " + emulatorExecutable);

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

    public static String resolveDeviceUdid() {
        String configured = System.getProperty("udid", System.getenv("ANDROID_UDID"));
        if (configured != null && !configured.trim().isEmpty()) {
            return configured.trim();
        }
        return detectConnectedAdbDevice();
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
        String configured = ConfigLoader.get("avdName", System.getenv("ANDROID_AVD"));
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

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
