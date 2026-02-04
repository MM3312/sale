package applicationsale12;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import application.scrollutility.ScrollUtility;
import application.utils.WaitUtil;

public class CollegeSale12 {

	public WebDriver driver;
	WaitUtil wait;

	public CollegeSale12(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
		this.wait = new WaitUtil(driver);
	}

	@FindBy(xpath = "//*[text()='Application']")WebElement app_text;
	//@FindBy(xpath = "//*[contains(@class,'search')]//input[@placeholder='Search with application no']") WebElement search;
	@FindBy(xpath="//*[contains(@placeholder,'Search with application')]") WebElement search;
	@FindBy(xpath="//button[text()='Next']") WebElement next_button;

	@FindBy(xpath="//p[text()='2810005']") WebElement card;
	@FindBy(xpath="//span[text()='Application Sale']") WebElement sale;

	@FindBy(xpath = "//input[@placeholder='Enter First Name']") WebElement firstname;
	@FindBy(xpath = "//input[@name='surName']")  WebElement lastname;
	@FindBy(xpath = "//label[text()='Male']")WebElement gender;
	@FindBy(xpath = "//input[@name='aaparNo']") WebElement aapar_num;
	@FindBy(xpath = "//input[@id='dob']") WebElement DOB;
	@FindBy(xpath = "//*[text()='Aadhar Card No']/following-sibling::input") WebElement aadhar_no;
	
	@FindBy(xpath = "//label[contains(text(),'Quota')]/..//button") WebElement admission_click;
	@FindBy(xpath = "//span[@id='option-0']") WebElement quota_value;
	
	@FindBy(xpath = "//*[text()='Select Employee ID']") WebElement click_empId;
	@FindBy(xpath = "//*[@id='option-0']") WebElement empId_value;
	
	@FindBy(xpath = "//button[text() ='Select Admission Type']") WebElement click_admissionType;
	@FindBy(xpath = "//*[@id='option-0']") WebElement admissiontype_value;
	@FindBy(xpath = "//label[text()='Food Type']/..//button") WebElement click_foodType;
	@FindBy(xpath = "//*[@id='option-0']") WebElement foodType_value;
	
	@FindBy(xpath = "//label[text()='Blood Group']/..//button") WebElement click_bloodGroup;
	@FindBy(xpath = "//*[@id='option-0']") WebElement bloodGroup_value;
	@FindBy(xpath = "//label[text()='Caste']/..//button") WebElement click_caste;
	@FindBy(xpath = "//*[@id='option-0']" ) WebElement caste_value;
	@FindBy(xpath = "//label[text()='Religion']/..//button") WebElement click_Religion;
	@FindBy(xpath = "//*[@id='option-0']") WebElement religion_value;
	
	@FindBy(xpath = "//input[@name='fatherName']") WebElement fathername;
	@FindBy(xpath = "//input[@id='fatherMobile']") WebElement fathermobile;
	@FindBy(xpath = "//input[@name=\"fatherEmail\"]") WebElement fatheremail;
	@FindBy(xpath = "//label[text()='Sector']/..//button") WebElement click_fatherSector;
	@FindBy(xpath = "//*[@id='option-1']") WebElement fatherSector_value;
	@FindBy(xpath = "//label[text()='Occupation']/..//button") WebElement click_fatherOccupation;
	@FindBy(xpath = "//*[@id='option-0']") WebElement fatherOccupation_value;
	@FindBy(xpath = "//input[@name='motherName']") WebElement mothername;
	@FindBy(xpath = "//input[@id='motherMobile']") WebElement mothermobile;
	@FindBy(xpath = "//input[@name=\"motherEmail\"]") WebElement motheremail;
	@FindBy(xpath = "//*[@for='motherSector']/..//button[text()='Select Sector']") WebElement click_motherSector;
	@FindBy(xpath = "//*[@id='option-1']") WebElement motherSector_value;
	@FindBy(xpath = "//*[@for='motherOccupation']/..//button[text()='Select Occupation']") WebElement click_motherOccupation;
	@FindBy(xpath = "//*[@id='option-0']") WebElement motherOccupation_value;
	
	@FindBy(xpath = "//input[@name=\"academicYear\"]") WebElement  academic_year;
	@FindBy(xpath = "//label[text()='Joining Class']/..//button") WebElement joiningClass;
	@FindBy(xpath = "//*[@id='option-0']") WebElement inter1;
	@FindBy(xpath = "//*[@id='option-1']") WebElement inter2;
	@FindBy(xpath = "//label[text()='Course Name']/..//button") WebElement courseName ;
	@FindBy(xpath = "//*[@id='option-3']") WebElement inter1_dropdown_value;
	@FindBy(xpath = "//*[@id='option-0']") WebElement inter2_dropdown_value;
	@FindBy(xpath = "//label[text()='Student Type']/..//button") WebElement student_type;
	@FindBy(xpath = "//*[@id='option-0']") WebElement student_type_value;
	
	
	@FindBy(xpath = "//input[@name='hallTicketNo']") WebElement hall_ticket_no;
	@FindBy(xpath = "//label[text()='School State']/..//button") WebElement click_school_state;
	@FindBy(xpath = "//*[@id='option-0']") WebElement school_state_value1;
	@FindBy(xpath = "//*[@id='option-1']") WebElement school_state_value2;
	
