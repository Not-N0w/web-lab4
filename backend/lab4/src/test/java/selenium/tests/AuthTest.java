package selenium.tests;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import selenium.pages.HomePage;
import selenium.pages.LoginPage;
import selenium.pages.RegistrationPage;

import java.net.MalformedURLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

public class AuthTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeEach
    public void setup() throws MalformedURLException {
        super.setup();
        loginPage = new LoginPage(dr());
    }

    @Test
    public void login_success() {
        String username = System.getenv("username");
        String password = System.getenv("password");

        HomePage homePage = loginPage.login(username, password);
        assertEquals(username, homePage.getUsername());
    }

    @Test
    public void registration_success() {
        String username = "user" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
        String password = "pass";

        RegistrationPage registrationPage = loginPage.clickRegistrationLink();

        String usernameOnHomePage = registrationPage.register(username, password)
                .getUsername();

        assertEquals(username, usernameOnHomePage);
    }

    @Test
    public void registration_fail() {
        String username = "user" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
        String password = "pass";

        RegistrationPage registrationPage = loginPage.clickRegistrationLink();


        LoginPage loginPage = registrationPage.register(username, password)
                .logout();

        registrationPage = loginPage.clickRegistrationLink();
        registrationPage.fillUsername(username);
        registrationPage.fillPassword(password);
        registrationPage.fillPasswordConfirm(password);
        registrationPage.clickRegistrationButton();

        assertTrue(
                registrationPage.waitAndGetError().contains("Username already exists.")
        );

    }

    @Test
    public void logout_success() {
        String username = System.getenv("username");
        String password = System.getenv("password");

        loginPage.login(username, password).logout();

        assertTrue(
                dr().getCurrentUrl().contains("/auth")
        );
    }


}
