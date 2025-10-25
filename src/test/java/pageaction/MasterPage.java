package pageaction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import driver.AppDriver;
import io.appium.java_client.android.AndroidDriver;
import objectrepository.MasterObject;

/**
 * MasterPage contains main actions for running the onboarding flow on asaren-qa.web.app.
 * Used for automation testing on Chrome mobile (Appium).
 */
public class MasterPage {
    private MasterObject masterObject;

    /**
     * Constructor to initialize MasterPage and its elements.
     */
    public MasterPage() {
        PageFactory.initElements(AppDriver.getCurrentDriver(), this);
        masterObject = new MasterObject(AppDriver.getCurrentDriver());
        PageFactory.initElements(AppDriver.getCurrentDriver(), masterObject);
    }

    /**
     * Clicks an element using JavaScript after waiting for it to be visible and enabled.
     * @param element WebElement to click
     */
    public void clickOnElement(WebElement element) {
        new org.openqa.selenium.support.ui.WebDriverWait(AppDriver.getCurrentDriver(), Duration.ofSeconds(5))
                .until(driver -> element.isDisplayed() && element.isEnabled());
        JavascriptExecutor js = (JavascriptExecutor) AppDriver.getCurrentDriver();
        js.executeScript("arguments[0].click();", element);
        wait(2);
    }

    /**
     * Wait/delay in seconds.
     * @param seconds number of seconds
     */
    public void wait(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Step: Click the "Get Started" button on the onboarding page.
     */
    public void getStartedPage() {
        String url = "https://asaren-qa.web.app/onboard";
        wait(1);
        clickOnElement(masterObject.buttonOnboard);
        wait(3);
    }

    /**
     * Step: Select health goal (single select).
     */
    public void healthGoalPage() {
        String url = "https://asaren-qa.web.app/onboard/question";
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.singleOptionButton, "2").click();
        wait(1);
    }

