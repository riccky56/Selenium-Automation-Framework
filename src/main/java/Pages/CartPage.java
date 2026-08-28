package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;


// Class declaration that groups the related example logic in one place.
public class CartPage extends BasePage {
    WebDriver driver;

    // Method definition that performs a specific part of the program workflow.
    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//td/a[@href='/build-your-cheap-own-computer']")
    private List<WebElement> cartProduct;
    @FindBy(xpath = "//button[@class='button-1 checkout-button']")
    WebElement checkOut;

    // Method definition that performs a specific part of the program workflow.
    public Boolean verifyProductDisply(String productName) {
        // Store a true or false state needed for conditional logic.
        boolean match = cartProduct.stream().
                anyMatch(product -> product.getText().equalsIgnoreCase(productName));

        // Return the final result back to the caller.
        return match;
    }

    // Method definition that performs a specific part of the program workflow.
    public void dropDownList() {

        // Store the web element so actions can be performed on it.
        WebElement staticDropDown = driver.findElement(By.cssSelector("#CountryId"));
        Select dropDown = new Select(staticDropDown);
        dropDown.selectByVisibleText("Andorra");
    }

    // Method definition that performs a specific part of the program workflow.
    public void agreeCheckbox() {
        // Store the web element so actions can be performed on it.
        WebElement checkbox = driver.findElement(By.cssSelector("#termsofservice"));
        // Check the condition before deciding whether this block should run.
        if (!checkbox.isSelected()) {
            // Click the target element to continue the workflow.
            checkbox.click();
        }
    }

    // Method definition that performs a specific part of the program workflow.
    public CheckOutPage goTOCheckOut() throws InterruptedException {
        // Click the target element to continue the workflow.
        checkOut.click();
        CheckOutPage checkOut = new CheckOutPage(driver);
        // Return the final result back to the caller.
        return checkOut;
    }

}
