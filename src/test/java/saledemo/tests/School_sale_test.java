package saledemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import application.base.BaseTest;
import application.pages.LoginPage;
import salepage.School_sale;

public class School_sale_test extends BaseTest {

	@Test
	public void schooltest() throws InterruptedException {

		LoginPage login = new LoginPage(driver);
		login.emailidANDpassword("ajayvarma@gmail.com", "8f84093408e2d5c40bce278055090f62");

		School_sale sa = new School_sale(driver);
		sa.app();
		sa.clickButton("2824508", "To Sold");

		String entered_firstName = sa.firstName("qewrtyuiopdsfgjetry");

		Assert.assertTrue(entered_firstName.length() <= 20, "First Name accepts more than 20 characters");

		String entered_lastName = sa.lastName("qewrtyuiopdsf");

		Assert.assertTrue(entered_lastName.length() <= 20, "First Name accepts more than 20 characters");

		String enteredApaar = sa.enterApaarNumber("123456789012");

		Assert.assertTrue(enteredApaar.matches("^[1-9][0-9]{11}$"), "Valid APAAR number is not accepted");

//        	String enteredApaar =
//                    sa.enterApaarNumber("012345678912"); 
//
//            Assert.assertTrue(
//                enteredApaar.matches("^[1-9][0-9]{11}$"),
//                "Invalid APAAR number: must not start with 0 and must be 12 digits"
//            );
//		   
		sa.personalinfo();
		sa.dob("13-10-2020");

		String enteredAadhar = sa.enterAadharNumber("213456789012");

		Assert.assertTrue(enteredAadhar.matches("^[2-9][0-9]{11}$"), "Number should not start with 0 or 1");

		sa.admissionInformation();

		String entered_fatherName = sa.fatherName("Mohanrao");

		Assert.assertTrue(entered_fatherName.length() <= 20, "First Name accepts more than 20 characters");

		
		Assert.assertTrue(sa.enterFatherMobile("9876543210").matches("^[6-9][0-9]{9}$"),
				"Father Mobile Number is invalid: must be 10 digits starting with 6-9");

		// Negative case
//        Assert.assertFalse(  
//            sa.enterFatherMobile("0876543210").matches("^[6-9][0-9]{9}$"),
//            "Father Mobile Number validation failed for invalid number");

		sa.academicInformation();

//          sa.addressInformation("5-47", "Guntur", "522549","123456789");

		String entered_doornumber = sa.doorNumber("qewrtyuiopdsfgjetry");

		Assert.assertTrue(entered_doornumber.length() <= 15, "Door Number accepts more than 15 digits");

		String entered_streetName = sa.streetName("qewrtyuiopdsfgjetry");

		Assert.assertTrue(entered_streetName.length() <= 25, "street Name accepts more than 20 characters");

		String pincode = "522549";
		boolean expectedValid = true;

		String enteredPin = sa.enterPincode(pincode);

		Assert.assertEquals(enteredPin.matches("^[1-9][0-9]{5}$"), expectedValid,
				"Pincode validation failed for: " + pincode);

		sa.selectMandalAndCity();

		String enter_receiptnumber = sa.enterReceiptnumber("123456789");
		Assert.assertTrue(enter_receiptnumber.length() <= 9, "First Name accepts more than  9 digits");

		sa.completesale();
	}

}
