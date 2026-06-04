package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByUrl {

	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.co";
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String actual_url= driver.getCurrentUrl();
		if (expected_url.equals(actual_url)) {
			System.out.println("i am in dws homepage");
		}
		else {
			driver.close();
			throw new Exception("I am not in dws homepage");
		}
		driver.close();
	}

}
