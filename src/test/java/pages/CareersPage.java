package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class CareersPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//li[@id='menu-item-80']/a")
    WebElement careersLink;

    @FindBy(xpath = "//a[contains(@class,'elementor-button') and contains(.,'Click here')]")
    WebElement clickHereButton;

    @FindBy(xpath = "//div[@class='flex-column text-center']//h1")
    WebElement headlineText;

    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void openWebsite() {
        driver.get("https://www.healthasyst.com/");
    }

    public void clickOnCareers() {
        wait.until(ExpectedConditions.elementToBeClickable(careersLink)).click();
    }

    public void clickOnClickHereButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", clickHereButton);
        wait.until(ExpectedConditions.elementToBeClickable(clickHereButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickHereButton);

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
    }

    public String getHeadlineText() {
        wait.until(ExpectedConditions.visibilityOf(headlineText));
        String text = headlineText.getText();
        System.out.println("Text on Careers Page: " + text);
        return text;
    }
}
