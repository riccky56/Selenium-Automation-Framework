package Testing.Tests;

import Testing.TestComponent.BaseTest;
import Testing.TestComponent.Retry;
import org.testng.Assert;
import org.testng.annotations.Test;


// Class declaration that groups the related example logic in one place.
public class InvalidLogin extends BaseTest {

    @Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
    // Method definition that performs a specific part of the program workflow.
    public void loginErrorValidation() {
        loginPage.LoginApplication("mahfouz123@gmail.com", "123456");
        Assert.assertEquals((loginPage.getErrorMassage()), ("Login was unsuccessful. Please correct the errors and try again."));
    }

}
