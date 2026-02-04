package application.tests;

import org.testng.annotations.Test;
import application.base.BaseTest;
import application.pages.LoginPage;

public class TC_Logintest extends BaseTest {
    
    @Test
    public void login() {
        LoginPage lg = new LoginPage(driver);  
        lg.emailidANDpassword("emp371@test.com", "ffe847a42ef05baf47c1992c1494f584");
    }
}
