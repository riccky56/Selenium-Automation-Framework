package Testing.TestComponent;

import Pages.LoginPage;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

// Class declaration that groups the related example logic in one place.
public class BaseTest {
    public WebDriver driver;
    public LoginPage loginPage;
    public static String registeredEmail;
    public static String registeredPassword;

    // Method definition that performs a specific part of the program workflow.
    public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//Resources//GlobalData.Properties");
        prop.load(fis);
        // Store text data that will be processed by the program logic.
        String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
        // Check the condition before deciding whether this block should run.
        if (browserName == null || browserName.isBlank()) {
            throw new IllegalArgumentException("Browser is not configured. Set 'browser' in GlobalData.Properties or via -Dbrowser");
        }

        switch (browserName.trim().toLowerCase()) {
            case "chrome" -> driver = new ChromeDriver();
            case "firefox" -> driver = new FirefoxDriver();
            case "edge" -> driver = new EdgeDriver();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Return the final result back to the caller.
        return driver;
    }
    @BeforeMethod(alwaysRun = true)
    // Method definition that performs a specific part of the program workflow.
    public LoginPage launchApplication() throws IOException {
        driver = initializeDriver();
        loginPage = new LoginPage(driver);
        loginPage.GoTo();
        // Return the final result back to the caller.
        return loginPage;
    }

    @AfterMethod(alwaysRun = true)
    // Method definition that performs a specific part of the program workflow.
    public void close() {
        // Check the condition before deciding whether this block should run.
        if (driver != null) {
            driver.quit();
        }
    }

    // Method definition that performs a specific part of the program workflow.
    public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir") + "/reports/" + testCaseName + ".png");
        FileUtils.copyFile(source, file);
        // Return the final result back to the caller.
        return file.getAbsolutePath();
    }
}
