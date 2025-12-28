package testngtests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.HomePage;
import utils.ExcelUtils;
import pages.DealsPage;
import pages.BasketPage;
import pages.CheckoutPage;

public class PizzaHutTestNGTest {

    WebDriver driver;

    HomePage homePage;
    DealsPage dealsPage;
    BasketPage basketPage;
    CheckoutPage checkoutPage;
    
    @BeforeClass
    public void setup() {
        // 1️⃣ Read data from Excel
        ExcelUtils excel = new ExcelUtils("src/test/resources/pizzahut.xlsx", "Sheet1");
        excel.getCellData(1, 0);
        excel.getCellData(1, 1);
        excel.closeWorkbook();
    }

    @Parameters("url")
    @BeforeClass
    public void launchApplication(String url) {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);

        homePage = new HomePage(driver);
        dealsPage = new DealsPage(driver);
        basketPage = new BasketPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @Parameters({"location"})
    @Test
    public void validatePizzaHutCheckoutFlow(String location) {

        homePage.closePopup();
        homePage.enterLocation(location);
        homePage.selectLocation();

        Assert.assertTrue(driver.getCurrentUrl().contains("deals"));

        dealsPage.clickSidesMenu();
        dealsPage.addFirstSideItemBelow200();

        Assert.assertTrue(basketPage.isItemPresentInBasket());
        Assert.assertFalse(basketPage.isCheckoutPriceDisplayed());

        dealsPage.clickDrinksMenu();
        dealsPage.addFirstDrink();
        dealsPage.addSecondDrink();

        basketPage.clickCheckoutButton();

        Assert.assertTrue(checkoutPage.isOnlinePaymentSelected());
        checkoutPage.selectCashPayment();
        Assert.assertTrue(checkoutPage.isIAgreeChecked());

        checkoutPage.enterCustomerDetails(
                "Test User",
                "9999999999",
                "testuser@gmail.com"
        );

        checkoutPage.clickApplyGiftCard();
        checkoutPage.selectVoucherOption();
        checkoutPage.enterVoucherCode("12345");
        checkoutPage.submitVoucher();

        Assert.assertTrue(checkoutPage.isVoucherErrorDisplayed());
        checkoutPage.closeVoucherPopup();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