    /**
     * Step: Select conditions that affect lifestyle (multi select).
     */
    public void conditionsLifestylePage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_conditions";
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.singleOptionButton, "1").click();
        wait(1);
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.singleOptionButton, "2").click();
        wait(1);
    }

    /**
     * Step: Fill in personal data (gender, date of birth, ethnicity).
     */
    public void tellAboutYourselfPage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_about_you";
        clickOnElement(masterObject.cardGenderMale);
        clickOnElement(masterObject.cardGenderFemale);
        wait(1);

        masterObject.datePicker.click();
        wait(1);

        // Handle shadow DOM for date picker
        WebElement host = AppDriver.getCurrentDriver().findElement(By.cssSelector("#datetime-dob"));
        SearchContext shadowRoot = host.getShadowRoot();
        WebElement actionContainer = shadowRoot
                .findElement(By.cssSelector(".datetime-action-buttons-container.sc-ion-buttons-ios"));
        WebElement doneButton = actionContainer.findElement(By.cssSelector("ion-button#confirm-button"));
        doneButton.click();

        wait(1);

        clickOnElement(masterObject.dropdownEthnicity);
        wait(1);
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.singleOptionEthnicity, "1").click();
        wait(1);
    }

    /**
     * Step: Fill in weight and height.
     * @param weight body weight
     * @param height body height
     */
    public void fillWeightAndHeight(String weight, String height) {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_bmi";
        masterObject.weightField.clear();
        masterObject.weightField.sendKeys(weight);
        masterObject.heightField.clear();
        masterObject.heightField.sendKeys(height);

        WebDriver currentDriver = AppDriver.getCurrentDriver();
        if (currentDriver instanceof AndroidDriver) {
            AndroidDriver driver = (AndroidDriver) currentDriver;
            if (driver.isKeyboardShown()) {
                try {
                    driver.hideKeyboard();
                } catch (Exception e) {
                    // Hide keyboard is optional
                }
            }
        }
        wait(1);
    }

    /**
     * Step: Fill in daily physical activity (slider & multi select).
     */
    public void descPhysicalActivityPage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_physical";
        WebElement slider1 = AppDriver.getCurrentDriver()
                .findElements(By.cssSelector("input[data-testid='range-value']")).get(0);
        JavascriptExecutor js = (JavascriptExecutor) AppDriver.getCurrentDriver();
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));",
                slider1, "3");

        masterObject.activityModalPlaceholder.click();
        wait(2);
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.multipleOptionActivity, "1").click();
        wait(2);
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.multipleOptionActivity, "2").click();
        wait(2);

        masterObject.buttonAddActivity.click();
        wait(2);
        clickOnElement(masterObject.buttonNext);
        wait(2);
    }

    /**
     * Step: Fill in daily average emotion (2 sliders & single select).
     */
    public void dailyAverageEmotionPage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_daily_avg";
        WebElement slider1 = AppDriver.getCurrentDriver()
                .findElements(By.cssSelector("input[data-testid='range-value']")).get(0);
        WebElement slider2 = AppDriver.getCurrentDriver()
                .findElements(By.cssSelector("input[data-testid='range-value']")).get(1);
        JavascriptExecutor js = (JavascriptExecutor) AppDriver.getCurrentDriver();
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));",
                slider1, "3");
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));",
                slider2, "5");

        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.buttonDailyAverageEmotion, "4")
                .click();
        clickOnElement(masterObject.buttonNext);
        wait(1);
    }

    /**
     * Step: Fill in daily eating pattern (slider & increment/decrement).
     */
    public void tasteTypicalDayPage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_daily_intake";
        WebElement slider1 = AppDriver.getCurrentDriver()
                .findElements(By.cssSelector("input[data-testid='range-value']")).get(0);

        JavascriptExecutor js = (JavascriptExecutor) AppDriver.getCurrentDriver();
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));",
                slider1, "3");
        masterObject.buttonDecrement.click();
        masterObject.buttonIncrement.click();
        masterObject.buttonIncrement.click();
        clickOnElement(masterObject.buttonNext);
        wait(1);
    }

    /**
     * Step: Select smoking status.
     */
    public void smokingStatusPage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_smoking_status";
        masterObject.itemSmokingHabitNever.click();
        masterObject.itemSmokingHabitFormer.click();
        masterObject.itemSmokingHabitCurrent.click();
        clickOnElement(masterObject.buttonNext);
        wait(1);
    }

    /**
     * Step: Select diagnosed conditions (multi select).
     */
    public void diagnosedConditionsPage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_self_diagnosis";

        // array 0-3
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.diagnosed, "1").click();
        clickOnElement(masterObject.buttonNext);
        wait(2);
    }

    /**
     * Step: Select diagnosed conditions for parents.
     */
    public void parentDiagnosedPage() {
        String url = "https://asaren-qa.web.app/onboard/question?q=ob_parent_diagnosis";
        // 0-2
        masterObject.StringToWebElement(AppDriver.getCurrentDriver(), masterObject.parentDiagnosed, "1").click();
        clickOnElement(masterObject.buttonNext);
        wait(2);
    }

    /**
     * Step: Skip medical source input.
     */
    public void medicalSourcePage() {
        String url = "https://asaren-qa.web.app/lwb/medical";
        // Click on the "Do it later" button
        masterObject.buttonSkipMedicalSource.click();
        wait(1);
        masterObject.buttonSkipOnboarding.click();
        wait(1);
    }

    /**
     * Step: Press and hold the congratulation button.
     */
    public void congratulationPage() {
        String url = "https://asaren-qa.web.app/onboard/submit";
        // press and hold the congratulation button
        Actions actions = new Actions(AppDriver.getCurrentDriver());
        actions
                .clickAndHold(masterObject.buttonCongratulation)
                .pause(Duration.ofSeconds(3))
                .release()
                .build()
                .perform();
        wait(5);
    }

    /**
     * Step: Wait for loading and click continue button.
     */
    public void loadingPage() {
        wait(2);
        AppDriver.getCurrentDriver().findElement(By.xpath(
                "//*[@class='h-11 w-max min-w-[180px] ios button button-round button-solid ion-activatable ion-focusable']"))
                .click();
    }

    /**
     * Step: Handle final result screen.
     */
    public void finalResultPage() {
        wait(2);
        AppDriver.getCurrentDriver().findElement(By.name("chevron-down-outline")).click();
        wait(2);
    }

}
