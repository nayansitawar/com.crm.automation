package Assignment_1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Sbi {
	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://onlinesbi.sbi.bank.in/");
		
		driver.close();
	}
}
