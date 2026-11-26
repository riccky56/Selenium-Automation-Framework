package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Class declaration that groups the related example logic in one place.
public class BasePage {
    WebDriver driver;

    // Method definition that performs a specific part of the program workflow.
    public BasePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div/div/ul/li[@id='topcartlink']/a")
    WebElement shoppingCart;
    
    @FindBy(css = "div[class='header-links'] a[class='account']")
    WebElement accountbtn;


    // Method definition that performs a specific part of the program workflow.
    public void waitForElementToAppear(By findBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    // Method definition that performs a specific part of the program workflow.
    public void waitForElementToDisAppear(By findBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
    }

    // Method definition that performs a specific part of the program workflow.
    public CartPage setShoppingCart() {
        // Click the target element to continue the workflow.
        shoppingCart.click();
        CartPage cartPage = new CartPage(driver);
        // Return the final result back to the caller.
        return cartPage;
    }

    // Method definition that performs a specific part of the program workflow.
    public OrderPage goOrderPage() {
        // Click the target element to continue the workflow.
        accountbtn.click();
        OrderPage orderPage = new OrderPage(driver);
        // Return the final result back to the caller.
        return orderPage;
    }


}
