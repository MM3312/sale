package application.tests;

import org.testng.annotations.Test;

import application.base.BaseTest;
import application.pages.LoginPage;
import application.pages.SalePage;

public class Saletest extends BaseTest{
	
	@Test()
	public void sale() throws InterruptedException {
		LoginPage lg = new LoginPage(driver);  
        lg.emailidANDpassword("emp188@test.com", "e14e45ec0fa859cda0865c16413039d4");
        
        SalePage sp = new SalePage(driver);
        sp.App();
        sp.clickButton("2875139", "To Sold");
        sp.personalInfo("tarun", "kumar", "1234567", "13-10-2008", "234534563456", "General","sri","6789045678");
        sp.orientationInfo("2025-26","GUNTUR");
        sp.addressInfo("6-77", "guntur", "guntur", "guntur", "522549");
        
       
        
	}

}
