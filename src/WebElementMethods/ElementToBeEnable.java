package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilityClass.Base;

public class ElementToBeEnable extends Base{
	public static void main(String[] args) throws Exception {
		preCondition();
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		if (excellent.isEnabled()) {
			System.out.println("testcase is pass and excellent button is enabled");
		}
		else {
			postCondition();
			throw new Exception("testcase is failed and excellent button is disabled");
		}
		postCondition();
	}
}
