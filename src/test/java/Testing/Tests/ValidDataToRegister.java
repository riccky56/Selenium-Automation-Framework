package Testing.Tests;

import Pages.RegisterPage;
import Testing.TestComponent.BaseTest;
import com.github.javafaker.Faker;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

// Class declaration that groups the related example logic in one place.
public class ValidDataToRegister extends BaseTest {
    @Test
    // Method definition that performs a specific part of the program workflow.
    public void TestValidData() {
        Faker faker = new Faker();
        SoftAssert soft = new SoftAssert();
        // Store text data that will be processed by the program logic.
        String firstName = faker.name().firstName();
        // Store text data that will be processed by the program logic.
        String LastName = faker.name().lastName();
        // Store text data that will be processed by the program logic.
        String Email = faker.internet().emailAddress();
        // Store text data that will be processed by the program logic.
        String Password = Faker.instance().number().toString();
        RegisterPage register = new RegisterPage(driver);
        register.setRegister(firstName, LastName, Email, Password, Password);
        // Store text data that will be processed by the program logic.
        String match = register.getSucceededMassage();
        soft.assertEquals(match, "Your registration completed");
        soft.assertAll();
    }


}
