package objectrepository;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MasterObject {
    public MasterObject(WebDriver driver) {
        PageFactory.initElements(driver, this); 
    }

    @FindBy(xpath = "//ion-button[@data-testid='button-onboard' and contains(normalize-space(text()), 'Get')]")
    public WebElement buttonOnboard;

    @FindBy(xpath = "//ion-button[@data-testid='button-onboard' and contains(normalize-space(text()), 'Next')]")
    public WebElement buttonNext;

    public String singleOptionButton = "//ion-item[@data-testid='option-%s']";

    @FindBy(xpath = "//ion-input[@data-testid='onboarding-healthgoals-input-others']//input")
    public WebElement othersInputField;

    @FindBy(xpath = "//ion-item[@data-testid='onboarding-dob-item-datepicker']")
    public WebElement datePicker;

    @FindBy(id = "confirm-button")
    public WebElement confirmButtonDatePicker;

    @FindBy(xpath = "//ion-card[@data-testid='onboarding-gender-item-male']")
    public WebElement cardGenderMale;

    @FindBy(xpath = "//ion-card[@data-testid='onboarding-gender-item-female']")
    public WebElement cardGenderFemale;

    @FindBy(xpath = "//ion-item[@data-testid='onboarding-ethnicity-item-value']")
    public WebElement dropdownEthnicity;


    public String singleOptionEthnicity="//ion-item[@data-testid='onboarding-ethnicity-option-%s']";

    @FindBy(xpath = "//ion-input[@data-testid='onboarding-ethnicity-input-others']")
    public WebElement fieldOtherEthnicity;


    @FindBy(xpath = "//*[@data-testid='weight-input']//input")
    public WebElement weightField ;

    @FindBy(xpath = "//*[@data-testid='onboarding-height-item-input']//input")
    public WebElement heightField;

    public String ionInputById = "css:input#ion-input-1";

    @FindBy(xpath = "//*[@data-testid='activity-modal-placeholder']")
    public WebElement activityModalPlaceholder;

    public String multipleOptionActivity="//ion-item[@data-testid='activity-modal-option-%s']";

    @FindBy(xpath = "//ion-button[@data-testid='onboarding-activity-modal-button-add']")
    public WebElement buttonAddActivity;

    public String activityChip = "//*[@data-testid='onboarding-activity-chip-%s']"; // yg muncul habis pilih activity

    public String buttonDailyAverageEmotion= "//ion-button[@data-testid='onboarding-dailyaverage-button-emotion-db%s']";

    @FindBy(xpath = "//ion-button[@data-testid='counter-button-increment']")
    public WebElement buttonIncrement;

    @FindBy(xpath = "//ion-button[@data-testid='counter-button-decrement']")
    public WebElement buttonDecrement;

    @FindBy(xpath = "//ion-item[@data-testid='onboarding-smoking-habit-item-never']")
    public WebElement itemSmokingHabitNever;

    @FindBy(xpath = "//ion-item[@data-testid='onboarding-smoking-habit-item-former']")
    public WebElement itemSmokingHabitFormer;

    @FindBy(xpath = "//ion-item[@data-testid='onboarding-smoking-habit-item-current']")
    public WebElement itemSmokingHabitCurrent;

    public String diagnosed = "//ion-item[@data-testid='onboarding-personaldisease-item-%s']";

    public String parentDiagnosed = "//ion-item[@data-testid='onboarding-parenthistorydisease-item-%s']";

    @FindBy(xpath = "//ion-button[@data-testid='onboarding-medicalsource-button-skip']")
    public WebElement buttonSkipMedicalSource;

    @FindBy(xpath = "//ion-button[@data-testid='onboarding-skip-button-skip']")
    public WebElement buttonSkipOnboarding;

    @FindBy(xpath = "//*[@data-testid='onboarding-congratulations-progress-container']")
    public WebElement buttonCongratulation;

    public WebElement StringToWebElement(WebDriver driver, String xpath,String option) {
        xpath = String.format(xpath, option);
        return driver.findElement(org.openqa.selenium.By.xpath(xpath));
    }

    @FindBy(xpath = "//*[@data-testid='estimated-age']")
    public WebElement estimatedAge;

    @FindBy(xpath = "//*[@data-testid='difference-age-older']")
    public WebElement differenceAgeOlder;

    @FindBy(xpath = "//*[@data-testid='lwb-home-content-component-health-overview']")
    public WebElement healthOverviewComponent;

    @FindBy(xpath = "//*[@data-testid='subtitle-analysis']")
    public WebElement subtitleAnalysis;
}
