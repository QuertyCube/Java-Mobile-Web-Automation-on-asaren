package assertion;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import driver.AppDriver;
import objectrepository.MasterObject;

/**
 * MasterAssertion provides assertion utilities for onboarding flow validation.
 */
public class MasterAssertion {

    private final MasterObject masterObject = new MasterObject(AppDriver.getCurrentDriver());

    /**
     * Assert that a WebElement is disabled.
     * @param element the WebElement to check
     */
    public void assertElementDisabled(WebElement element) {
        Assert.assertFalse(element.isEnabled(), "Element '" + element + "' should be disabled.");
    }

    /**
     * Assert that a WebElement is not clickable (not enabled or not displayed).
     * @param element the WebElement to check
     */
    public void assertElementCantClickable(WebElement element) {
        boolean clickable = element.isEnabled() && element.isDisplayed();
        Assert.assertFalse(clickable, "Element '" + element + "' should not be clickable (either not enabled or not displayed).");
    }

    /**
     * Assert that the final result page is displayed correctly.
     */
    public void assertFinalResult() {
        WebDriverWait wait = new WebDriverWait(AppDriver.getCurrentDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(masterObject.estimatedAge));
        Assert.assertTrue(masterObject.estimatedAge.isDisplayed(), "Estimated age should be displayed.");
        Assert.assertTrue(masterObject.differenceAgeOlder.isDisplayed(), "Difference age should be displayed.");
        Assert.assertTrue(masterObject.healthOverviewComponent.isDisplayed(), "Health overview should be displayed.");
        Assert.assertTrue(masterObject.subtitleAnalysis.isDisplayed(), "Subtitle analysis should be displayed.");
    }
}
