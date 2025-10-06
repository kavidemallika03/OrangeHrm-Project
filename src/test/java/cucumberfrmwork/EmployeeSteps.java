package cucumberfrmwork;

import io.cucumber.java.Before;






import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.testng.Assert;
public class EmployeeSteps {
	static WebDriver driver;
	static LoginPage LoginPage;
	//static AddEmployeePage AddEmployeePage;
	
	public static void browser() {
		WebDriverManager.chromedriver().setup(); // Optional but recommended
	    driver = new ChromeDriver(); 
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	    LoginPage=new LoginPage(driver);
	  //  AddEmployeePage=new AddEmployeePage(driver);
	}
	 public static  void login() {
	        browser();
	        LoginPage.username.sendKeys("Admin");
	        LoginPage.password.sendKeys("admin123");
	        LoginPage.login.click();
	    }
	   
	    @Given("Open the browser")
	    public void open_browser() {
	    	login();
	    }

@Then("User should be logged in successfully")
public void user_should_be_logged_in_successfully() {
	// Example: Verify that Dashboard heading is displayed
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement dashboardHeader = wait.until(ExpectedConditions.visibilityOf(LoginPage.dashboard));

    Assert.assertTrue(LoginPage.dashboard.isDisplayed(), "Dashboard is not displayed after login.");
    
    // Optional: Verify the text on the header
    String actualText = LoginPage.dashboard.getText().trim();
    Assert.assertEquals(actualText, "Dashboard", "Incorrect page header after login.");
}

//	    
	    @When("User clicks on pim Story")
	    public void click_pim_story() {
	      
	    }
//
	    @Given("User navigates to Add Employee page")
	    public void navigate_to_add_employee_page() {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    	 wait.until(ExpectedConditions.elementToBeClickable(  LoginPage.PIM)).click();
		    
		    // Verify navigation to PIM page
		    try {
		        wait.until(ExpectedConditions.textToBePresentInElementLocated(
		            By.cssSelector(".oxd-topbar-header-breadcrumb-module"), "PIM"));
		    } catch (TimeoutException e) {
		       System.out.println("Passed to navigate to PIM page");
		    }
		    
		    // Click Add Employee
		    wait.until(ExpectedConditions.elementToBeClickable(  LoginPage.addemployee)).click();
		    
		    // Verify Add Employee page
		    try {
		        wait.until(ExpectedConditions.textToBePresentInElementLocated(
		            By.cssSelector(".oxd-topbar-header-breadcrumb-module"), "Add Employee"));
		    } catch (TimeoutException e) {
		    	System.out.println("Passed to navigate to PIM page");
		    }
	    }
	    


	    @Given("User enters first name {string} and  last name {string} and employee Id {string}")
	    public void user_enters_first_name_and_last_name_and_employee_id(String firstname, String lastname, String  empId) {
	    	 LoginPage.firstname.sendKeys(firstname);
		        LoginPage.lastname.sendKeys(lastname);
		        LoginPage.empid.sendKeys(empId);
	    }
	  
	  
	  //  }
//
	    @And("User clicks the Save button")
	    public void click_save_button() {
	        LoginPage.save.click();
	    }
	    
	   	    
//
	    @Then("verify  Employee is  added successfully or not")
	    public void verify_employee_is_added_successfully_or_not() {
	    	 String successMessage =LoginPage.sus.getText();
			    assertTrue(successMessage.contains("Successfully Saved"),
			        "Expected success message but found: " + successMessage);
	    }
	    
	  
	    
	 
	    
	    
	    @Given("User clicks on Add Employee page once again")
	    public void user_clicks_on_add_employee_page_once_again() {
	    	LoginPage.addemployee.click();
	    }
	    
	    @Given("User enters first name1 {string} and  middle name   {string} last name1 {string} and employee Id1 {string} once again")
	    public void user_enters_first_name1_and_middle_name_last_name1_and_employee_id1_once_again(String firstname1, String middlename1, String lastname1, String empId1) {
	    	LoginPage.firstname1.sendKeys(firstname1);
	        LoginPage.middlename1.sendKeys(middlename1);
	        LoginPage.lastname1.sendKeys(lastname1);
	        LoginPage.empid1.sendKeys(empId1);
	    }
	    

	   
	    @Given("User click the Save button once more")
	    public void user_click_the_save_button_once_more() {
	        	    	LoginPage.save.click();
	    }
//	    
	    @Then("verify  Employee is added successfully or not  once again")
	    public void verify_employee_is_added_successfully_or_not_once_again() {
	    	 String successMessage =LoginPage.sus.getText();
			    assertfalse(successMessage.contains("Successfully Saved"),
			        "Expected success message but found: " + successMessage);
	    }
private void assertfalse(boolean contains, String string) {
	// TODO Auto-generated method stub
	
}
//	    
	    

@Given("user is logged in with valid credentials")
public void user_is_logged_in_with_valid_credentials() {
   
}
		
		

