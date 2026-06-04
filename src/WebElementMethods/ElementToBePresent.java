package WebElementMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilityClass.Base;

public class ElementToBePresent extends Base {
	public static void main(String[] args) throws Exception {
		preCondition();
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("ico-cart")).click();
		List<WebElement> album3rd = driver.findElements(By.xpath("//a[text()='3rd Album']"));
		    if (album3rd.size()>0) {
				System.out.println("test case is passed");
			}
		    else {
				driver.close();
				throw new Exception("test case is failed");
			}
		 postCondition();
	}
}
