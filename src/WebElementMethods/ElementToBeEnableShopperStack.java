package WebElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import UtilityClass.Base;

public class ElementToBeEnableShopperStack extends Base {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.shoppersstack.com/signup");
		Thread.sleep(30000);
		WebElement register = driver.findElement(By.id("Register"));
		if (register.isEnabled()) {
			System.out.println("test case is passed , register button is enabled");
		}
		else {
			driver.close();
			throw new Exception("test case is failed, register button is not enabled");
		}
		driver.close();
	}
}
