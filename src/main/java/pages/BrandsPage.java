package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class BrandsPage {

    private WebDriver driver;

    public BrandsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By bannerTitle = By.xpath("//h1[contains(@class, 'page-heading') and contains(text(), 'STARBUCKS')]");
    private By bannerImage = By.xpath("//div[contains(@class, 'banner')]//img[contains(@src, 'Starbucks-Banner-image')]");
    private By viewAllProductsCTA = By.cssSelector("a.viewAllLinkBtn");
    private By subBrandTiles = By.xpath("(//div[@class='brand-product-item']//a)[1]");
    private By tipsLearnMoreCTA = By.xpath("//div[contains(@class,'tips-trends')]//a[contains(text(),'Learn More')]");
    private By allImages = By.xpath("//img");
    private By ctas = By.xpath("//a[contains(@class,'cta')] | //button");
    private By footer = By.xpath("//footer");

    public boolean isBannerVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(bannerTitle));
            WebElement image = wait.until(ExpectedConditions.visibilityOfElementLocated(bannerImage));
            return title.isDisplayed() && image.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickViewAllProducts() {
        WebElement viewAll = driver.findElement(viewAllProductsCTA);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", viewAll);
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(viewAll));
        viewAll.click();
    }

    public void clickSubBrandByIndex(int index) {
        List<WebElement> subBrands = driver.findElements(subBrandTiles);
        if (subBrands.size() > index) {
            subBrands.get(index).click();
        }
    }

    public void clickTipsLearnMore() {
        driver.findElement(tipsLearnMoreCTA).click();
    }

    public boolean allImagesLoaded() {
        List<WebElement> images = driver.findElements(allImages);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (WebElement img : images) {
            boolean loaded = (Boolean) js.executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0", img);
            if (!loaded) return false;
        }
        return true;
    }

    public int getCtaCount() {
        return driver.findElements(ctas).size();
    }

    public boolean isFooterVisible() {
        return driver.findElements(footer).size() > 0;
    }

    public void clickBrandsButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement brandsButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"mobileMainMenu\"]/div/div/div/ul[1]/li/ul/li[2]/div/div[1]/a")));
        brandsButton.click();
    }

    public void clickStarbucksBrandTile() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement starbucksTile = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(@href, '/brand_starbucks') and .//span[contains(text(), 'STARBUCKS')]]")
        ));
        starbucksTile.click();
    }
}
