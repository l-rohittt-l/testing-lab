package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.DataProviderClass;

public class LoginTest extends BaseTest {


    // ======================================
    // Requirement Line:
    // Use DataProvider for multiple scenarios
    // ======================================
    
	@Test(
			dataProvider="universalLoginData",
			dataProviderClass=DataProviderClass.class,
			retryAnalyzer=utils.RetryAnalyzer.class
			)    
    public void loginTest(String username,
                          String password,
                          String expectedResult) {

        
        LoginPage loginPage = new LoginPage(driver);


        // Perform Login
        loginPage.login(username,password);


        // ===============================
        // Requirement Line:
        // Assertions
        // ===============================


        // SUCCESS LOGIN
        if(expectedResult.equals("success")) {


            String currentURL = loginPage.getCurrentURL();


            // Requirement:
            // Successful login → Verify dashboard URL
            
            Assert.assertTrue(
                    currentURL.contains("secure")
                    );

        }


        // FAILED LOGIN
        else if(expectedResult.equals("failure")) {


            String message = loginPage.getMessageText();


            // Requirement:
            // Failed login → Verify error message
            
            Assert.assertTrue(
                    message.contains("Your username is invalid")
                    ||
                    message.contains("Your password is invalid")
                    );

        }


        // EMPTY FIELDS
        else if(expectedResult.equals("empty")) {


            String message = loginPage.getMessageText();


            // Requirement:
            // Empty fields → Validation message
            
            Assert.assertTrue(
                    message.contains("Your username is invalid")
                    );

        }

    }

}