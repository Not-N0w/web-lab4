package selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    private final WebDriver webDriver;

    @FindBy(id = "username")
    WebElement username;


    @FindBy(id = "password")
    WebElement password;

    @FindBy(xpath = "//input[@type='submit']")
    WebElement registrationButton;

    @FindBy(id ="password-confirm")
    WebElement passwordConfirm;

    @FindBy(css ="#kc-form-options a")
    WebElement loginLink;

    @FindBy(css="#input-error-container-username span")
    WebElement usernameError;

    public RegistrationPage(WebDriver driver) {
        this.webDriver = driver;
        PageFactory.initElements(driver, this);

        new WebDriverWait(webDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/registration"));
    }

    public void fillUsername(String username) {
        this.username.sendKeys(username);
    }
    public void fillPassword(String password) {
        this.password.sendKeys(password);
    }
    public void fillPasswordConfirm(String passwordConfirm) {
        this.passwordConfirm.sendKeys(passwordConfirm);
    }
    public void clickRegistrationButton() {
        registrationButton.click();
    }

    public HomePage register(String username, String password) {
        this.username.sendKeys(username);
        this.password.sendKeys(password);
        this.passwordConfirm.sendKeys(password);
        this.registrationButton.click();

        new WebDriverWait(webDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/home"));

        return new HomePage(webDriver);
    }

    public LoginPage toLoginPage() {
        loginLink.click();
        new WebDriverWait(webDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/auth"));
        return new LoginPage(webDriver);
    }

    public String waitAndGetError() {
        new WebDriverWait(webDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(usernameError));
        return usernameError.getText();
    }

}
