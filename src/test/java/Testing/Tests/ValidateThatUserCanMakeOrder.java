
package Testing.Tests;

import Pages.CartPage;
import Pages.CheckOutPage;
import Pages.OrderPage;
import Pages.ProductCatalogue;
import Testing.Data.DataReader;
import Testing.TestComponent.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

// Class declaration that groups the related example logic in one place.
public class ValidateThatUserCanMakeOrder extends BaseTest {
    // Store text data that will be processed by the program logic.
    String pName = "Order Number: 1933316";

    @Test(dataProvider = ("getData"), groups = {"Purchase"})
    // Method definition that performs a specific part of the program workflow.
    public void submitOrder(HashMap<String, String> input) throws InterruptedException {

        ProductCatalogue productCatalogue = loginPage.LoginApplication(input.get("email"), input.get("password"));
        productCatalogue.selecComputers();
        productCatalogue.selecDeskTops();
        productCatalogue.addProductToCart(input.get("productName"));
        CartPage cartPage = productCatalogue.AddToCart();
        cartPage.setShoppingCart();
        // Store a true or false state needed for conditional logic.
        boolean match = cartPage.verifyProductDisply(input.get("productName"));
        Assert.assertTrue(match);
        cartPage.dropDownList();
        cartPage.agreeCheckbox();
        CheckOutPage checkOut = cartPage.goTOCheckOut();
        checkOut.dropDownListaddress();
        checkOut.billing();
        checkOut.selectStoreCheckbox();
        checkOut.shipping();
        checkOut.selectPaymentCheckbox();
        checkOut.clickConfirmbtns();
        // Store text data that will be processed by the program logic.
        String confirmMass = checkOut.getmassageDisply();
        Assert.assertTrue(confirmMass.equalsIgnoreCase("Your order has been successfully processed!"));
        checkOut.finalConfirm();
    }

    @Test(dependsOnMethods = {"submitOrder"})
    // Method definition that performs a specific part of the program workflow.
    public void orderHistoryTest() {

        ProductCatalogue productCatalogue = loginPage.LoginApplication("mahfouz123@gmail.com", "1234567");
        OrderPage orderPage = productCatalogue.goOrderPage();
        orderPage.setOrderbtn();
        // Store a true or false state needed for conditional logic.
        boolean result = orderPage.verifyOrderDisply(pName);
        // Display information to the console for the user.
        System.out.println("Verification result: " + result);
        Assert.assertTrue(result);
    }

    @DataProvider
    // Method definition that performs a specific part of the program workflow.
    public Object[][] getData() throws IOException {
        DataReader dataReader = new DataReader();
        List<HashMap<String, String>> data;
        data = dataReader.getJsonDataToMap(System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "java" + File.separator + "Testing" + File.separator + "Data" + File.separator + "purchaseOrder.json");
        if (data == null || data.isEmpty()) {
            throw new IllegalStateException("No purchase order test data found in purchaseOrder.json");
        }
        return new Object[][]{{data.get(0)}};
    }

}