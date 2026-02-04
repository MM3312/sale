package saledemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import application.base.BaseTest;
import application.pages.LoginPage;
import salepage.College_sale;
import salepage.School_sale;

public class Saletest extends BaseTest {

	@Test
	public void test() throws InterruptedException {

//		school_sale sale = new school_sale(driver);
		LoginPage lg = new LoginPage(driver);
		lg.emailidANDpassword("emp371@test.com", "ffe847a42ef05baf47c1992c1494f584");

		College_sale ap = new College_sale(driver);
		ap.app("2875007");
		
//		ap.clickButton("2875007", "To Sold");
//        ap.personal_info("tarun", "kumar", "123456789012", "13-10-2008", "234534563456");

		String entered_firstName = ap.firstName("sadfghjsdfghjkl1233");

		Assert.assertTrue(entered_firstName.length() <= 20, "First Name accepts more than 20 characters");

		String entered_lastName = ap.lastName("qewrtyuiopdsf");

		Assert.assertTrue(entered_lastName.length() <= 20, "First Name accepts more than 20 characters");

		ap.clickGender();

		String enteredApaar = ap.enterApaarNumber("123456789012");

		Assert.assertTrue(enteredApaar.matches("^[1-9][0-9]{11}$"), "Valid APAAR number is not accepted");

		ap.dob("13-10-2009");

		String enteredAadhar = ap.enterAadharNumber("213456789012");

		Assert.assertTrue(enteredAadhar.matches("^[2-9][0-9]{11}$"), "Number should not start with 0 or 1");

		ap.personalInfo();

//        ap.parentInformation("Mohan", "7890656789", "mohan@gmail.com","priya","6789056789","priya@gmail.com");

		String entered_fatherName = ap.fatherName("Mohanrao");
		Assert.assertTrue(entered_fatherName.length() <= 20, "First Name accepts more than 20 characters");
		
		Assert.assertTrue(ap.enterFatherMobile("9876543210").matches("^[6-9][0-9]{9}$"),
				"Father Mobile Number is invalid: must be 10 digits starting with 6-9");
		
		String enteredEmail = ap.enterFatherEmail("mohan@gmail.com");
		Assert.assertTrue(enteredEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"),"Father Email validation failed : ");
		
		ap.selectfathersector();
		
		String entered_motherName = ap.motherName("ramaya2345678878");
		Assert.assertTrue(entered_motherName.length() <= 20, "First Name accepts more than 20 characters");
		
		Assert.assertTrue(ap.enterMotherMobile("8976543210").matches("^[6-9][0-9]{9}$"),
				"Mother Mobile Number is invalid: must be 10 digits starting with 6-9");
		
		String enteredEmail1 = ap.enterMotherEmail("ramya@gmail.com");
		Assert.assertTrue(enteredEmail1.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"),"Father Email validation failed : ");
		
		ap.selectmothersector();

		ap.orientation_information();
		
		String enteredHallticket = ap.enterHallticketNo("12345678903");
		Assert.assertTrue(enteredHallticket.matches("^[A-Z1-9][A-Za-z0-9]{10,12}$"),"Invalid Hall Ticket Number:");
		
		ap.academicInformation("1234567","200");
//		ap.information("#55", "Guntur", "522549");
		
		String entered_doornumber = ap.doorNumber("#5-44");

		Assert.assertTrue(entered_doornumber.length() <= 15, "door number accepts more than 20 digits");

		String entered_streetName = ap.streetName("qewrtyuiopdsfgjetry");

		Assert.assertTrue(entered_streetName.length() <= 25, "street accepts more than 25 characters");

//		String pincode = "522549";
//		boolean expectedValid = true;

		String enteredPin = ap.enterPincode("522549");

		Assert.assertTrue(enteredPin.matches("^[1-9][0-9]{5}$"), "Pincode validation failed for: ");

		ap.selectMandalAndCity();
		
		String enteredConcession = ap.enterfirstYearConcession("12000");

		int courseFee = 10423;
		int concessionAmount = Integer.parseInt(enteredConcession);

		Assert.assertFalse(
		    concessionAmount <= courseFee,
		    "Concession amount validation failed – invalid value accepted"
		);
		
		ap.concessionInformation( "merit", "123456789");

	}
}
