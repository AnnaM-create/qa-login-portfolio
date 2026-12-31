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
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void validLogin() {
        login("tomsmith", "SuperSecretPassword!");
        WebElement flash = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        String message = flash.getText();

        assertTrue(driver.getCurrentUrl().contains("/secure"),
                "Current URL: " + driver.getCurrentUrl());
        assertTrue(
                message.toLowerCase().contains("logged in as")
                        || message.toLowerCase().contains("logged into a secure area"),
                "Actual message: " + message);
    }

    @Test
    void invalidPassword() {
        login("tomsmith", "wrong-password");
        WebElement flash = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        String message = flash.getText();

        assertTrue(driver.getCurrentUrl().contains("/login"),
                "Current URL: " + driver.getCurrentUrl());
        assertTrue(message.toLowerCase().contains("invalid"),
                "Actual message: " + message);
    }

    @Test
    void emptyPassword() {
        login("tomsmith", "");
        WebElement flash = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        String message = flash.getText();

        assertTrue(driver.getCurrentUrl().contains("/login"),
                "Current URL: " + driver.getCurrentUrl());
        assertTrue(message.toLowerCase().contains("invalid"),
                "Actual message: " + message);
    }

    private void login(String username, String password) {
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys(username);
        if (!password.isEmpty()) {
            driver.findElement(By.id("password")).sendKeys(password);
        }
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
}
