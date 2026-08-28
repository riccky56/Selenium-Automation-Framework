package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


// Class declaration that groups the related example logic in one place.
public class LoginPage extends BasePage {
    WebDriver driver;

    // Method definition that performs a specific part of the program workflow.
    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Log in")
    WebElement Loginbtn;

    @FindBy(id = "Email")
    WebElement UserEmail;

    @FindBy(id = "Password")
    WebElement UserPassword;

    @FindBy(css = ".button-1.login-button")
    WebElement Submit;
    @FindBy(css = "div[class='validation-summary-errors'] span")
    WebElement errorMassage;

    // Method definition that performs a specific part of the program workflow.
    public ProductCatalogue LoginApplication(String email, String password) {
        // Click the target element to continue the workflow.
        Loginbtn.click();
        // Type the required value into the target input field.
        UserEmail.sendKeys(email);
        // Type the required value into the target input field.
        UserPassword.sendKeys(password);
        // Click the target element to continue the workflow.
        Submit.click();
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        // Return the final result back to the caller.
        return productCatalogue;
    }

    // Method definition that performs a specific part of the program workflow.
    public String getErrorMassage() {
        waitForElementToAppear(By.cssSelector("div[class='validation-summary-errors'] span"));
        // Return the final result back to the caller.
        return errorMassage.getText().trim();

    }

    // Method definition that performs a specific part of the program workflow.
    public void GoTo() {

        driver.get("https://demowebshop.tricentis.com/build-your-cheap-own-computer");
    }

}
