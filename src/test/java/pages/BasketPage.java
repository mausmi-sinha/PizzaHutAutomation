package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object class for Basket section
 * Covers:
 * - Basket item validation
 * - Checkout button
 * - Price visibility
 */
public class BasketPage {

    WebDriver driver;

    // =======================
    // CONSTRUCTOR
    // =======================
    public BasketPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // =======================
    // BASKET ITEMS
    // =======================

    // Any item displayed inside basket
    @FindBy(xpath = "//div[contains(@class,'basket-item')]")
    private WebElement basketItem;

    // Remove item button (pizza / side)
    @FindBy(xpath = "//button[contains(text(),'Remove')]")
    private WebElement removeItemButton;

    // =======================
    // CHECKOUT BUTTON
    // =======================

    // Checkout button
    @FindBy(xpath = "//button[contains(text(),'Checkout')]")
    private WebElement checkoutButton;

    // Checkout price (₹ amount)
    @FindBy(xpath = "//button[contains(text(),'₹')]")
    private WebElement checkoutPrice;

    // =======================
    // METHODS
    // =======================

    /** Validate item present in basket */
    public boolean isItemPresentInBasket() {
        try {
            return basketItem.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Validate checkout price is displayed */
    public boolean isCheckoutPriceDisplayed() {
        try {
            return checkoutPrice.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Remove item from basket */
    public void removeItemFromBasket() {
        removeItemButton.click();
    }

    /** Click Checkout button */
    public void clickCheckoutButton() {
        checkoutButton.click();
    }

    /** Validate basket page displayed */
    public boolean isBasketPageDisplayed() {
        try {
            return checkoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

	
}
