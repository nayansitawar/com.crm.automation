package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByTitle {
	public static void main(String[] args) throws Exception {
		String expected_title="Demo Web Shop";
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String actual_title= driver.getTitle();
		System.out.println(actual_title);
		if (expected_title.equals(actual_title)) {
			System.out.println("i am in dws homepage");
		}
		else {
			driver.close();
			throw new Exception("I am not in dws homepage");
		}
		driver.close();
	}
}
