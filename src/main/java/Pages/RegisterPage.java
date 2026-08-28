package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

// Class declaration that groups the related example logic in one place.
public class RegisterPage extends BasePage {
    WebDriver driver;

    // Method definition that performs a specific part of the program workflow.
    public RegisterPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Define a locator used to find an element on the page.
    By register = By.linkText("Register");
    // Define a locator used to find an element on the page.
    By female = By.id("gender-female");
    // Define a locator used to find an element on the page.
    By FName = By.id("FirstName");
    // Define a locator used to find an element on the page.
    By LName = By.id("LastName");
    // Define a locator used to find an element on the page.
    By email = By.id("Email");
    // Define a locator used to find an element on the page.
    By password = By.id("Password");
    // Define a locator used to find an element on the page.
    By confirmPassword = By.id("ConfirmPassword");
    // Define a locator used to find an element on the page.
    By registerBtn = By.id("register-button");
    @FindBy(className = "result")
    WebElement Message;
    // Method definition that performs a specific part of the program workflow.
    public void setRegister(String FirstName, String LastName, String Email, String Password, String ConfirmPassword) {
        // Click the target element to continue the workflow.
        driver.findElement(register).click();
        // Click the target element to continue the workflow.
        driver.findElement(female).click();
        // Type the required value into the target input field.
        driver.findElement(FName).sendKeys(FirstName);
        // Type the required value into the target input field.
        driver.findElement(LName).sendKeys(LastName);
        // Type the required value into the target input field.
        driver.findElement(email).sendKeys(Email);
        // Type the required value into the target input field.
        driver.findElement(password).sendKeys(Password);
        // Type the required value into the target input field.
        driver.findElement(confirmPassword).sendKeys(ConfirmPassword);
        // Click the target element to continue the workflow.
        driver.findElement(registerBtn).click();
    }

    // Method definition that performs a specific part of the program workflow.
    public String getSucceededMassage() {
        // Return the final result back to the caller.
        return Message.getText().trim();

    }
}
