package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {


    int count = 0;

    int maxTry = 2;



    // ===============================
    // Requirement Line:
    // Retry failed tests
    // ===============================
    
    public boolean retry(ITestResult result) {

        if(count < maxTry) {

            count++;

            System.out.println("Retrying Test... Attempt " + count);

            return true;
        }

        return false;

    }

}