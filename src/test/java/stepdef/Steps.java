package stepdef;

import pages.CareersPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Steps {

    WebDriver driver;
    CareersPage careersPage;

    @Given("User opens the Healthasyst website")
    public void user_opens_the_healthasyst_website() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        careersPage = new CareersPage(driver);
        careersPage.openWebsite();
    }

    @When("User clicks on the Careers link")
    public void user_clicks_on_the_careers_link() {
        careersPage.clickOnCareers();
    }

    @When("User clicks on the Click here button to open careers page")
    public void user_clicks_on_the_click_here_button_to_open_careers_page() {
        careersPage.clickOnClickHereButton();
    }

    @Then("Verify that the text Be a part of building something great is displayed")
    public void verify_that_the_text_be_a_part_of_building_something_great_is_displayed() {
        String actualText = careersPage.getHeadlineText();
        System.out.println("Extracted text: " + actualText);
        Assert.assertEquals(actualText.trim(), "Be a part of building something great");
        driver.quit();
    }
}
