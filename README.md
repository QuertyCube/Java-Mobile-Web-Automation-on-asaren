# ASA-REN Automation Test

This project contains automated tests for the onboarding flow of [asaren-qa.web.app](https://asaren-qa.web.app), designed to run on Chrome mobile (Android) using Appium and Selenium.

## Prerequisites

- **Java 11+**
- **Maven**
- **Node.js** (for Appium)
- **Appium** (v2 recommended)
- **Android SDK & Emulator** (with Chrome installed)
- **ChromeDriver** matching the Chrome version on your emulator/device

## Project Structure

- `src/main/java/` - Core framework (driver, base classes)
- `src/test/java/` - Test cases, page actions, assertions, object repository
- `src/test/java/tests/MasterTest.java` - Main test class for onboarding flow

## Setup

### 1. Install Dependencies

```sh
npm install -g appium
mvn clean install
```

### 2. Start Android Emulator

- Launch your Android emulator (ensure Chrome is installed).

### 3. Start Appium Server

```sh
appium
```
Or use the custom AppiumServer class if you want to start it programmatically.

### 4. Ensure ChromeDriver Version Matches

- The ChromeDriver used by Appium **must match** the Chrome version on your emulator.
- You can specify the path to the correct ChromeDriver in your Appium server arguments or let Appium auto-download if configured.

### 5. Run the Test

From the project root, execute:

```sh
mvn test -Dtest=tests.MasterTest
```

Or to run all tests:

```sh
mvn test
```

### Run a Specific Test Method

To run only the `UserUnableProceedWithWeightOrHeightInvalidInput` test:

```sh
mvn test -Dtest=MasterTest#UserUnableProceedWithWeightOrHeightInvalidInput
```

To run only the `UserCanCompleteAllStepsAndSeePredictedBiologicalAge` test:

```sh
mvn test -Dtest=MasterTest#UserCanCompleteAllStepsAndSeePredictedBiologicalAge
```

## Configuration

- Platform and driver settings are managed in [`base/AppData.java`](src/main/java/base/AppData.java) and [`driver/AppFactory.java`](src/main/java/driver/AppFactory.java).
- By default, the platform is set to `android` for mobile web testing.

## Troubleshooting

- **DevTools Disconnected Error:**  
  Ensure ChromeDriver and Chrome versions match.
- **Appium Not Starting:**  
  Check Node.js and Appium installation, and that the port (default 4723) is free.
- **Element Not Found:**  
  Make sure the emulator is running and the website is accessible.

## Useful Commands

- **Clean and build:**  
  `mvn clean install`
- **Run a specific test:**  
  `mvn test -Dtest=tests.MasterTest`

---

## Android Emulator/Device Setup

To run the tests on Chrome mobile via Appium, you need an Android emulator or real device with Chrome installed and configured. Here’s how to set it up:

### 1. Create and Start an Android Emulator

- Open Android Studio > Device Manager > Create Device.
- Choose a device (e.g., Pixel 5) and select a system image (Android 14.0 recommended).
- Finish setup and start the emulator.

### 2. Ensure Chrome is Installed

- Most emulators come with Chrome pre-installed. If not, install it via Google Play Store on the emulator or use the APK:
  ```sh
  adb install path/to/chrome.apk
  ```

### 3. Check Device Name and Platform Version

- The default configuration in `AppFactory.java` uses:
  - Device Name: `emulator-5554`
  - Platform Version: `14.0`
- You can check running devices with:
  ```sh
  adb devices
  ```
- Adjust these values in `AppFactory.java` if your emulator/device uses a different name or version.

### 4. Enable Developer Options & USB Debugging (for real devices)

- On your Android device: Settings > About phone > Tap "Build number" 7 times.
- Go to Settings > Developer options > Enable "USB debugging".

### 5. Connect Device/Emulator

- Start your emulator from Android Studio or via command line:
  ```sh
  emulator -avd <your_avd_name>
  ```
- For real devices, connect via USB and ensure it appears in `adb devices`.

### 6. Verify ChromeDriver Compatibility

- The Chrome version on your emulator/device must match the ChromeDriver version used by Appium.
- You can specify the ChromeDriver path in Appium if needed.

---
