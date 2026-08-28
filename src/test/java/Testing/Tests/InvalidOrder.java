package Testing.Tests;

import Pages.CartPage;
import Pages.ProductCatalogue;
import Testing.TestComponent.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

// Class declaration that groups the related example logic in one place.
public class InvalidOrder extends BaseTest {
    @Test
    // Method definition that performs a specific part of the program workflow.
    public void productErrorValidation() throws InterruptedException{
        // Store text data that will be processed by the program logic.
        String productName = "Build your own cheap computer";
        ProductCatalogue productCatalogue = loginPage.LoginApplication("mahfouz123@gmail.com", "1234567");
        productCatalogue.selecComputers();
        productCatalogue.selecDeskTops();
        List<WebElement> products = productCatalogue.getProducList();
        productCatalogue.addProductToCart(productName);
        CartPage cartPage=productCatalogue.AddToCart();
        cartPage.setShoppingCart();
        // Store a true or false state needed for conditional logic.
        boolean match = cartPage.verifyProductDisply("Build your own cheap ");
        Assert.assertFalse(match);
    }
}