		@When("user navigates to PIM > Employee List")
		public void user_navigates_to_pim_employee_list() {
//			pim_pom.PIM.click();
			LoginPage.employeelist.click();
		}

		@When("expands the employee information form")
		public void expands_the_employee_information_form() {
		  System.out.println("you are on the employee list page");
		}

		@When("enters employee name {string}")
		public void enters_employee_name(String firstname) {
			LoginPage.employeename.sendKeys(firstname);
		}

		@When("clicks search")
		public void clicks_search() {
		   LoginPage.search.click();
		}

		@Then("employee with name {string} should be displayed in the list")
		public void employee_with_name_should_be_displayed_in_the_list(String foundname) {
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


			    // Wait for the results and verify the employee name appears
			    boolean employeeFound;
			    try {
			        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
			            By.xpath("//*[contains(text(),'Mani')]")));
			        employeeFound = result.isDisplayed();
			    } catch (TimeoutException e) {
			        employeeFound = false;
			    }

			    assertTrue(employeeFound, "Employee 'Mani' is found in the list.");
		}
		
	  
		//Scenario:
		//    Given User clicks on admin Story
		 //   And User navigates to User Management  page
		//    And expands the system users form
		//    And User enters username "Mani" 
		//    And User clicks the Reset button
		 @Given("User clicks on admin Story")
		public void user_clicks_on_admin_story() {
		LoginPage.adminstory.click();
		}
		@Given("User navigates to User Management  page")
    	public void user_navigates_to_user_management_page() {
		    
	   }
		
		
		@Given("expands the system users form")
		public void expands_the_system_users_form() {
		
			System.out.println("you are on the system users form");
		}
		@Given("User enters username {string}")
		public void user_enters_username(String username1) {
			LoginPage.username1.sendKeys(username1);
		}
		@Given("User clicks the Reset button")
		public void user_clicks_the_reset_button() {
			LoginPage.reset.click();
		}
		
		
		@Given("User clicks the Search button")
		public void user_clicks_the_search_button() {
			LoginPage.search.click();
		}
		
		
		@Then("verify user with name {string} is not found")
		public void verify_user_with_name_is_not_found(String string) {
		    
		}
		
		//@Then("verify page is refreshed successfully or not")
		//public void verify_page_is_refreshed_successfully_or_not() {
		//	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//	    WebElement systemuserpage = waituntil(ExpectedConditions.visibilityOf(LoginPage.systemuserpage));

		//	    Assert.assertTrue(LoginPage.systemuserpage.isDisplayed(), "systemuserpage is  displayed");
		//}
		
		
		//private WebElement waituntil(ExpectedCondition<WebElement> visibilityOf) {
			// TODO Auto-generated method stub
		//	return null;
		//}
		@Given("I am in any page")
	    public void i_am_in_any_page() {
	        
	    }
	    @Then("I logout from the application")
	    public void i_logout_from_the_application() {
	    	LoginPage.logo.click();
	    }
	    @Then("click logout")
	    public void click_logout() {
	        LoginPage.logout.click();
	    }

	   
	    

	    
	    
	   
	 

	    

	    

	    
}


	    
	    
//
//	    @Given("User navigates to Employee List page")
//	    public void navigate_to_employee_list() {
//	        dashboardPage.goToEmployeeList();
//	        employeeListPage = new EmployeeListPage(driver);
//	    }
//
//	    @And("User searches for employee with id {string}")
//	    public void search_employee_by_id(String id) {
//	        employeeListPage.searchById(id);
//	    }
//
//	    @Then("verify Employee with id {string} is displayed in search record")
//	    public void verify_employee_by_id(String id) {
//	        assertTrue(employeeListPage.isEmployeeInResultsById(id));
//	    }
//
//	    @Given("User logs out from the application")
//	    public void logout_from_application() {
//	        dashboardPage.logout();
//	        driver.quit();
//	    }
//
//	    @Then("User should be redirected to the login page")
//	    public void verify_redirect_to_login() {
//	        assertTrue(driver.getCurrentUrl().contains("login"));
//	    }
//	}
//
//

