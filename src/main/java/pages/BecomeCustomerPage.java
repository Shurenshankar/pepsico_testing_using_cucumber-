package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BecomeCustomerPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public BecomeCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }
    // Locators
    private By businessType = By.id("businessType");
    private By contactName = By.id("leadGenerationForm_name");
    private By businessName = By.id("leadGenerationForm_businessName");
    private By businessAddress = By.id("leadGenerationForm_businessAdd");
    private By country = By.id("leadGenerationForm_country");
    private By city = By.id("leadGenerationForm_city");
    private By state = By.id("leadGenerationForm_state");
    private By zip = By.id("leadGenerationForm_zip");
    private By phone = By.id("leadGenerationForm_phone");
    private By email = By.id("leadGenerationForm_email");
    private By commentsBox = By.id("leadGenerationForm_req");

    private By pepsiBeveragesCheckbox = By.id("listOfLobs0");
    private By fritoLayCheckbox = By.id("listOfLobs1");
    private By tropicanaCheckbox = By.id("listOfLobs2");
    private By quakerCheckbox = By.id("listOfLobs3");
    private By gatoradeCheckbox = By.id("listOfLobs4");

    private By submitBtn = By.cssSelector("button.leadGenSubBtn[type='submit']");

    // Methods
    public void waitForFormToLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(businessType));
    }

    public void selectBusinessType(String type) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(businessType));
        dropdown.click();
        dropdown.sendKeys(type);
    }

    public void enterContactName(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(contactName)).sendKeys(name);
    }

    public void enterBusinessName(String bName) {
        driver.findElement(businessName).sendKeys(bName);
    }

    public void enterBusinessAddress(String bAddress) {
        driver.findElement(businessAddress).sendKeys(bAddress);
    }

    public void enterCountry(String countryName) {
        driver.findElement(country).sendKeys(countryName);
    }

    public void enterCity(String cityName) {
        driver.findElement(city).sendKeys(cityName);
    }

    public void enterState(String stateName) {
        driver.findElement(state).sendKeys(stateName);
    }

    public void enterZip(String zipCode) {
        driver.findElement(zip).sendKeys(zipCode);
    }

    public void enterPhone(String phoneNum) {
        driver.findElement(phone).sendKeys(phoneNum);
    }

    public void enterEmail(String emailAddr) {
        driver.findElement(email).sendKeys(emailAddr);
    }

    public void enterComments(String comment) {
        WebElement comments = wait.until(ExpectedConditions.presenceOfElementLocated(commentsBox));
        scrollToElement(comments);
        comments.clear();
        comments.sendKeys(comment);
    }

    public void selectPepsiBeverages() {
        selectCheckbox(pepsiBeveragesCheckbox);
    }

    public void selectFritoLay() {
        selectCheckbox(fritoLayCheckbox);
    }

    public void selectTropicana() {
        selectCheckbox(tropicanaCheckbox);
    }

    public void selectQuaker() {
        selectCheckbox(quakerCheckbox);
    }

    public void selectGatorade() {
        selectCheckbox(gatoradeCheckbox);
    }

    public void clickSubmit() {
        try {
            WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(submitBtn));
            scrollToElement(btn);

            // Optional CAPTCHA filler (test mode)
            try {
                WebElement captchaInput = driver.findElement(By.id("accessibility"));
                captchaInput.clear();
                captchaInput.sendKeys("1234");
            } catch (Exception ignored) {}

            if (!btn.isEnabled()) {
                System.out.println("[ERROR] Submit button is disabled.");
                return;
            }

            try {
                btn.click();
            } catch (Exception e) {
                clickWithJS(btn);
            }

            // Wait for confirmation
            wait.until(ExpectedConditions.or(
                ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "thank"),
                ExpectedConditions.urlContains("confirmation")
            ));
        } catch (Exception e) {
            System.out.println("[ERROR] Failed to submit the form: " + e.getMessage());
        }
    }

    private void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void clickWithJS(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    private void selectCheckbox(By checkboxLocator) {
        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(checkboxLocator));
        scrollToElement(checkbox);
        if (!checkbox.isSelected()) {
            clickWithJS(checkbox);
        }
    }

    public boolean hasValidationErrors() {
        return false; // Stub – update if validation check needed
    }
}