	@FindBy(xpath = "//label[text()='School District']/..//button") WebElement click_schoolDistrict;
	@FindBy(xpath = "//*[@id='option-0']") WebElement schoolDistrict_value;
	@FindBy(xpath = "//label[text()='School Type']/..//button") WebElement click_schoolType;
	@FindBy(xpath = "//*[@id='option-0']") WebElement schoolType_value;
	@FindBy(xpath = "//label[text()='School Name']/..//button") WebElement click_schoolName;
	@FindBy(xpath = "//*[@id='option-0']") WebElement schoolName_value;
	@FindBy(xpath = "//*[@name='scoreAppNo']") WebElement scoreAppNo;
	@FindBy(xpath = "//*[@name='scoreMarks']") WebElement scoreMarks;
	
	
	@FindBy(xpath = "//input[@name='doorNo']") WebElement doorNo;
	@FindBy(xpath = "//input[@name='streetName']")WebElement streetName;
	@FindBy(xpath = "//input[@name='pincode']") WebElement pincode;
	@FindBy(xpath = "//label[text()='Mandal']/..//button") WebElement mandalDropdown;
	@FindBy(xpath = "//*[@id='option-1']") WebElement mandalValue;
	@FindBy(xpath = "(//label[text()='City']/..//button)[2]") WebElement city;
	@FindBy(xpath = "//*[@id='option-1']") WebElement city_value;
//	@FindBy(xpath = "//button[text()='Proceed to Sale']") WebElement sale_button;
	
	
	@FindBy(xpath = "//input[@name='firstYearConcession']") WebElement firstyearconcession_value;
	@FindBy(xpath = "//input[@name='secondYearConcession']") WebElement secondyearconcession_value;
	@FindBy(xpath = "//label[text()='Referred By']/..//button") WebElement referredBy;
	@FindBy(xpath = "//*[@id='option-1']") WebElement referred_value;
	@FindBy(xpath = "//input[@name='description']") WebElement enter_description;
	@FindBy(xpath = "//label[text()='Authorized By']/..//button") WebElement authorizedBy;
	@FindBy(xpath = "//*[@id='option-1']") WebElement authorized_value;
	@FindBy(xpath = "//label[text()='Concession Reason']/..//button") WebElement concession_reason;
	@FindBy(xpath = "//*[@id='option-1']") WebElement concessionReason_value;
	
	  
//	@FindBy(xpath = "(//div[contains(@class, 'ExtraConcession')])[4]") WebElement click_concessionCheckbox;
//	
	@FindBy(xpath = "//button[text()='Application Sale']") WebElement sale_button;
	   
	   @FindBy(xpath = "//input[@name='prePrinted']") WebElement prePrintReceipt;
	   @FindBy(xpath = "//button[text()='Finish Sale']") WebElement Finishsale;
	   
	   @FindBy(xpath = "//button[text()='Back To Application Status']") WebElement BackToApplicationTable;

	public void app(String appNum) throws InterruptedException {

     	wait.waitForClickable(app_text);
		app_text.click();
		
		
		wait.waitForVisibility(search).sendKeys(appNum);
		
		Thread.sleep(3000);
		
		wait.waitForVisibility(card).click();
	    sale.click();
		

//		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js.executeScript("window.scrollBy(0, 300);");
//
//		Thread.sleep(3000);

//		next_button.click();
	}

	public void clickButton(String tdValue, String buttonText) throws InterruptedException {

		String xpath = String.format("//td[text()='%s']//following-sibling::td//button[text()='%s']", tdValue,
				buttonText);

		WebElement element = driver.findElement(By.xpath(xpath));
		element.click();

	    card.click();
	    sale.click();

	}

//	public void personal_info(String first_name, String last_name, String aapar_no, String dob, String aadhar)
//			throws InterruptedException {
//		Thread.sleep(3000);
//		firstname.sendKeys(first_name);
//		 
//		   
//		lastname.sendKeys(last_name);
//		
//		gender.click();
//
//		aapar_num.sendKeys(aapar_no);
//		
//		   
//		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js.executeScript("window.scrollBy(0, 500);");
//		DOB.sendKeys(dob);
//		aadhar_no.sendKeys(aadhar);
//		
//		admission_click.click();
//		
//		quota_value.click();
//		
//		click_admissionType.click();
//		admissiontype_value.click();
//		click_foodType.click();
//		foodType_value.click();
//		click_bloodGroup.click();
//		bloodGroup_value.click();
//		Thread.sleep(3000);
//		JavascriptExecutor js1 = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js1.executeScript("window.scrollBy(0, 300);");
//		click_caste.click();
//		caste_value.click();
//		click_Religion.click();
//		religion_value.click();
//
//	}
	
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
	
