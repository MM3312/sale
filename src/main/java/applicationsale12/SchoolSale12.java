package applicationsale12;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import application.utils.WaitUtil;

public class SchoolSale12 {
   
	public WebDriver driver;
	WaitUtil wait;

	public SchoolSale12(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
		this.wait = new WaitUtil(driver);
	}
	
	@FindBy(xpath = "//*[text()='Application']")WebElement app_text;
	@FindBy(xpath = "(//button[contains(@class,'ApplicationStatusToSetCategory_application')])[3]") WebElement present_year;
	@FindBy(xpath = "(//button[contains(@class,'btn__GjAX')])[2]") WebElement future_year;
	
	@FindBy(xpath="//*[contains(@placeholder,'Search with application')]") WebElement search;
	@FindBy(xpath="//button[text()='Next']") WebElement next_button;
	
	@FindBy(xpath = "//input[@placeholder='Enter First Name']") WebElement firstname;
	@FindBy(xpath = "//input[@name='surName']")  WebElement lastname;
	@FindBy(xpath = "//label[text()='Male']")WebElement gender;
	@FindBy(xpath = "//input[@name='aaparNo']") WebElement aapar_num;
	@FindBy(xpath = "//input[@id='dob']") WebElement DOB;
	@FindBy(xpath = "//*[text()='Aadhar Card No']/following-sibling::input") WebElement aadhar_no;
	
	@FindBy(xpath = "//label[contains(text(),'Quota')]/..//button") WebElement admission_click;
	@FindBy(xpath = "//span[@id='option-0']") WebElement quota_value;
	
	@FindBy(xpath = "//label[contains(text(),'Employee ID')]/..//button") WebElement Select_empId;
	@FindBy(xpath = "//*[@id='option-0']") WebElement empvalue;
	
	@FindBy(xpath = "//button[text() ='Select Admission Type']") WebElement click_admissionType;
	@FindBy(xpath = "//*[@id='option-1']") WebElement admissiontype_value;
	@FindBy(xpath = "//*[@name='proReceiptNo']") WebElement enter_receiptno;
	
	@FindBy(xpath = "//input[@name='fatherName']") WebElement fathername;
	@FindBy(xpath = "//input[@id='fatherMobile']") WebElement fathermobile;
	
	@FindBy(xpath = "//input[@name=\"academicYear\"]") WebElement  academic_year;
	@FindBy(xpath = "//label[text()='Joining Class']/..//button") WebElement joiningClass;
	@FindBy(xpath = "//*[@id='option-1']") WebElement classvalue;
	@FindBy(xpath = "//label[text()='Orientation Name']/..//button") WebElement orientationName ;
	@FindBy(xpath = "//*[@id='option-3']") WebElement orientation_value;
	@FindBy(xpath = "//label[text()='Student Type']/..//button") WebElement student_type;
	@FindBy(xpath = "//*[@id='option-0']") WebElement student_type_value;
	
	@FindBy(xpath = "//input[@name='doorNo']") WebElement doorNo;
	@FindBy(xpath = "//input[@name='streetName']")WebElement streetName;
	@FindBy(xpath = "//input[@name='pincode']") WebElement pincode;
	@FindBy(xpath = "//label[text()='Mandal']/..//button") WebElement mandalDropdown;
	@FindBy(xpath = "//*[@id='option-1']") WebElement mandalValue;
	@FindBy(xpath = "//label[text()='City']/..//button") WebElement city;
	@FindBy(xpath = "//*[@id='option-1']") WebElement city_value;
	
	@FindBy(xpath = "//button[text()='Proceed to Sale']") WebElement sale_button;
	@FindBy(xpath = "//*[text()='Amount']/..//input") WebElement enter_amount;
	@FindBy(xpath = "//input[@name='prePrinted']") WebElement prePrintReceipt;
	@FindBy(xpath = "//button[text()='Finish Sale']") WebElement Finishsale;
	   
	@FindBy(xpath = "//button[text()='Back To Application Status']") WebElement BackToApplicationTable;
	
	public void app() throws InterruptedException {

     	wait.waitForClickable(app_text);
		app_text.click();
		
		wait.waitForClickable(future_year).click();
		
	}
	
	public void clickButton(String tdValue, String buttonText) throws InterruptedException {

		String xpath = String.format("//td[text()='%s']//following-sibling::td//button[text()='%s']", tdValue,
				buttonText);

		WebElement element = driver.findElement(By.xpath(xpath));
		element.click();

	}
	
	public String firstName(String first_name) throws InterruptedException {
//		Thread.sleep(3000);

		wait.waitForVisibility(firstname).sendKeys(first_name);
		return firstname.getAttribute("value");
	}
	
     public String lastName(String last_name) {
		
		lastname.sendKeys(last_name);
		return lastname.getAttribute("value");
	}
	
	public void clickGender() {
		gender.click();
	}
	
	public String enterApaarNumber(String apaarNumber) {
	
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
	
	public void personalInfo(String receipt_no) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 300);");
		admission_click.click();
		quota_value.click();
		Select_empId.click();
		empvalue.click();
		click_admissionType.click();
		admissiontype_value.click();
		enter_receiptno.sendKeys(receipt_no);
		
	}
	
//    public void parentInfo(String name, String number) {
//    	fathername.sendKeys(name);
//    	fathermobile.sendKeys(number);
//    }
	 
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
	
	public void orientationInfo() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 300);");
		
		joiningClass.click();
		classvalue.click();
		orientationName.click();
		orientation_value.click();
		student_type.click();
		student_type_value.click();
	}
	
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
        
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 200);");
		mandalDropdown.click();
		mandalValue.click();
		city.click();
		city_value.click();
		sale_button.click();
		
	
	}
	
	public String enterAmount(String appFee) {
		
		enter_amount.clear();
		enter_amount.sendKeys(appFee);
		return enter_amount.getAttribute("value");
	}
	
	public void payment(String receiptnum) {
		prePrintReceipt.sendKeys(receiptnum);
		Finishsale.click();
		
	}
	
	
	
}
