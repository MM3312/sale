package salepage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import application.scrollutility.ScrollUtility;
import application.utils.WaitUtil;

public class School_sale {

	public WebDriver driver;
	public ScrollUtility scrollutility;
	public WaitUtil waitutil;

	public School_sale(WebDriver driver) {
		scrollutility= new ScrollUtility(driver);
		waitutil = new WaitUtil(driver);
		PageFactory.initElements(driver, this);
		this.driver = driver;

	}

	@FindBy(xpath = "//*[text()='Application']")
	WebElement clk_application;

	@FindBy(xpath = "//input[@name='firstName']")
	WebElement firstname;
	@FindBy(xpath = "//input[@name='surName']")
	WebElement lastname;
	@FindBy(xpath = "//label[text()='Male']")
	WebElement gender;
	@FindBy(xpath = "//input[@name='aaparNo']")
	WebElement aapar_num;
	@FindBy(xpath = "//input[@id='dob']")
	WebElement DOB;
	@FindBy(xpath = "//*[text()='Aadhar Card No']/following-sibling::input")
	WebElement aadhar_no;
	@FindBy(xpath = "//label[contains(text(),'Quota')]/..//button")
	WebElement admission_click;
	@FindBy(xpath = "//a[text()='NTR Trust']")
	WebElement quota_value;
	@FindBy(xpath = "//label[contains(text(),'Admission Type')]/..//button")
	WebElement admission_type;
	@FindBy(xpath = "//a[text()='Direct walkin']")
	WebElement admission_type_value;

	@FindBy(xpath = "//input[@name='fatherName']")
	WebElement fathername;
	@FindBy(xpath = "//input[@id='fatherMobile']")
	WebElement fathermobile;

	@FindBy(xpath = "//label[text()='Joining Class']/..//button")
	WebElement joiningClass;
	@FindBy(xpath = "//a[@id='option-11']")
	WebElement classvalue;
	@FindBy(xpath = "//label[text()='Orientation Name']/..//button")
	WebElement orientationName;
	@FindBy(xpath = "//a[@id='option-0']")
	WebElement orientationValue;
	@FindBy(xpath = "//label[text()='Student Type']/..//button")
	WebElement student_type;
	@FindBy(xpath = "//a[@id='option-0']")
	WebElement student_type_value;
//	@FindBy(xpath = "//input[@name='orientationFee']")
//	WebElement coursefee;

	@FindBy(xpath = "//input[@name='doorNo']")
	WebElement doorNo;
	@FindBy(xpath = "//input[@name='streetName']")
	WebElement streetName;
	@FindBy(xpath = "//input[@name='pincode']")
	WebElement pincode;
	@FindBy(xpath = "//label[text()='Mandal']/..//button")
	WebElement mandalDropdown;
	@FindBy(xpath = "//a[text()='Mangalagiri']")
	WebElement mandalValue;
	@FindBy(xpath = "//label[text()='City']/..//button")
	WebElement city;
	@FindBy(xpath = "//a[text()='Guntur']")
	WebElement city_value;
	@FindBy(xpath = "//button[text()='Proceed to Sale']")
	WebElement sale_button;

	@FindBy(xpath = "//input[@name='prePrinted']")
	WebElement prePrintReceipt;
	@FindBy(xpath = "//button[text()='Finish Sale']")
	WebElement finishsale;

	@FindBy(xpath = "//button[text()='Back To Application Status']")
	WebElement BackToApplicationTable;

	public void app() throws InterruptedException {
		
		waitutil.waitForVisibility(clk_application).click();
		
		

	}

	public void clickButton(String tdValue, String buttonText) throws InterruptedException {

//		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js.executeScript("window.scrollBy(0, 200);");
		Thread.sleep(2000);
		ScrollUtility.scrollUp(driver, 300);

		String xpath = String.format("//td[text()='%s']//following-sibling::td//button[text()='%s']", tdValue,
				buttonText);

		WebElement element = driver.findElement(By.xpath(xpath));
		element.click();
		

	}

	public String firstName(String first_name) {
		firstname.clear();
		firstname.sendKeys(first_name);
		return firstname.getAttribute("value");
	}

	public String lastName(String last_name) {
		lastname.clear();
		lastname.sendKeys(last_name);
		return lastname.getAttribute("value");
	}

