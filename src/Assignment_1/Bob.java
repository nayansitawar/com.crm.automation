package Assignment_1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Bob {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://bankofbaroda.bank.in/");
		
		driver.close();
	}
}
