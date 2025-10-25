package tests;

import base.AppData;
import base.BaseTest;
import driver.AppDriver;
import objectrepository.MasterObject;
import pageaction.MasterPage;
import assertion.MasterAssertion;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class MasterTest extends BaseTest {
    MasterPage masterPage;
    MasterObject masterObject;
    MasterAssertion masterAssertion;

    @BeforeClass
    public void setup() {
        AppData.platform = "android";
        masterPage = new MasterPage();
        masterObject = new MasterObject(AppDriver.getCurrentDriver());
        masterAssertion = new MasterAssertion();
    }

    @Test(priority = 1)
    public void UserUnableProceedWithWeightOrHeightInvalidInput() {
        // Get started
        masterPage.getStartedPage();

        // Which health goal best describes you? (SINGLE SELECT)
        masterPage.healthGoalPage();
        masterPage.clickOnElement(masterObject.buttonNext);

        // Do you have any conditions that affect your lifestyle? (MULTI SELECT)
        masterPage.conditionsLifestylePage();
        masterPage.clickOnElement(masterObject.buttonNext);

        // Tell us about yourself
        masterPage.tellAboutYourselfPage();
        masterPage.clickOnElement(masterObject.buttonNext);

        // Help me understand your body better
        masterPage.fillWeightAndHeight("-50", "-150");
        masterPage.clickOnElement(masterObject.buttonNext);

        masterAssertion.assertElementDisabled(masterObject.buttonNext);
        masterAssertion.assertElementCantClickable(masterObject.buttonNext);
        masterPage.clickOnElement(masterObject.buttonNext);
    }

    @Test(priority = 2)
    public void UserCanCompleteAllStepsAndSeePredictedBiologicalAge() {
        // Get started
        masterPage.getStartedPage();

        // Which health goal best describes you? (SINGLE SELECT)
        masterPage.healthGoalPage();
        masterPage.clickOnElement(masterObject.buttonNext);

        // Do you have any conditions that affect your lifestyle? (MULTI SELECT)
        masterPage.conditionsLifestylePage();
        masterPage.clickOnElement(masterObject.buttonNext);

        // Tell us about yourself
        masterPage.tellAboutYourselfPage();
        masterPage.clickOnElement(masterObject.buttonNext);

        // Help me understand your body better
        masterPage.fillWeightAndHeight("50", "150");
        masterPage.clickOnElement(masterObject.buttonNext);

        // Describe your Physical Activity
        masterPage.descPhysicalActivityPage();

        // On daily average, how would you describe
        masterPage.dailyAverageEmotionPage();

        // Give us a taste of your typical day
        masterPage.tasteTypicalDayPage();

        // What is your current smoking status?
        masterPage.smokingStatusPage();

        // Have you been diagnosed with the following conditions
        masterPage.diagnosedConditionsPage();

        // Has either of your parents been diagnosed with the following conditions:
        masterPage.parentDiagnosedPage();

        // You're almost there!
        masterPage.medicalSourcePage();

        // congratulation!
        masterPage.congratulationPage();

        // continue
        masterPage.loadingPage();

        // handle pop up Save Progress
        masterPage.finalResultPage();
        masterAssertion.assertFinalResult();
    }

    @AfterClass
    public void clearCookiesAndData() {
        try {
            AppDriver.getCurrentDriver().manage().deleteAllCookies();
            ((JavascriptExecutor) AppDriver.getCurrentDriver()).executeScript("window.localStorage.clear();");
            ((JavascriptExecutor) AppDriver.getCurrentDriver()).executeScript("window.sessionStorage.clear();");
        } catch (Exception e) {
            System.out.println("Failed to clear browser data: " + e.getMessage());
        }
    }
}
