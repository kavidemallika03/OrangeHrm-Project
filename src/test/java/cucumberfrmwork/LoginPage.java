package cucumberfrmwork;

import org.openqa.selenium.By;






import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    

	

	WebDriver driver;

    // Locators
    @FindBy(css="input[placeholder='Username']")
    public WebElement username;
    @FindBy(css="input[placeholder='Password']")
    public WebElement password;
    @FindBy(css="button[type='submit']")
    public WebElement login;
    @FindBy(css=".oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module")
    public WebElement dashboard;
    @FindBy(css="body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > aside:nth-child(1) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(2) > li:nth-child(2) > a:nth-child(1) > span:nth-child(2)")
    public WebElement PIM;
    @FindBy(css="header[class=\"oxd-topbar\"] li:nth-child(3)")
    public WebElement addemployee;
    	
    	//adding all fields in add employee
    	@FindBy(css="input[placeholder=\"First Name\"]")
    	public WebElement firstname;
    	@FindBy(css="input[placeholder=\"Last Name\"]")
    	public WebElement lastname;
    	@FindBy(css="div[class=\"oxd-input-group oxd-input-field-bottom-space\"] div input[class=\"oxd-input oxd-input--active\"]")
    	public WebElement empid;
    	@FindBy(css=".oxd-icon.bi-plus")
    	public WebElement picture;
    	@FindBy(css="button[type=\"submit\"]")
    	public WebElement save;
    	@FindBy(css=".oxd-text.oxd-text--p.oxd-text--toast-message.oxd-toast-content-text")
    	public WebElement sus;
    	@FindBy(css=".orangehrm-tabs-item.--active")
    	public WebElement profile;
    	//@FindBy(css=".oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module")
    //	public WebElement employeeList;
    	
    //	@FindBy(css="body > div:nth-child(3) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(3) > form:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > input:nth-child(2)")
    //	public WebElement employeename;
    //	@FindBy(css="button[type='submit']")
    //	public WebElement search;
    //	@FindBy(css="didiv[role=\"rowgroup\"] div:nth-child(1) div:nth-child(1) div:nth-child(3) div:nth-child(1)")
    //	public WebElement foundname;
    	@FindBy(css="li[class='oxd-topbar-body-nav-tab --visited'] a[class='oxd-topbar-body-nav-tab-item']")
    	public WebElement adddemployee;
    	
    	
    	@FindBy(css="input[placeholder=\"First Name\"]")
    	public WebElement firstname1;
    	@FindBy(css="input[placeholder='Middle Name']")
    	public WebElement middlename1;
    	@FindBy(css="input[placeholder=\"Last Name\"]")
    	public WebElement lastname1;
    	@FindBy(css="div[class=\"oxd-input-group oxd-input-field-bottom-space\"] div input[class=\"oxd-input oxd-input--active\"]")
    	public WebElement empid1;
    	
    	
    	@FindBy(css="button[type=\"submit\"]")
    	public WebElement save1;
    	
    	
    	@FindBy(css="li[class='oxd-topbar-body-nav-tab --visited'] a[class='oxd-topbar-body-nav-tab-item']")
    	public WebElement adddemployee1;
    	
    	@FindBy(css="input[placeholder=\"First Name\"]")
    	public WebElement firstname11;
    	@FindBy(css="input[placeholder=\"Last Name\"]")
    	public WebElement lastname11;
    	@FindBy(css="div[class=\"oxd-input-group oxd-input-field-bottom-space\"] div input[class=\"oxd-input oxd-input--active\"]")
    	public WebElement empid11;
   
    	@FindBy(css="button[type=\"submit\"]")
    	public WebElement save11;

 
    	
    	//s@FindBy(css=".oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module")
    	//public WebElement employeeList;
    	@FindBy(xpath="//*[@id='app']/div[1]/div[1]/header/div[2]/nav/ul/li[2]/a")
    	public WebElement employeelist;
    	@FindBy(xpath="//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input")
    	public WebElement employeename;
    	@FindBy(xpath="//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")
    	public WebElement search;
    	@FindBy(css="didiv[role='rowgroup'] div:nth-child(1) div:nth-child(1) div:nth-child(3) div:nth-child(1)")
    	public WebElement foundname;
    	
    	//
    	
    	
    	@FindBy(css=".oxd-main-menu-item.active")
    	public WebElement adminstory;
    	@FindBy(css="li[class='oxd-topbar-body-nav-tab --parent --visited'] span[class='oxd-topbar-body-nav-tab-item']")
    	public WebElement systemuser;
    	@FindBy(css="div[class='oxd-input-group oxd-input-field-bottom-space'] div input[class='oxd-input oxd-input--active']")
    	public WebElement username1;
    	@FindBy(css="button[class='oxd-button oxd-button--medium oxd-button--ghost']")
    	public WebElement reset;
    	@FindBy(css=".oxd-text.oxd-text--h5.oxd-table-filter-title")
      	public WebElement systemuserpage;
    	@FindBy(css="//button[normalize-space()='Search']")
    	public WebElement search1;
    	
    	@FindBy(css=".oxd-icon.bi-caret-down-fill.oxd-userdropdown-icon")
    	public WebElement logo;
    	@FindBy(css="body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > header:nth-child(2) > div:nth-child(1) > div:nth-child(3) > ul:nth-child(1) > li:nth-child(1) > ul:nth-child(2) > li:nth-child(4) > a:nth-child(1)")
    	public WebElement logout;
    	
    public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

   
    
    @FindBy(xpath = "//h6[text()='Dashboard']")
    public WebElement dashboardHeader;

	

	

	
}









 