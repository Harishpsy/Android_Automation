# CareersCloud Android Automation Framework

Automated UI testing framework for the **CareersCloud** (`com.affairscloud`) Android application, built with **Java 23**, **Appium (UiAutomator2)**, **TestNG**, **Maven**, and **ExtentReports**.

---

## Tech Stack

- **Language**: Java 23
- **Build Tool**: Maven (`pom.xml`)
- **Mobile Automation**: Appium Java Client `9.3.0` / Selenium `4.28.1`
- **Test Runner**: TestNG `7.10.2`
- **Reporting**: ExtentReports `5.1.2` (Spark HTML report + screenshots)

---

## Prerequisites

1. **Java JDK 23** installed and configured on `PATH`.
2. **Apache Maven 3.9+** (`mvn` / `mvn.cmd`).
3. **Appium Server** installed globally (`appium` available on `PATH`) with the `uiautomator2` driver.
4. **Android SDK / ADB** (`adb` available on `PATH`) and either:
   - One or more connected Android devices / running emulators (`adb devices`), **or**
   - An Android AVD configured (auto-started if no device is connected).

---

## How to Run the Code

1. **Verify tools & connected device(s)**:
   ```powershell
   java -version
   appium -v
   adb devices
   ```
   > If no device/emulator is running, `Base` will automatically launch your AVD (or pass `-DavdName=<your_avd>`).

2. **Navigate to the project root**:
   ```powershell
   cd "d:\Android Mobile Automation\Android 2025\Android_Automation"
   ```

3. **Compile the project**:
   ```powershell
   mvn.cmd clean compile
   ```
   *(If `mvn.cmd` is not on `PATH`, use its full path, e.g. `& "D:\Android Mobile Automation\apache-maven-3.9.9\bin\mvn.cmd" clean compile`.)*

4. **Run a test suite** (Appium auto-starts if port `4723` is not already running):
   - **Smoke suite** (fast health check — 10 tests):
     ```powershell
     mvn.cmd test "-DsuiteXmlFile=testng-smoke.xml"
     ```
   - **End-to-End suite** (complete user journey — 20 tests):
     ```powershell
     mvn.cmd test "-DsuiteXmlFile=testng-e2e.xml"
     ```
   - **Regression suite** (all 42 tests):
     ```powershell
     mvn.cmd test "-DsuiteXmlFile=testng-regression.xml"
     ```
   - **3-Device Parallel suite** (update `udid` values in `testng-parallel.xml` first if needed):
     ```powershell
     mvn.cmd test "-DsuiteXmlFile=testng-parallel.xml"
     ```
   - **Run against a specific device or APK**:
     ```powershell
     mvn.cmd test "-DsuiteXmlFile=testng-smoke.xml" "-Dudid=emulator-5554" "-DappPath=C:\path\to\app.apk"
     ```

5. **View the report** after execution:
   Open `./test-reports/Android_Test_Report.html` in a browser.

---

## Project Structure

```text
Android_Automation/
├── pom.xml                         # Maven dependencies & Surefire suiteXmlFile config
├── testng.xml                      # Default full suite
├── testng-smoke.xml                # Smoke suite (10 critical-path tests)
├── testng-regression.xml           # Regression suite (all 42 tests)
├── testng-e2e.xml                  # End-to-End user journey suite (20 tests)
├── testng-parallel.xml             # 3-device parallel runner (split by module)
├── src/main/java/
│   ├── Setup/
│   │   ├── Base.java               # Thread-safe driver, Appium/emulator lifecycle, ExtentReports
│   │   ├── BaseActions.java        # Shared waits, clicks, scroll helpers, actions
│   │   └── TestCases.java          # TestNG test definitions, priorities, and suite groups
│   ├── LoginPage/                  # Google login flow
│   ├── Menu/                       # Side menu, Profile, My Courses, My eBooks, Notes, Settings, etc.
│   ├── Homepage/                   # Preference banner, Notifications, Homepage eBooks & Articles
│   ├── AllCourse/                  # All Courses, Filters, Subscribed & Non-Subscribed course tabs
│   ├── MyCourse/                   # My Courses & Search flows
│   ├── Doubts/                     # Doubts, Create Doubt, Filters, My Doubts, Answers, Followed, Points
│   └── Logout/                     # Logout flow
├── test-reports/                   # Generated Extent HTML report, Appium & emulator logs
└── screenshots/                    # Captured test & failure screenshots
```

