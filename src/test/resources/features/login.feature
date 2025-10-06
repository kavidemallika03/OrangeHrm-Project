
@tag
Feature: Employee Management Workflow

  Scenario: User logs in with valid credentials
    Given Open the browser
    Then User should be logged in successfully 

  Scenario: Add a new employee with ID 5286
    Given User clicks on pim Story
    And User navigates to Add Employee page
    And User enters first name "Mani" and  last name "sri" and employee Id "5286"
    And User clicks the Save button    
    Then verify  Employee is  added successfully or not


  Scenario: 
    Given User clicks on Add Employee page once again
    And User enters first name1 "58si" and  middle name   "sb" last name1 "sri" and employee Id1 "5287" once again  
    And User click the Save button once more
    Then  verify  Employee is added successfully or not  once again

  
 
 
  Scenario: Verify newly added employee is listed in Employee List
    Given user is logged in with valid credentials
    When user navigates to PIM > Employee List
    And expands the employee information form
    And enters employee name "Mani sri"
    And clicks search
    Then employee with name "Mani sri" should be displayed in the list
    
     
Scenario:
	   Given User clicks on admin Story
	   And User navigates to User Management  page
		 And expands the system users form
		 And User enters username "Mani" 
	   And User clicks the Reset button
	   
Scenario:
	   Given User navigates to User Management  page
		 And expands the system users form
		 And User enters username "Mani" 		 
	   And User clicks the Search button
	   Then  verify user with name "Mani" is not found
	   
  Scenario: User logs out from the application
    Given  I am in any page
    Then I logout from the application 
    Then click logout 
    
    