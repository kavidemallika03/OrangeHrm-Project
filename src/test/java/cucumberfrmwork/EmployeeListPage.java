package cucumberfrmwork;




import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class EmployeeListPage {
    WebDriver driver;

    // Locators
    private By employeeNameSearchField = By.id("empsearch_employee_name_empName");
    private By employeeIdSearchField = By.id("empsearch_id");
    private By searchButton = By.id("searchBtn");
    private By resultsTableRows = By.xpath("//table[@id='resultTable']/tbody/tr");

    // Constructor
    public EmployeeListPage(WebDriver driver) {
        this.driver = driver;
    }

    // Search employee by full name
    public void searchByName(String fullName) {
        WebElement nameField = driver.findElement(employeeNameSearchField);
        nameField.clear();
        nameField.sendKeys(fullName);
        driver.findElement(searchButton).click();
    }

    // Search employee by ID
    public void searchById(String empId) {
        WebElement idField = driver.findElement(employeeIdSearchField);
        idField.clear();
        idField.sendKeys(empId);
        driver.findElement(searchButton).click();
    }

    // Verify if employee with given name is in search results
    public boolean isEmployeeInResults(String employeeName) {
        List<WebElement> rows = driver.findElements(resultsTableRows);
        for (WebElement row : rows) {
            String name = row.findElement(By.xpath("td[3]/a")).getText(); // usually 3rd col is employee name
            if (name.equalsIgnoreCase(employeeName)) {
                return true;
            }
        }
        return false;
    }

    // Verify if employee with given ID is in search results
    public boolean isEmployeeInResultsById(String employeeId) {
        List<WebElement> rows = driver.findElements(resultsTableRows);
        for (WebElement row : rows) {
            String id = row.findElement(By.xpath("td[2]")).getText(); // usually 2nd col is employee ID
            if (id.equals(employeeId)) {
                return true;
            }
        }
        return false;
    }
}




      