---

## Automatic Appium & Emulator Lifecycle

`Setup.Base` automatically manages the test environment:

- **Appium Server**: Before tests start, `Base.ensureAppiumRunning()` checks `http://127.0.0.1:4723/status` (or the configured `appiumUrl`). If not already listening, it starts `appium` automatically, logs output to `./test-reports/appium-server-<port>.log`, and stops all started Appium processes in `@AfterSuite`.
- **Android Emulator**: If no ADB device is attached, `Base.ensureDeviceConnected()` locates `emulator.exe` (via `ANDROID_HOME` / `ANDROID_SDK_ROOT`), boots the AVD (`-DavdName`, `ANDROID_AVD`, or first AVD from `emulator -list-avds`), and waits for `sys.boot_completed == 1`.

---

## Test Suites & Commands

### 1. Default Suite (All Tests)
```powershell
mvn.cmd test
```

### 2. Smoke Suite (`testng-smoke.xml`)
Runs 10 critical-path tests (`login`, `openMenu`, `profile`, `allCourses`, `myCourse`, `myEbooks`, `preferenceBanner`, `allCourseTab`, `doubts`, `logout`).
```powershell
mvn.cmd test "-DsuiteXmlFile=testng-smoke.xml"
```

### 3. Regression Suite (`testng-regression.xml`)
Runs all 42 tests across every module.
```powershell
mvn.cmd test "-DsuiteXmlFile=testng-regression.xml"
```

### 4. End-to-End Suite (`testng-e2e.xml`)
Runs a 20-test sequential user journey from login through menu, homepage, courses, my course, doubts, and logout.
```powershell
mvn.cmd test "-DsuiteXmlFile=testng-e2e.xml"
```

### 5. 3-Device Parallel Suite (`testng-parallel.xml`)
Runs 3 modules simultaneously across 3 devices (`parallel="tests" thread-count="3"`):

| Test Block | Default `udid` | Appium URL | `systemPort` | Modules Covered |
| :--- | :--- | :--- | :--- | :--- |
| `Device-1-Menu-Home` | `emulator-5554` | `http://127.0.0.1:4723` | `8201` | Login, Menu, Preference, Notification, Preference Banner, Homepage |
| `Device-2-Courses` | `emulator-5556` | `http://127.0.0.1:4725` | `8202` | Login, All Courses, Filters, Subscribed/Non-Subscribed, My Course |
| `Device-3-Doubts-Logout` | `emulator-5558` | `http://127.0.0.1:4727` | `8203` | Login, Doubts, Logout |

> Update the `udid` parameters in `testng-parallel.xml` to match your connected `adb devices` if they differ.

```powershell
mvn.cmd test "-DsuiteXmlFile=testng-parallel.xml"
```

---

## Optional Maven / System Properties

| Property | Default | Description |
| :--- | :--- | :--- |
| `-DsuiteXmlFile` | `testng.xml` | TestNG XML suite file to execute |
| `-Dudid` | Auto-detected | Target Android device/emulator UDID |
| `-DappiumUrl` | `http://127.0.0.1:4723` | Appium server URL |
| `-DsystemPort` | Auto | UiAutomator2 `systemPort` (set per device in parallel runs) |
| `-DavdName` | First AVD in SDK | AVD name to auto-boot if no device is connected |
| `-DappPath` | *(empty)* | Optional `.apk` path to install before running |
| `-DnoReset` | `true` | Preserve app state (`true`) or reset app data (`false`) |

---

## Reports & Logs

- **HTML Report**: `./test-reports/Android_Test_Report.html`
- **Appium Logs**: `./test-reports/appium-server-<port>.log`
- **Emulator Log**: `./test-reports/emulator.log`
- **Screenshots**: `./screenshots/`
