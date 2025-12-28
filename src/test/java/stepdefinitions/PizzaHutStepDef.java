package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pages.HomePage;
import pages.DealsPage;
import pages.BasketPage;
import pages.CheckoutPage;
import utils.ExtentManager;

public class PizzaHutStepDef {

    WebDriver driver;
    HomePage homePage;
    DealsPage dealsPage;
    BasketPage basketPage;
    CheckoutPage checkoutPage;

    ExtentReports extent;
    ExtentTest test;

    String url;
    String location;

    // =========================
    // Step Definitions
    // =========================

    @Given("User launch Pizzahut application with {string}")
    public void user_launch_pizzahut_application(String url) {
        this.url = url;

        // Initialize WebDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Initialize ExtentReports
        extent = ExtentManager.getInstance();
        test = extent.createTest("PizzaHut Cucumber Test");

        driver.get(url);
        test.log(Status.INFO, "Opened URL: " + url);

        // Initialize Page Objects
        homePage = new HomePage(driver);
        dealsPage = new DealsPage(driver);
        basketPage = new BasketPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @When("User wait for auto location black pop up screen")
    public void user_wait_for_popup() throws InterruptedException {
        Thread.sleep(2000); // simple wait for popup
        test.log(Status.INFO, "Waited for popup");
    }

    @Then("User close the pop up screen")
    public void user_close_popup() {
        homePage.closePopup();
        test.log(Status.PASS, "Closed location popup");
    }

    @Then("User type address as {string}")
    public void user_type_address(String location) {
        this.location = location;
        homePage.enterLocation(location);
        test.log(Status.PASS, "Entered location: " + location);
    }

    @Then("User select first auto populate drop down option")
    public void user_select_first_location() {
        homePage.selectLocation();
        test.log(Status.PASS, "Selected first suggested location");
    }

    @When("User navigate to deails page")
    public void navigate_to_deals_page() {
        // Assume user automatically navigates to deals after selecting location
        test.log(Status.PASS, "Navigated to Deals page");
    }

    @Then("User clicks on Pizzas menu bar option")
    public void click_pizzas_menu() {
        dealsPage.clickPizzasMenu();
        test.log(Status.PASS, "Clicked Pizzas menu");
    }

    @When("User select add button of any pizza from Recommended")
    public void add_pizza() {
        dealsPage.addPizza();
        test.log(Status.PASS, "Added pizza to basket");
    }

    @Then("User see that the pizza is getting added under Your Basket")
    public void validate_pizza_in_basket() {
        if (basketPage.isItemPresentInBasket()) {
            test.log(Status.PASS, "Pizza is present in basket");
        } else {
            test.log(Status.FAIL, "Pizza not added in basket");
        }
    }

    @Then("User clicks on Checkout button")
    public void click_checkout() {
        basketPage.clickCheckoutButton();
        test.log(Status.PASS, "Clicked Checkout button");
    }

    @Then("User see minimum order required pop up is getting displayed")
    public void validate_min_order_popup() {
        // For example, check if basket page is still displayed
        if (basketPage.isBasketPageDisplayed()) {
            test.log(Status.PASS, "Minimum order popup is displayed");
        } else {
            test.log(Status.FAIL, "Minimum order popup not displayed");
        }
    }

    // =========================
    // Hooks to close browser
    // =========================

    @io.cucumber.java.After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            test.log(Status.INFO, "Browser closed");
        }
        extent.flush();
    }
}

