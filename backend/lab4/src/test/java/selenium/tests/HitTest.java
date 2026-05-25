package selenium.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import selenium.pages.HomePage;
import selenium.pages.LoginPage;

import java.net.MalformedURLException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HitTest extends BaseTest {
    private HomePage homePage;


    @BeforeEach
    public void setup() throws MalformedURLException {
        super.setup();
        homePage = new LoginPage(dr()).login(
                System.getenv("username"),
                System.getenv("password")
        );
         homePage.setR("1");
    }

    @Test
    public void hitIn_success() {
        String x = "-0.5";
        String y = "0.5";

        homePage.setX(x);
        homePage.setY(y);
        homePage.clickHitButton();
        homePage.waitForHitsUpdating();

        assertEquals(
                x,
                homePage.getField(0)
        );
        assertEquals(
                y,
                homePage.getField(1)
        );
        assertEquals(
                "1",
                homePage.getField(2)
        );
        assertEquals(
                "true",
                homePage.getField(3)
        );
    }

    @Test
    public void hitOut_success() {
        String x = "1";
        String y = "1";

        homePage.setX(x);
        homePage.setY(y);
        homePage.clickHitButton();
        homePage.waitForHitsUpdating();

        assertEquals(
                x,
                homePage.getField(0)
        );
        assertEquals(
                y,
                homePage.getField(1)
        );
        assertEquals(
                "1",
                homePage.getField(2)
        );
        assertEquals(
                "false",
                homePage.getField(3)
        );
    }

    @Test
    public void hitLongNumber() {
        String x = "1";
        String y = "0.1784712471984";

        homePage.setX(x);
        homePage.setY(y);
        homePage.clickHitButton();
        homePage.waitForHitsUpdating();

        String[] parts = y.split("\\.");
        assertEquals(
                parts[0] + "." + parts[1].charAt(0) + "..." + parts[1].charAt(parts[1].length() - 1),
                homePage.getField(1)
        );

        assertEquals(
                y,
                homePage.getFieldTitle(1)
        );

    }

    @Test
    public void clearHits() {
        homePage.clickClearButton();
        homePage.waitForHitsEmpty();
        assertEquals(0, homePage.getHitsCount());
    }

    @Test
    public void yError() {
        String y1 ="-4", y2="4";
        String errMsg = "Y value must be from -3 to 3";

        homePage.setY(y1);
        assertEquals(errMsg, homePage.waitAndGetYErrorMessage());
        homePage.setY(y2);
        assertEquals(errMsg, homePage.waitAndGetYErrorMessage());
    }

    @Test
    public void xError() {
        String x1 ="-10", x2="0.51";
        String errMsg = "X must be from the allowed list";

        homePage.setX(x1);
        assertEquals(errMsg, homePage.waitAndGetXErrorMessage());
        homePage.setX(x2);
        assertEquals(errMsg, homePage.waitAndGetXErrorMessage());
    }

    @Test
    public void rError() {
        String r1 ="-10", r2="0.51";
        String errMsg = "R must be from the allowed list";

        homePage.setR(r1);
        assertEquals(errMsg, homePage.waitAndGetRErrorMessage());
        homePage.setR(r2);
        assertEquals(errMsg, homePage.waitAndGetRErrorMessage());
    }

    @Test
    public void checkPagination() {
        homePage.setX("0");
        homePage.setY("0");

        for(int i = 0; i < 10; ++i) {
            homePage.clickHitButton();
        }
        new WebDriverWait(dr(), Duration.ofSeconds(10))
                .until(d -> homePage.isSecondPageButtonVisible());
        assertTrue(homePage.isSecondPageButtonVisible());
    }

    @Test
    public void uniqueHitsForEachUser() {
        homePage.setX("1");
        homePage.setY("1");
        homePage.clickHitButton();
        homePage.logout();


        String username = "user" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
        String password = "pass";

        homePage = new LoginPage(dr()).clickRegistrationLink().register(
                username,
                password
        );
        assertEquals(0, homePage.getHitsCount());
    }


    @Test
    public void hitPlot_inArea() {
        homePage.clickOnCanvas(-25, 25);
        homePage.waitForHitsUpdating();

        assertEquals("1", homePage.getField(2));
        assertEquals("true", homePage.getField(3));
    }

    @Test
    public void hitPlot_outArea() {
        homePage.clickOnCanvas(25, -25);
        homePage.waitForHitsUpdating();

        assertEquals("1", homePage.getField(2));
        assertEquals("false", homePage.getField(3));
    }
}
