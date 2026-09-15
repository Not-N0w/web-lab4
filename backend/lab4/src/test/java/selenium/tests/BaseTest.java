package selenium.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeOptions;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public abstract class BaseTest {
    private WebDriver driver;

    protected WebDriver dr() {
        return driver;
    }

    @BeforeEach
    public void setup() throws MalformedURLException {
        if("true".equals(System.getenv("is_selenium_remote"))) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments(
                    "--unsafely-treat-insecure-origin-as-secure=" +
                            "http://host.docker.internal:4200," +
                            "http://host.docker.internal:8080," +
                            "http://host.docker.internal:12030"
            );
            driver = new RemoteWebDriver(
                    new URL(System.getenv("selenium_grid_url")),
                    options
            );
        }
        else {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        driver.get(System.getenv("page_url"));
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/auth"));

    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

