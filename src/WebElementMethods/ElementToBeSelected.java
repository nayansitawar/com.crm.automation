package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilityClass.Base;

public class ElementToBeSelected extends Base {
	public static void main(String[] args) throws Exception {
		preCondition();
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		if (excellent.isSelected()) {
			System.out.println("test case is passed and excellent button is selected");
		}
		else {
			postCondition();
			throw new Exception("test case is failed and excellent button is not selected");
		}
		postCondition();
	}
}
