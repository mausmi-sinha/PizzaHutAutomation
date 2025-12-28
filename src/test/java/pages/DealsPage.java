package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object class for Deals / Menu pages
 * Covers:
 * - Sides
 * - Drinks
 * - Pizza navigation (if required)
 */
public class DealsPage {

    WebDriver driver;

    // =========================
    // CONSTRUCTOR
    // =========================
    public DealsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // =========================
    // MENU TABS
    // =========================

    @FindBy(xpath = "//span[text()='Sides']")
    private WebElement sidesMenu;

    @FindBy(xpath = "//span[text()='Drinks']")
    private WebElement drinksMenu;

    @FindBy(xpath = "//span[text()='Pizzas']")
    private WebElement pizzasMenu;

    // =========================
    // SIDES ITEMS
    // =========================

    // First side item (price generally below 200)
    @FindBy(xpath = "(//button[text()='Add'])[1]")
    private WebElement firstSideAddButton;

    // =========================
    // DRINKS ITEMS
    // =========================

    @FindBy(xpath = "(//button[text()='Add'])[1]")
    private WebElement firstDrinkAddButton;

    @FindBy(xpath = "(//button[text()='Add'])[2]")
    private WebElement secondDrinkAddButton;

    // =========================
    // METHODS
    // =========================

    /** Click on Sides menu */
    public void clickSidesMenu() {
        sidesMenu.click();
    }

    /** Add first side item (below 200) */
    public void addFirstSideItemBelow200() {
        firstSideAddButton.click();
    }

    /** Click on Drinks menu */
    public void clickDrinksMenu() {
        drinksMenu.click();
    }

    /** Add first drink */
    public void addFirstDrink() {
        firstDrinkAddButton.click();
    }

    /** Add second drink */
    public void addSecondDrink() {
        secondDrinkAddButton.click();
    }

    /** Click on Pizzas menu (optional – for Cucumber scenario) */
    public void clickPizzasMenu() {
        pizzasMenu.click();
    }

	public void addPizza() {
		// TODO Auto-generated method stub
		
	}
}
