package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Class for Checkout Page
 * Covers:
 * - Payment options
 * - I Agree checkbox
 * - Customer details
 * - Gift card / voucher flow
 */
public class CheckoutPage {

    WebDriver driver;

    // =======================
    // CONSTRUCTOR
    // =======================
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // =======================
    // PAYMENT OPTIONS
    // =======================

    @FindBy(xpath = "//input[@value='ONLINE']")
    private WebElement onlinePaymentRadio;

    @FindBy(xpath = "//input[@value='COD']")
    private WebElement cashPaymentRadio;

    // =======================
    // I AGREE CHECKBOX
    // =======================

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement iAgreeCheckbox;

    // =======================
    // CUSTOMER DETAILS
    // =======================

    @FindBy(name = "name")
    private WebElement nameField;

    @FindBy(name = "mobile")
    private WebElement mobileField;

    @FindBy(name = "email")
    private WebElement emailField;

    // =======================
    // GIFT CARD / VOUCHER
    // =======================

    @FindBy(xpath = "//span[contains(text(),'Apply Gift Card')]")
    private WebElement applyGiftCardLink;

    @FindBy(xpath = "//span[contains(text(),'Voucher')]")
    private WebElement voucherOption;

    @FindBy(xpath = "//input[@placeholder='Enter voucher code']")
    private WebElement voucherCodeField;

    @FindBy(xpath = "//button[contains(text(),'Submit')]")
    private WebElement submitVoucherButton;

    @FindBy(xpath = "//p[contains(text(),'incorrect')]")
    private WebElement voucherErrorMessage;

    @FindBy(xpath = "//button[contains(@aria-label,'close')]")
    private WebElement closeVoucherPopup;

    // =======================
    // METHODS
    // =======================

    /** Validate Online Payment selected by default */
    public boolean isOnlinePaymentSelected() {
        return onlinePaymentRadio.isSelected();
    }

    /** Select Cash on Delivery payment */
    public void selectCashPayment() {
        cashPaymentRadio.click();
    }

    /** Validate I Agree checkbox checked by default */
    public boolean isIAgreeChecked() {
        return iAgreeCheckbox.isSelected();
    }

    /** Enter user details */
    public void enterCustomerDetails(String name, String mobile, String email) {
        nameField.clear();
        nameField.sendKeys(name);

        mobileField.clear();
        mobileField.sendKeys(mobile);

        emailField.clear();
        emailField.sendKeys(email);
    }

    /** Click Apply Gift Card link */
    public void clickApplyGiftCard() {
        applyGiftCardLink.click();
    }

    /** Select Voucher option */
    public void selectVoucherOption() {
        voucherOption.click();
    }

    /** Enter voucher code */
    public void enterVoucherCode(String code) {
        voucherCodeField.clear();
        voucherCodeField.sendKeys(code);
    }

    /** Submit voucher */
    public void submitVoucher() {
        submitVoucherButton.click();
    }

    /** Validate voucher error message */
    public boolean isVoucherErrorDisplayed() {
        return voucherErrorMessage.isDisplayed();
    }

    /** Close voucher popup */
    public void closeVoucherPopup() {
        closeVoucherPopup.click();
    }
}

