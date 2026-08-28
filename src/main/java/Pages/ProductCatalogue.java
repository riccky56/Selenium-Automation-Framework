package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

// Class declaration that groups the related example logic in one place.
public class ProductCatalogue extends BasePage {
    WebDriver driver;

    // Method definition that performs a specific part of the program workflow.
    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='listbox']/ul/li[@class='inactive']/a[@href='/computers']")
    WebElement Computers;
    @FindBy(css = "li[class='active'] li:nth-child(1) a:nth-child(1)")
    WebElement Desktops;
    @FindBy(xpath = "//div[@class='product-grid']/div[@class='item-box']/div[@class='product-item']/div[@class='details']/h2[@class='product-title']")
    List<WebElement> products;
    // Define a locator used to find an element on the page.
    By productBy = By.cssSelector("h2.product-title");
    // Define a locator used to find an element on the page.
    By addToCart = By.cssSelector("input.button-2.product-box-add-to-cart-button");
    By addToCart2 = By.xpath("//div/input[@class='button-1 add-to-cart-button']");
    // Define a locator used to find an element on the page.
    By animation = By.cssSelector(".bar-notification.success");
    // Define a locator used to find an element on the page.
    By massage = By.cssSelector(".content");

    // Method definition that performs a specific part of the program workflow.
    public void selecComputers() throws InterruptedException {
        // Click the target element to continue the workflow.
        Computers.click();

    }

    // Method definition that performs a specific part of the program workflow.
    public void selecDeskTops() {

        // Click the target element to continue the workflow.
        Desktops.click();
        waitForElementToAppear(addToCart);
    }

    // Method definition that performs a specific part of the program workflow.
    public List<WebElement> getProducList() {
        //waitForElementToAppear(productBy);
        return products;
    }

    // Method definition that performs a specific part of the program workflow.
    public WebElement getProductByName(String productName) {
        // Store the web element so actions can be performed on it.
        WebElement prod = getProducList().stream().
                filter(product -> product.getText().trim().equalsIgnoreCase(productName))
                .findFirst().orElse(null);
        // Return the final result back to the caller.
        return prod;
    }

    // Method definition that performs a specific part of the program workflow.
    public WebElement addProductToCart(String productName) throws InterruptedException {
        waitForElementToAppear(addToCart);
        // Store the web element so actions can be performed on it.
        WebElement prod = getProductByName(productName);
        // Check the condition before deciding whether this block should run.
        if (prod == null) {
            throw new IllegalArgumentException("Product not found: " + productName);
        }
        prod.findElement(By.xpath("ancestor::div[contains(@class,'product-item')]//input[contains(@class,'product-box-add-to-cart-button')]"))
                // Click the target element to continue the workflow.
                .click();
        waitForElementToDisAppear(animation);

        // Return the final result back to the caller.
        return prod;
    }

    // Method definition that performs a specific part of the program workflow.
    public CartPage AddToCart() throws InterruptedException {
        CartPage cartPage = new CartPage(driver);
        // Click the target element to continue the workflow.
        driver.findElement(addToCart2).click();
        waitForElementToDisAppear(animation);
        waitForElementToDisAppear(massage);
        // Return the final result back to the caller.
        return cartPage;
    }


}
