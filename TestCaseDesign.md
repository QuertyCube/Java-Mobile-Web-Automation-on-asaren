# Asaren - QA Test Cases

This document contains selected manual test cases for the Asaren onboarding process. Each case is written in behavior-driven format to clearly communicate the scenario, action, and expected outcome.

---

### Test Case ID: TC_ASA_001

**Title**: As a User, I Want to Complete All Steps So I Can View My Predicted Biological Age

**Steps to Reproduce**:

1. Open [https://asaren-qa.web.app](https://asaren-qa.web.app)
2. Complete all onboarding forms until the **Medical Upload** screen
3. Click **“I will do it later”** to skip the upload
4. On the Submit screen, tap and hold the **“Tap and Hold to Start”** button
5. Wait until the loading animation reaches 100%

**Expected Result**:
User is redirected to the final result screen displaying the **Asa Age** and insight summary.

---

### Test Case ID: TC_ASA_002

**Title**: As a User, I Should Not Be Able to Proceed If Weight or Height Inputs Are Invalid

**Steps to Reproduce**:

1. Open [https://asaren-qa.web.app](https://asaren-qa.web.app)
2. Complete the forms until the **“Help me understand your body better”** screen
3. Enter **-55** for weight and **-170** for height
4. Attempt to click the **Next** button

**Expected Result**:
The **Next** button should remain disabled or have no effect. Invalid values must be rejected by validation.

---

### Test Case ID: TC_ASA_003

**Title**: As a User, I Want to Navigate Back Without Losing My Previously Entered Data

**Steps to Reproduce**:

1. Open [https://asaren-qa.web.app](https://asaren-qa.web.app)
2. Click **“Get started today!”**
3. On the first question screen, select **“Improve Overall Healthspan”** and click **Next**
4. On the next page, click **Back**
5. Click **Next** again

**Expected Result**:
The previously selected option (**“Improve Overall Healthspan”**) should still be selected and retained.

---

### Test Case ID: TC_ASA_010

**Title**: As a User, I Should Not Be Able to Proceed Without Selecting Any Health Goal

**Steps to Reproduce**:

1. Open [https://asaren-qa.web.app](https://asaren-qa.web.app)
2. Click **“Get started today!”**
3. On the health goal question screen, leave all options unselected
4. Attempt to click **Next**

**Expected Result**:
The **Next** button should remain inactive or unresponsive if no health goal is selected.

---

### Test Case ID: TC_ASA_009

**Title**: As a User, I Want to Skip Medical Upload and Still Be Able to Submit My Data Successfully

**Steps to Reproduce**:

1. Complete all onboarding forms until the **Medical Upload** screen
2. Click **“I will do it later”**
3. On the Submit screen, tap and hold the **“Tap and Hold to Start”** button
4. Wait until the loading completes

**Expected Result**:
User is directed to the final result screen showing the **Asa Age** and insights, without any errors.
