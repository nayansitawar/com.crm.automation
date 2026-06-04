package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilityClass.Base;

public class DataToBePresentInsideElement extends Base{
	public static void main(String[] args) throws Exception {
		String expected_data="Computer";
		preCondition();
		WebElement searchField = driver.findElement(By.id("small-searchterms"));
	//	System.out.println(searchField.getAttribute("value"));
		searchField.sendKeys(expected_data);
		String actual_data=searchField.getAttribute("value");
		if (expected_data.equals(actual_data)) {
			System.out.println("test case is pass and data adding is successfull...");
		}
		else {
			postCondition();
			throw new Exception("test case is failed and data adding is unseccessful");
		}
		postCondition();
		
	}
}
/* whatever we are passing inside the textfield , will be stored in value attribute
 * that's why we are checking value attribute , whether it has data which we sent in 
 * textfield
 */
