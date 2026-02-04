package application.pages;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import application.scrollutility.ScrollUtility;
import application.utils.WaitUtil;





public class SalePage {
	
	public WebDriver driver;
	WaitUtil wait;
	
	public SalePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
		this.wait = new WaitUtil(driver);

	}
	
	@FindBy(xpath = "//*[text()='Application']") WebElement App_text;
	
	@FindBy(xpath = "//input[@placeholder='Search with application no']") WebElement Search_bar;
	
	@FindBy(xpath = "//button[text()='Filter']") WebElement filter_button;
	@FindBy(xpath = "//input[@id='all']") WebElement all;
	@FindBy(xpath = "//input[@id='sold']") WebElement sold;
	@FindBy(xpath = "//input[@id='confirmed']") WebElement confirmed;
	@FindBy(xpath = "//input[@id='withPro']") WebElement with_pro;
	@FindBy(xpath = "//input[@id='damaged']") WebElement damaged;
	
	@FindBy(xpath = "(//input[@class='ApplicationStatusDataTable_custom_checkbox__8iw-e'])[1]") WebElement Select_All_checkbox;
	@FindBy(xpath = "//button[text()=' Export']") WebElement export_button;
	@FindBy(xpath = "//button[text()='Pdf']") WebElement pdf;
	@FindBy(xpath = "//button[text()='.xls']") WebElement xls;
	@FindBy(xpath = "//button[text()='doc']") WebElement document;
	
	@FindBy(xpath = "//button[text()='Prev']") WebElement previous;
	@FindBy(xpath = "//button[text()='Next']") WebElement next;
	
