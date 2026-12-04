package core;

import io.appium.java_client.android.AndroidDriver;

/**
 * Thread-safe manager for the active {@link AndroidDriver} instance per test thread.
 */
public final class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER_TL = new ThreadLocal<>();

    private DriverManager() {
    }

    public static AndroidDriver getDriver() {
        return DRIVER_TL.get();
    }

    public static void setDriver(AndroidDriver driver) {
        if (driver == null) {
            DRIVER_TL.remove();
        } else {
            DRIVER_TL.set(driver);
        }
    }

    public static void quitDriver() {
        AndroidDriver current = DRIVER_TL.get();
        try {
            if (current != null) {
                current.quit();
            }
        } finally {
            DRIVER_TL.remove();
        }
    }
}
