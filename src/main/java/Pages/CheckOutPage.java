package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

// Class declaration that groups the related example logic in one place.
public class CheckOutPage extends BasePage {
    WebDriver driver;

    // Method definition that performs a specific part of the program workflow.
    public CheckOutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//div[@class='page checkout-page']//ol[@class='opc']/li[@class='tab-section allow active']/div[@class='step a-item']/div[@class='buttons']/input[@class='button-1 new-address-next-step-button']")
    WebElement billingbtn;
    @FindBy(css = "input[onclick='Shipping.save()']")
    WebElement shippingbtn;
    @FindBy(css = "li[id=\"opc-shipping_method\"] h2")
    WebElement shippinMethod;
    @FindBy(xpath = "//input[@class='button-1 shipping-method-next-step-button']")
    WebElement shippbtn;
    @FindBy(css = "input[class='button-1 payment-method-next-step-button']")
    WebElement paymentbtn;
    @FindBy(css = "input[class='button-1 payment-info-next-step-button']")
    WebElement paymentInfobtn;
    @FindBy(css = "input[value='Confirm']")
    WebElement confirmbtn;
    @FindBy(xpath = "//input[@class='button-2 order-completed-continue-button']")
    WebElement finalbtn;
    @FindBy(xpath = "//div[@class='title']")
    WebElement confirmMassage;

    // Method definition that performs a specific part of the program workflow.
    public void dropDownListaddress() throws InterruptedException {
        Thread.sleep(1000);
        // Store the web element so actions can be performed on it.
        WebElement staticDropDown = driver.findElement(By.cssSelector("#billing-address-select"));
        Select dropDown = new Select(staticDropDown);
        dropDown.getFirstSelectedOption();
    }

    // Method definition that performs a specific part of the program workflow.
    public void selectStoreCheckbox() {
        // Store the web element so actions can be performed on it.
        WebElement checkbox = driver.findElement(By.cssSelector("#PickUpInStore"));
        // Check the condition before deciding whether this block should run.
        if (!checkbox.isSelected()) {
            // Click the target element to continue the workflow.
            checkbox.click();
        }
    }

    // Method definition that performs a specific part of the program workflow.
    public void billing() {
        // Click the target element to continue the workflow.
        billingbtn.click();
    }

    // Method definition that performs a specific part of the program workflow.
    public void shipping() {
        // Click the target element to continue the workflow.
        shippingbtn.click();

    }

    // Method definition that performs a specific part of the program workflow.
    public void selectPaymentCheckbox() {
        // Store the web element so actions can be performed on it.
        WebElement checkbox = driver.findElement(By.cssSelector("#paymentmethod_1"));
        // Check the condition before deciding whether this block should run.
        if (!checkbox.isSelected()) {
            // Click the target element to continue the workflow.
            checkbox.click();
        }
    }

    // Method definition that performs a specific part of the program workflow.
    public void clickConfirmbtns() {
        // Click the target element to continue the workflow.
        paymentbtn.click();
        // Click the target element to continue the workflow.
        paymentInfobtn.click();
        // Click the target element to continue the workflow.
        confirmbtn.click();
    }

    // Method definition that performs a specific part of the program workflow.
    public String getmassageDisply() {
        // Return the final result back to the caller.
        return confirmMassage.getText();
    }


    // Method definition that performs a specific part of the program workflow.
    public void finalConfirm() {
        // Click the target element to continue the workflow.
        finalbtn.click();
    }
}
