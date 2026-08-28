package Testing.TestComponent;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


// Class declaration that groups the related example logic in one place.
public class Retry implements IRetryAnalyzer {
    // Initialize a variable that will be used in the logic.
    int count = 0;
    // Initialize a variable that will be used in the logic.
    int maxtry = 3;

    // Method definition that performs a specific part of the program workflow.
    public boolean retry(ITestResult var1) {
        // Check the condition before deciding whether this block should run.
        if (count < maxtry) {
            count++;
            // Return the final result back to the caller.
            return true;
        }
        // Return the final result back to the caller.
        return false;
    }


}