	public void personalinfo() throws InterruptedException {
//		   firstname.sendKeys(first_name);

		gender.click();

//		DOB.sendKeys(dob);

////		   aadhar_no.sendKeys(aadhar_num);
//		   
//		  
//		    
//		    
//		   
//		   admission_click.click();
//		   JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//			js.executeScript("window.scrollBy(0, 200);");
//			quota_value.click();
//		   admission_type.click();
//		   admission_type_value.click();
//		   
////		   fathername.sendKeys(Father_name);
////		   String entered_fatherName = firstname.getAttribute("value");
////		   Assert.assertTrue(entered_fatherName.length() <= 20);
////		   
////		   fathermobile.sendKeys(Father_number);
//////		   String entered_fatherNumber = aadhar_no.getAttribute("value");
//////		   Assert.assertEquals(entered_fatherNumber.length(),10);
//		   
//		   JavascriptExecutor js1 = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//			js1.executeScript("window.scrollBy(0, 400);");
//			Thread.sleep(2000);
//			joiningClass.click();
//			classvalue.click();
//			orientationName.click();
//			orientationValue.click();
//			
//			int fee = Integer.parseInt(coursefee.getAttribute("value"));
//
//			Assert.assertTrue(
//			    fee > 0 && fee <= 10000,
//			    "Course fee is out of valid range"
//			);
//			
//			
//			
//			student_type.click();
//			student_type_value.click();
	}

	public String enterApaarNumber(String apaarNumber) {
		aapar_num.clear();
		aapar_num.sendKeys(apaarNumber);
		return aapar_num.getAttribute("value");
	}
	
	public void dob(String birthDate) {
		DOB.sendKeys(birthDate);
	}

	public String enterAadharNumber(String aadharNumber) {
		aadhar_no.clear();
		aadhar_no.sendKeys(aadharNumber);
		return aadhar_no.getAttribute("value");

	}

	public void admissionInformation() {
		   JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
			js.executeScript("window.scrollBy(0, 200);");
		
//		scrollutility.scrollUp(driver, 300);
		
		admission_click.click();
		quota_value.click();
		admission_type.click();
		admission_type_value.click();
	}

	public String fatherName(String father_name) {
		fathername.clear();
		fathername.sendKeys(father_name);
		return fathername.getAttribute("value");
	}

	public String enterFatherMobile(String phoneNumber) {
		fathermobile.clear();
		fathermobile.sendKeys(phoneNumber);
		return fathermobile.getAttribute("value");
	}

	public void academicInformation()

	{

		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 400);");
		
//		scrollutility.scrollUp(driver, 400);

		joiningClass.click();
		classvalue.click();
		orientationName.click();
		orientationValue.click();
		student_type.click();
		student_type_value.click();
		JavascriptExecutor js1 = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js1.executeScript("window.scrollBy(0, 200);");

	}

//	   public void addressInformation(String doorNo, String Streetname, String pincode_value, String pre_print_receipt) throws InterruptedException
//	   {
//		   DoorNo.sendKeys(doorNo);
//		   streetName.sendKeys(Streetname);
//		   Pincode.sendKeys(pincode_value);
//		   JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		   js.executeScript("window.scrollBy(0, 200);");
//		   
//		   mandalDropdown.click();
//		   mandalValue.click();
//		   city.click();
//		   city_value.click();
//		   Thread.sleep(3000);
//		   sale_button.click();
//		   
//		   prePrintReceipt.sendKeys(pre_print_receipt);
//		   Finishsale.click();
//	   }

	public String doorNumber(String door_no) {
		doorNo.clear();
		doorNo.sendKeys(door_no);
		return doorNo.getAttribute("value");
	}

	public String streetName(String street_name) {
		streetName.clear();
		streetName.sendKeys(street_name);
		return streetName.getAttribute("value");
	}

	public String enterPincode(String pin) {
		pincode.clear();
		pincode.sendKeys(pin);
		return pincode.getAttribute("value");
	}

	public void selectMandalAndCity() {

		mandalDropdown.click();
		mandalValue.click();
		city.click();
		city_value.click();
		sale_button.click();

	}

	public String enterReceiptnumber(String receipt_number) {
		prePrintReceipt.clear();
		prePrintReceipt.sendKeys(receipt_number);
		return prePrintReceipt.getAttribute("value");
	}

	public void completesale() {
		finishsale.click();
		BackToApplicationTable.click();
	}

}
