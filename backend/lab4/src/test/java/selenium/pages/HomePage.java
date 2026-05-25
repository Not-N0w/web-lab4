package selenium.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

public class HomePage {
    private final WebDriver driver;

    @FindBy(css=".info-name")
    WebElement username;

    @FindBy(css = ".info-group.logged-in button")
    WebElement logoutButton;

    @FindBy(css = "input[formcontrolname='x']")
    WebElement xInput;

    @FindBy(css = "input[formcontrolname='y']")
    WebElement yInput;

    @FindBy(css = "input[formcontrolname='r']")
    WebElement rInput;

    @FindBy(css = "button[type='submit']")
    WebElement hitButton;


    @FindBy(css = "canvas")
    WebElement canvas;

    @FindBy(css=".clear-button-wrapper button")
    WebElement clearButton;

    @FindBy(css = "form .form-item:nth-child(2) p-message[severity='error'] span")
    WebElement yErrorMessage;

    @FindBy(css = "form .form-item:nth-child(1) p-message[severity='error'] span")
    WebElement xErrorMessage;

    @FindBy(css = "form .form-item:nth-child(3) p-message[severity='error'] span")
    WebElement rErrorMessage;

    @FindBy(css = "p-table button[aria-label='2']")
    WebElement secondPageButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(username));
    }

    public String getUsername() {
        return username.getText();
    }

    public LoginPage logout() {
        logoutButton.click();
        return  new LoginPage(driver);
    }

    public void setR(String r) {
        rInput.clear();
        rInput.sendKeys(r);
    }

    public void setX(String x) {
        xInput.clear();
        xInput.sendKeys(x);
    }

    public void setY(String y) {
        yInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        yInput.sendKeys(Keys.TAB);
        yInput.sendKeys(y);
    }

    public void clickHitButton() {
        hitButton.click();
    }

    public boolean isSecondPageButtonVisible() {
        try {
            return secondPageButton != null && secondPageButton.isDisplayed();
        }
        catch (StaleElementReferenceException e) {
            return false;
        }
    }

    public void clickClearButton() {
        clearButton.click();
    }

    public void waitForHitsUpdating() {
        By rowsLocator = By.cssSelector("table tbody tr");

        String oldFirstRowText;
        try {
            List<WebElement> oldRows = driver.findElements(rowsLocator);
            oldFirstRowText = oldRows.isEmpty() ? "" : oldRows.get(0).getText();
        } catch (StaleElementReferenceException e) {
            oldFirstRowText = "";
        }
        final String snapshot = oldFirstRowText;

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> {
                    try {
                        List<WebElement> rows = d.findElements(rowsLocator);
                        if (rows.isEmpty()) return false;
                        return !rows.get(0).getText().equals(snapshot);
                    } catch (StaleElementReferenceException e) {
                        return false;
                    }
                });
    }
    public void waitForHitsEmpty() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElements(By.cssSelector("table tbody tr")).isEmpty());
    }

    public String getField(int index) {
        By rowsLocator = By.cssSelector("table tbody tr");
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> d.findElements(rowsLocator).get(0).getText().split(" ")[index]);
    }

    public String getFieldTitle(int index) {
        By rowsLocator = By.cssSelector("table tbody tr");
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> d.findElements(rowsLocator).get(0)
                        .findElement(By.cssSelector("td:nth-child(" + (index + 1) + ")"))
                        .getAttribute("title"));
    }
    public int getHitsCount() {
        By rowsLocator = By.cssSelector("table tbody tr");
        return driver.findElements(rowsLocator).size();
    }

    public String waitAndGetYErrorMessage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> yErrorMessage != null && yErrorMessage.isDisplayed());
        return yErrorMessage.getText();
    }
    public String waitAndGetXErrorMessage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> xErrorMessage != null && xErrorMessage.isDisplayed());
        return xErrorMessage.getText();
    }

    public String waitAndGetRErrorMessage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> rErrorMessage != null && rErrorMessage.isDisplayed());
        return rErrorMessage.getText();
    }


    public void clickOnCanvas(int xOffset, int yOffset) {
        new Actions(driver)
                .moveToElement(canvas, xOffset, yOffset)
                .click()
                .perform();
    }


}

