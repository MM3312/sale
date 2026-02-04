package applicationsale12;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import application.base.BaseTest;
import application.pages.LoginPage;

public class Schoolsale_test12 extends BaseTest {

	
	@Test
	public void test1() throws InterruptedException {
		
		LoginPage lg = new LoginPage(driver);
		lg.emailidANDpassword("emp16@test.com", "2e86a9e59cf2b6a770d5a5a01c00bb53");
		
		SchoolSale12 sa = new SchoolSale12(driver);
		
		sa.app();
		sa.clickButton("2921505", "To Sold");
		
		String entered_firstName = sa.firstName("sadfghjsdfghjkl1233");

		Assert.assertTrue(entered_firstName.length() <= 20, "First Name accepts more than 20 characters");

		String entered_lastName = sa.lastName("qewrtyuiopdsf");

		Assert.assertTrue(entered_lastName.length() <= 20, "First Name accepts more than 20 characters");

		sa.clickGender();

		String enteredApaar = sa.enterApaarNumber("123456789012");

		Assert.assertTrue(enteredApaar.matches("^[1-9][0-9]{11}$"), "Valid APAAR number is not accepted");

		sa.dob("13-10-2009");

		String enteredAadhar = sa.enterAadharNumber("213456789012");

		Assert.assertTrue(enteredAadhar.matches("^[2-9][0-9]{11}$"), "Number should not start with 0 or 1");
        
		sa.personalInfo("123456");
		
		String entered_fatherName = sa.fatherName("Mohanrao");
		Assert.assertTrue(entered_fatherName.length() <= 20, "First Name accepts more than 20 characters");
		
		Assert.assertTrue(sa.enterFatherMobile("9876543210").matches("^[6-9][0-9]{9}$"),
				"Father Mobile Number is invalid: must be 10 digits starting with 6-9");
		sa.orientationInfo();
		
		String entered_doornumber = sa.doorNumber("#5-44");

		Assert.assertTrue(entered_doornumber.length() <= 15, "door number accepts more than 20 digits");

		String entered_streetName = sa.streetName("qewrtyuiopdsfgjetry");

		Assert.assertTrue(entered_streetName.length() <= 25, "street accepts more than 25 characters");
        
		String enteredPin = sa.enterPincode("522549");

		Assert.assertTrue(enteredPin.matches("^[1-9][0-9]{5}$"), "Pincode validation failed for: ");

		sa.selectMandalAndCity();
		
		sa.enterAmount("2000");
		sa.payment("123456789");
		
		
		
		
		

	}
}