	public void personalInfo() throws InterruptedException
	{
		
		admission_click.click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 300);");
		
		quota_value.click();
		
		click_empId.click();
		empId_value.click();
		
		click_admissionType.click();
		
		admissiontype_value.click();
		click_foodType.click();
		foodType_value.click();
		click_bloodGroup.click();
		bloodGroup_value.click();
		Thread.sleep(3000);
		
		click_caste.click();
		caste_value.click();
		click_Religion.click();
//		JavascriptExecutor js1 = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js1.executeScript("window.scrollBy(0, 300);");
		religion_value.click();
	}
	
	
	
//	public void parentInformation(String father_name, String mobile_number, String father_email,String mother_name, String mother_phno, String mother_email) throws InterruptedException
//	{
//		fathername.sendKeys(father_name);
//		fathermobile.sendKeys(mobile_number);
//		fatheremail.sendKeys(father_email);
//		click_fatherSector.click();
//		fatherSector_value.click();
//		click_fatherOccupation.click();
//		fatherOccupation_value.click();
//		mothername.sendKeys(mother_name);
//		mothermobile.sendKeys(mother_phno);
//		motheremail.sendKeys(mother_email);
//
//		click_motherSector.click();
//		motherSector_value.click();
//		click_motherOccupation.click();
//		motherOccupation_value.click();
//		
//		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js.executeScript("window.scrollBy(0, 400);");
//		
//		
//		
//	}
	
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
	
	public String enterFatherEmail(String fatheremailId) {
	    fatheremail.clear();
	    fatheremail.sendKeys(fatheremailId);
	    return fatheremail.getAttribute("value");
	}
	
	public void selectfathersector()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 200);");
		click_fatherSector.click();
		fatherSector_value.click();
		click_fatherOccupation.click();
		fatherOccupation_value.click();
	}
	
	
	public String motherName(String mother_name) {
		mothername.clear();
		mothername.sendKeys(mother_name);
		return mothername.getAttribute("value");
	}

	public String enterMotherMobile(String phoneNumber) {
		mothermobile.clear();
		mothermobile.sendKeys(phoneNumber);
		return mothermobile.getAttribute("value");
	}
	
	public String enterMotherEmail(String motheremailId) {
	    motheremail.clear();
	    motheremail.sendKeys(motheremailId);
	    return motheremail.getAttribute("value");
	}
	
	public void selectmothersector()
	{
		click_motherSector.click();
		motherSector_value.click();
		click_motherOccupation.click();
		motherOccupation_value.click();
	}
	
	
	public void orientation_information()
	
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 400);");
		joiningClass.click();
		inter1.click();
//		inter2.click();
		courseName.click();
	    inter1_dropdown_value.click();
	    
//	    inter2_dropdown_value.click();
		student_type.click();
		student_type_value.click();
//		JavascriptExecutor js1 = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js1.executeScript("window.scrollBy(0, 300);");
		
	}
	
	public String enterHallticketNo(String hallTicketNo) {
		
		hall_ticket_no.sendKeys(hallTicketNo);
		return hall_ticket_no.getAttribute("value");
		
	}
		
	
	public void academicInformation( String score_num, String score_marks) 
	{
//		hall_ticket_no.sendKeys(hallTicketNo);
		click_school_state.click();
		school_state_value1.click();
		click_schoolDistrict.click();
		schoolDistrict_value.click();
		click_schoolType.click();
		 JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		   js.executeScript("window.scrollBy(0, 300);");
		schoolType_value.click();
		click_schoolName.click();
		schoolName_value.click();
		scoreAppNo.sendKeys(score_num);
		scoreMarks.sendKeys(score_marks);
		JavascriptExecutor js1 = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		   js1.executeScript("window.scrollBy(0, 300);");
		  
	}
    
//	public void information(String doorNo, String Streetname, String pincode_value) throws InterruptedException
//	   {
//		   DoorNo.sendKeys(doorNo);
//		   streetName.sendKeys(Streetname);
//		   Pincode.sendKeys(pincode_value);
//		   JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		   js.executeScript("window.scrollBy(0, 200);");
//		   mandalDropdown.click();
//		   mandalValue.click();
//		   city.click();
//		   city_value.click();
//		   JavascriptExecutor a = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		   a.executeScript("window.scrollBy(0, 400);");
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
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 300);");
//		sale_button.click();

	}
	
      public String enterfirstYearConcession(String first_Year_concession ) {
		
		firstyearconcession_value.sendKeys(first_Year_concession);
		return firstyearconcession_value.getAttribute("value");
		
	}
	
	public void concessionInformation( String description,String pre_print_receipt)
	{
//		firstyearconcession_value.sendKeys(first_Year_concession);
		referredBy.click();
		referred_value.click();
		enter_description.sendKeys(description);
		authorizedBy.click();
		authorized_value.click();
		concession_reason.click();
		concessionReason_value.click();
		sale_button.click();
		prePrintReceipt.sendKeys(pre_print_receipt);
		Finishsale.click();
	}
	

	
}

