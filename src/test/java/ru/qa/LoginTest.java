package ru.qa;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        String chromeDriver = System.getenv("CHROMEDRIVER_PATH");
        if (chromeDriver != null && !chromeDriver.isEmpty()) {
            System.setProperty("webdriver.chrome.driver", chromeDriver);
        }

        ChromeOptions options = new ChromeOptions();
        String chromeBinary = System.getenv("CHROME_BIN");
        if (chromeBinary != null && !chromeBinary.isEmpty()) {
            options.setBinary(chromeBinary);
        }

        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    void validLogin() {
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement flash = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        assertTrue(
        flash.getText().toLowerCase().contains("logged in as")
                || flash.getText().toLowerCase().contains("logged into a secure area"),
        "Actual message: " + flash.getText());
    }
}