//	@FindBy(xpath = "//div[@class= 'StatusHeader_status_info_header__6zP7H']") WebElement status_header;
	@FindBy(xpath = "//div[text()='2025-26']") WebElement academic_year;
	@FindBy(xpath = "//div[text()='7']") WebElement Application_no;
	@FindBy(xpath = "//div[text()='CHANAKYA BHAVAN IPCC']") WebElement branch;
	@FindBy(xpath = "//div[text()='GUNTUR']") WebElement zone;
	@FindBy(xpath = "//div[text()='500']") WebElement Application_fee;
	
	
	@FindBy(xpath ="//input[@id='firstName']") WebElement firstname;
	@FindBy(xpath ="//input[@id='surname']") WebElement lastname;
	@FindBy(xpath = "//span[text()='Male']") WebElement gender;
	@FindBy(xpath = "//input[@id='aaparNo']") WebElement aapar_num;
	@FindBy(xpath = "//input[@id='dateOfBirth']") WebElement DOB;
	@FindBy(xpath = "//input[@id='aadharCardNo']") WebElement aadhar_no;
	@FindBy(xpath = "//label[contains(text(),'Quota')]/..//button") WebElement admission_click;
	
	@FindBy(xpath = "//li//a[text()='General']") WebElement Adm_ref;
	@FindBy(xpath = "//input[@placeholder='Search Quota/Admission Referred By']") WebElement search_bar;
	
	@FindBy(xpath = "//label[text()= 'Admission Type']/..//button") WebElement Admission_type;
	@FindBy(xpath = "//a[text()='Direct walkin']") WebElement Adm_typ;
	
	@FindBy(xpath = "//input[@id='fatherName']") WebElement fathername;
	@FindBy(xpath = "//input[@id='phoneNumber']") WebElement ph_No;
	
	@FindBy(xpath = "//input[@id ='academicYear']") WebElement Academic_Year;
	@FindBy(xpath = "//input[@id ='branchType']") WebElement branchtype;
	@FindBy(xpath = "//input[@id ='city']") WebElement City;
	@FindBy(xpath = "//label[text()='Student Type']/..//button") WebElement Student_type;
	@FindBy(xpath = "//li//a[text()='Residential']") WebElement Student_type_option;
	@FindBy(xpath = "//label[text()='Joining Class']/..//button") WebElement join_cls;
	@FindBy(xpath = "//li//a[text()= 'INTER1']") WebElement join_cls_value;
	@FindBy(xpath = "//label[text()='Orientation Name']/..//button") WebElement orientation_name;
	@FindBy(xpath = "//li//a[text()='INTER WITH ISB SPARK A/C']") WebElement orientation_name_option;
	
	@FindBy(xpath = "//input[@id='doorNo']") WebElement doorNo;
	@FindBy(xpath = "//input[@id='streetName']") WebElement streetname;
	@FindBy(xpath = "//input[@id='landmark']") WebElement landmark;
	@FindBy(xpath = "//input[@id='area']") WebElement area;
	@FindBy(xpath = "//input[@id='pincode']") WebElement pincode;
	@FindBy(xpath = "//label[text()='Mandal']/..//button") WebElement Mandal;
	@FindBy(xpath = "//li//a[text()='THADEPALLE']") WebElement Mandal_opt;
	@FindBy(xpath = "//label[text()='City']/..//button") WebElement city;
	@FindBy(xpath = "//li//a[text()='GUNTUR']") WebElement city_option;
	@FindBy(xpath = "//button[text()='Proceed to Sale']") WebElement sale_button;

	
	
	
	//Methods
	public void App() throws InterruptedException {
	
		App_text.click();
    	Thread.sleep(5000);
		
//		wait.waitForVisibility(Search_bar);
//		Search_bar.sendKeys(searchbar);
    	wait.waitForVisibility(filter_button);
		filter_button.click();
		
		with_pro.click();
		
		Select_All_checkbox.click();
		export_button.click();
		pdf.click();
//		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
//		js.executeScript("window.scrollBy(0, 900);");
//		ScrollUtility.scrollDown(driver, 900);
		Thread.sleep(5000);

	}
	
	
	public void clickButton(String tdValue, String buttonText) throws InterruptedException {
		

	    String xpath = String.format("//td[text()='%s']//following-sibling::td//button[text()='%s']",
	        tdValue, buttonText
	    );

	    WebElement element = driver.findElement(By.xpath(xpath));
	    element.click();
	    Thread.sleep(5000);
	    
	}
	
	public void personalInfo(String first_name, String last_name, String aapar_no,String dob, String aadhar,String searchtext,String fname, String ph_no) throws InterruptedException {
		
//		String header=status_header.getText();
//		System.out.println(header);
		
		String header = academic_year.getText();
		System.out.println("Academic Year: "+ header);
		
		String app_no = Application_no.getText();
		System.out.println("Application No: "+ app_no);
		
		String br = branch.getText();
		System.out.println("Branch: " + br);
		
		String Zone = zone.getText();
		System.out.println("Zone: " + Zone);
		
		String app_fee = Application_fee.getText();
		System.out.println("Application Fee: " + app_fee);
		
		 Thread.sleep(5000);
		firstname.sendKeys(first_name);
		lastname.sendKeys(last_name);
		gender.click();
		aapar_num.sendKeys(aapar_no);
		
		JavascriptExecutor js = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		js.executeScript("window.scrollBy(0, 300);");
		DOB.sendKeys(dob);
		aadhar_no.sendKeys(aadhar);
		
		admission_click.click();
		 Thread.sleep(5000);
		WebElement option = driver.findElement(By.xpath("//li//a[text()='General']"));
		Assert.assertTrue(option.isDisplayed(), "General option is not visible");
//		Adm_ref.click();
		
		search_bar.click();
		search_bar.sendKeys(searchtext);
		Adm_ref.click();
		
		//Actions action = new Actions(driver);
		//action.sendKeys(Keys.ARROW_DOWN).perform();
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement firstOption = wait.until(
//		    ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//input[@placeholder='Search Quota/Admission Referred By']")
//		    )
//		);
//		
//		firstOption.click();
		
		
		Admission_type.click();
		Thread.sleep(3000);
		WebElement option1 = driver.findElement(By.xpath("//li//a[text()='With pro']"));
		 Thread.sleep(5000);
		Assert.assertTrue(option1.isDisplayed(), "With pro option is not visible");
		Adm_typ.click();
		
		fathername.sendKeys(fname);
		ph_No.sendKeys(ph_no);
		JavascriptExecutor ja = (JavascriptExecutor) driver; // for scrolling purpose we use the javascript executor
		ja.executeScript("window.scrollBy(0, 500);");
		
		Thread.sleep(3000);
	
		
	}
	
	public void orientationInfo(String expected_value,String expected) throws InterruptedException {
		
//		String actual = Academic_Year.getAttribute("value");
//		Assert.assertEquals(actual,expected_value);
		
		
		
//		String actual1 = branchtype.getAttribute("value");
//		Assert.assertEquals(actual1, exp1);
//		
		String act = City.getAttribute("value");
		Assert.assertEquals(act,expected );
		
		
		
		wait.waitForVisibility(Student_type);
		wait.waitForClickable(Student_type).click();	
		// Thread.sleep(5000);
		wait.waitForVisibility(Student_type_option);
		wait.waitForClickable(Student_type_option).click();
		
		wait.waitForVisibility(join_cls);
		wait.waitForClickable(join_cls).click();
		
		wait.waitForVisibility(join_cls_value);
		wait.waitForClickable(join_cls_value).click();
		
		wait.waitForVisibility(orientation_name);
		wait.waitForClickable(orientation_name).click();
//		Thread.sleep(5000);
		wait.waitForVisibility(orientation_name_option);
		wait.waitForClickable(orientation_name_option).click();
		
	}
	
	public void addressInfo(String drno_value, String St, String landmark_value, String area_value, String pincode_value) throws InterruptedException {
		
		doorNo.sendKeys(drno_value);
		streetname.sendKeys(St);
		landmark.sendKeys(landmark_value);
		area.sendKeys(area_value);
		pincode.sendKeys(pincode_value);
		Thread.sleep(5000);
		Mandal.click();
		//Thread.sleep(3000);
		Mandal_opt.click();
		
		city.click();
	//	Thread.sleep(3000);
		city_option.click();
		
		sale_button.click();
		
	}

	
}
