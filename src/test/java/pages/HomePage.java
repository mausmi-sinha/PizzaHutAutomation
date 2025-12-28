package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[contains(text(),'Allow')]")
    WebElement locationPopup;

    @FindBy(id = "delivery")
    WebElement deliveryTextbox;

    @FindBy(xpath = "//div[@role='option']")
    WebElement firstLocation;

    public void closePopup() {
        locationPopup.click();
    }

    public void enterLocation(String location) {
        deliveryTextbox.sendKeys(location);
    }

    public void selectLocation() {
        firstLocation.click();
    }
}
