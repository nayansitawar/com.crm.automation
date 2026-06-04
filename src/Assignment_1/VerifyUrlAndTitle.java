package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyUrlAndTitle {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/";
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
		driver.findElement(By.className("ico-login")).click();
		String expected_title="Demo Web Shop. Login";
		String actual_title=driver.getTitle();
		Thread.sleep(2000);
		if (expected_title.equals(actual_title)) {
			System.out.println("i am in actual title");
		}
		else {
			driver.close();
			throw new Exception("not in actual title");
		}
		driver.close();
	}
}
